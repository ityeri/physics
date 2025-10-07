package com.github.ityeri.physics.gravity.tree

import com.github.ityeri.physics.math.Vector2
import com.github.ityeri.physics.Body
import kotlin.math.*

open class GravitationalBody (
    override val simulator: GravitySimulator,
    override var position: Vector2,
    var mass: Double,
    var velocity: Vector2 = Vector2()
) : Body {

    var force = Vector2()
    val radius: Double
        get() = sqrt(mass / PI)
    var removed = false

    fun remove() { removed = true }

    fun addForce(force: Vector2) {
        this.force += force
    }

    fun updateByNode(node: Node) {
        val relativePos = node.center!! - position
        val distance = relativePos.magnitude

        if (node.bodies.isEmpty() || distance <= 0.0) {
            return
        }
        if (node.radius!! / distance <= simulator.maxNodeRadiusRatio) {
            val force = simulator.gravitationalConstant * mass * node.mass!! / distance * distance

            addForce(
                relativePos.nor() * force
            )
        }
        else {
            if (!node.hasChildren) {
                node.makeChildren()
            }

            for (childNode in node.children) {
                updateByNode(childNode)
            }
        }
    }

    fun updateInteraction(dt: Double) {

        for (other in simulator.bodies) {

            if (other == this) { continue }

//            if ((other.position - position).magnitude < radius) {
//                other.remove()
//                mass += other.mass
//            }

            // F = G * m1 * m2 / d^2
            // F = ma -> a = F / m
            val relativePos = position - other.position
            val distance = relativePos.magnitude
            val force = simulator.gravitationalConstant * mass * other.mass / distance * distance

            other.addForce(
                relativePos.nor() * force
            )

        }

    }

    fun updatePosition(dt: Double) {

        // F = ma -> a = F / m
        val acceleration = force / mass

        // v =
        velocity += acceleration * dt

        position = position + velocity * dt

        force = Vector2()
    }
}
