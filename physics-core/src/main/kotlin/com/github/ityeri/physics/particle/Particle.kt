package com.github.ityeri.physics.particle

import com.github.ityeri.physics.math.Vector2
import com.github.ityeri.physics.Body

class Particle(
    override val simulator: ParticleSimulator,
    override var position: Vector2,
    velocity: Vector2 = Vector2()
) : Body {
    var positionOld = position - velocity
    var force = Vector2()
    var pressure = 0.0

    fun solveCollision(particles: List<Particle>, dt: Double) {

        for (other in particles) {
            if (other == this) { continue }

            val relativePosition = other.position - position

            if (relativePosition.magnitude < simulator.particleRadius * 2) {
                val overlapDistance = simulator.particleRadius * 2 - relativePosition.magnitude
                val error = relativePosition.nor() * overlapDistance

                position -= error * 0.5 * simulator.repulsiveForce
                other.position += error * 0.5 * simulator.repulsiveForce

                pressure += error.magnitude * dt
            }
        }
    }

    fun updatePosition(dt: Double) {

        val velocity = position - positionOld
        positionOld = position.copy()

        val acceleration = force / simulator.particleMass

        position = position + velocity + acceleration * dt * dt

        for (case in simulator.cases) {
            if (case.isCollision(position, simulator.particleRadius)) {
                position -= case.getPositionError(position, simulator.particleRadius)
            }
        }

        force = Vector2()
    }
}
