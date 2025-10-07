package com.github.ityeri.physics.particle

import com.github.ityeri.physics.Simulator
import com.github.ityeri.physics.particle.chunk.ChunkManager
import com.github.ityeri.physics.particle.chunk.ChunkPosition
import com.github.ityeri.physics.particle.garvity.Gravity
import com.github.ityeri.physics.particle.solidcase.Case
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking

class ParticleSimulator(
    val particleRadius: Double,
    val particleMass: Double,
    var gravitationalConstant: Double,
    var gravities: MutableList<Gravity>,
    val cases: MutableList<Case> = mutableListOf(),
    var subSteps: Int,
    var repulsiveForce: Double) : Simulator
{
    val particles: MutableList<Particle> = mutableListOf()
    private val scope = CoroutineScope(Dispatchers.Default)
    val chunkPartitions = 12

    override fun update(dt: Double) {

        repeat(subSteps) {
            particles.forEach { it.pressure = 0.0 }
            // 김베포연구소의연구결과에따르면놀랍게도마인크래프트에는중력이존재하지않습니다그저꾸준히아래로당기는힘만이존재할뿐
//            for (particle in particles) { particle.accelerate(Vector2(0.0, -gravity)) }
            particles.forEach { applyGravities(it) }

            // 충돌 처리
            val chunkManager = ChunkManager(particleRadius * 2)
            particles.forEach { chunkManager.addParticle(it) }

            val chunkPosList = chunkManager.chunks.keys.toList()
            val partitionSize = chunkPosList.size / chunkPartitions.toDouble()
            val jobs = mutableListOf<Job>()

            for (partitionIndex in 0 until chunkPartitions) {
                val startIndex = (partitionSize * partitionIndex).toInt()
                val endIndex = (partitionSize * (partitionIndex + 1)).toInt()
                val partition = chunkPosList.subList(startIndex, endIndex)

                jobs.add(
                    scope.launch {
                        for (chunkPos in partition) {
                            solveChunk(chunkManager, chunkPos, dt)
                        }
                    }
                )
            }

            runBlocking {
                jobs.forEach { it.join() }
            }

            // 속도 & 가속도로다가 위치 처리
            for (particle in particles) { particle.updatePosition(dt / subSteps) }
        }
    }

    fun applyGravities(particle: Particle) {
        for (gravity in gravities) {
            val gravityPoint = gravity.getPointFor(particle.position)
            val mass = gravity.getMassFor(particle.position)
            val relativePos = gravityPoint - particle.position
            val distance = relativePos.magnitude

            // F = G * m1 * m2 / d^2
            // F = ma -> a = F / m
            val force = gravitationalConstant * particleMass * mass / distance * distance
            particle.force += relativePos.nor() * force
        }
    }

    fun solveChunk(chunkManager: ChunkManager, chunkPos: ChunkPosition, dt: Double) {
        val checkingParticles = mutableListOf<Particle>()

        for (y in chunkPos.y - 1 .. chunkPos.y + 1) {
            for (x in chunkPos.x - 1 .. chunkPos.x + 1) {
                val chunkParticles = chunkManager.getChunk(x, y)
                if (chunkParticles != null) {
                    checkingParticles.addAll(chunkParticles)
                }
            }
        }

        chunkManager.getChunk(chunkPos)!!.forEach { particle ->
            particle.solveCollision(checkingParticles, dt)
        }
    }
}
