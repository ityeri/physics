package com.github.ityeri.physics.particle.garvity

import com.github.ityeri.physics.math.Vector2

interface Gravity {
    fun getPointFor(position: Vector2): Vector2
    fun getMassFor(position: Vector2): Double
}
