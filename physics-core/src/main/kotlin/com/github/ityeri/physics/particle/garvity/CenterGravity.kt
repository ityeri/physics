package com.github.ityeri.physics.particle.garvity

import com.github.ityeri.physics.math.Vector2

class CenterGravity(val mass: Double) : Gravity {
    override fun getPointFor(position: Vector2): Vector2 {
        return Vector2()
    }

    override fun getMassFor(position: Vector2): Double {
        return mass
    }
}
