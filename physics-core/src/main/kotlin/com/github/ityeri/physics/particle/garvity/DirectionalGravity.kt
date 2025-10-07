package com.github.ityeri.physics.particle.garvity

import com.github.ityeri.physics.math.Vector2

class DirectionalGravity : Gravity {
    override fun getPointFor(position: Vector2): Vector2 {
        return position + Vector2(0.0, -5.0)
    }

    override fun getMassFor(position: Vector2): Double {
        return 200.0
    }
}
