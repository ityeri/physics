package com.github.ityeri.physics

import com.github.ityeri.physics.math.Vector2

interface Body {
    val simulator: Simulator
    var position: Vector2
}
