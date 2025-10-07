package com.github.ityeri.physics.particle.chunk

import com.github.ityeri.physics.particle.Particle
import kotlin.math.floor

class ChunkManager(val chunkSize: Double) {
    val chunks: HashMap<ChunkPosition, MutableList<Particle>> = hashMapOf()

    fun addParticle(particle: Particle) {
        val chunkPosition = ChunkPosition(
            floor(particle.position.x / chunkSize).toInt(),
            floor(particle.position.y / chunkSize).toInt()
        )
        if (!chunks.contains(chunkPosition)) {
            chunks[chunkPosition] = mutableListOf()
        }
        chunks[chunkPosition]!!.add(particle)
    }

    fun getChunk(chunkPosition: ChunkPosition): List<Particle>? {
        return chunks[chunkPosition]
    }
    fun getChunk(x: Int, y: Int): List<Particle>? {
        return chunks[ChunkPosition(x, y)]
    }
}
