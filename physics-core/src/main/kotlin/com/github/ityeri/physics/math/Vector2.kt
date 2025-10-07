package com.github.ityeri.physics.math

import kotlin.math.*

class Vector2(var x: Double, var y: Double) {

    constructor() : this(0.0, 0.0)
    constructor(angle: Double) : this(cos(angle), sin(angle))

    override fun toString(): String {
        return "Vector3(${x}, ${y})"
    }

    val magnitude: Double
        get() = sqrt(x * x + y * y)
    val angle: Double
        get() = atan2(y, x)

    fun copy() = Vector2(x, y)
    fun abs() = Vector2(abs(x), abs(y))
    fun max(value: Double) = Vector2(
        if (value < x) x else value,
        if (value < y) y else value
    )
    fun nor(): Vector2 {
        return if (0 < magnitude) {
            Vector2(x / magnitude, y / magnitude)
        } else {
            Vector2(0.0)
        }
    }

    operator fun plus(v: Vector2) = Vector2(x + v.x, y + v.y)
    operator fun minus(v: Vector2) = Vector2(x - v.x, y - v.y)
    operator fun times(n: Double) = Vector2(x * n, y * n)
    operator fun div(n: Double) = Vector2(x / n, y / n)

    operator fun unaryMinus() = Vector2(-x, -y)
}

