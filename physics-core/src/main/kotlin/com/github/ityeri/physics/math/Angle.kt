package com.github.ityeri.physics.math

import kotlin.math.PI

fun Double.toRadian(): Double {
    return PI / 180 * this
}
fun Double.toDegree(): Double {
    return 180 / PI * this
}
