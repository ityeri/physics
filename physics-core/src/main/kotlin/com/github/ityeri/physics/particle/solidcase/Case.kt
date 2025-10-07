package com.github.ityeri.physics.particle.solidcase

import com.github.ityeri.physics.math.Vector2


interface Case {
    fun isCollision(position: Vector2, radius: Double): Boolean
    fun getPositionError(position: Vector2, radius: Double): Vector2
}
