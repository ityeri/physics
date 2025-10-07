package com.github.ityeri.physics.particle.solidcase

import com.github.ityeri.physics.math.Vector2

class BoxCase(val left: Double, val right: Double, val bottom: Double, val top: Double) : Case {

    override fun isCollision(position: Vector2, radius: Double): Boolean {
        if (position.x < left + radius) {
            return true
        } else if (right - radius < position.x) {
            return true
        }

        if (position.y < bottom + radius) {
            return true
        } else if (top - radius < position.y) {
            return true
        }

        return false
    }

    override fun getPositionError(position: Vector2, radius: Double): Vector2 {
        val error = Vector2()

        if (position.x < left + radius) {
            error.x = position.x - (left + radius)
        } else if (right - radius < position.x) {
            error.x = position.x - (right - radius)
        }

        if (position.y < bottom + radius) {
            error.y = position.y - (bottom + radius)
        } else if (top - radius < position.y) {
            error.y = position.y - (top - radius)
        }

        return error
    }
}
