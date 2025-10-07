package com.github.ityeri.physics.math

import kotlin.math.abs


class Rect(val position: Vector2, val size: Vector2) {
    val minX: Double
        get() {
            return if (0 < size.x) {
                position.x
            } else {
                position.x + size.x
            }
        }
    val minY: Double
        get() {
            return if (0 < size.y) {
                position.y
            } else {
                position.y + size.y
            }
        }

    val maxX: Double
        get() {
            return if (0 < size.x) {
                position.x + size.x
            } else {
                position.x
            }
        }
    val maxY: Double
        get() {
            return if (0 < size.y) {
                position.y + size.y
            } else {
                position.y
            }
        }

    val minPosition: Vector2
        get() = Vector2(minX, minY)
    val maxPosition: Vector2
        get() = Vector2(maxX, maxY)

    val absoluteSize: Vector2
        get() = Vector2(abs(size.x), abs(size.y))

    operator fun contains(v: Vector2): Boolean {
        return (
            minX <= v.x && v.x <= maxX &&
            minY <= v.y && v.y <= maxY
        )
    }
}
