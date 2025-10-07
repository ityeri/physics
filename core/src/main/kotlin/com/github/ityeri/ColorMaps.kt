package com.github.ityeri

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.math.Vector3
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

object ColorMaps {

    fun father(i: Double): Color {
        val n1 = sin(i) * 0.5 + 0.5
        val n2 = cos(i) * 0.5 + 0.5

        return Color(n1.toFloat(), n2.toFloat(), 1.0f, 1f)
    }

    fun darkFather(i: Double): Color {
        val n1 = sin(i) * 0.5 + 0.5
        val n2 = cos(i) * 0.5 + 0.5

        return Color(n1.toFloat(), n2.toFloat(), 1.0f, 1f)
    }

    fun pinkMint(i: Int): Color {
        return palette(
            i.toFloat() / 90f,
            Color(.5f, .5f, .5f, 1f),
            Color(.5f, .5f, .5f, 1f),
            Vector3(2f, 1f, 0f),
            Color(0.5f, 0.2f, 0.25f, 1f)
        )
    }

    fun palette(t: Float, base: Color, amplification: Color, cycle: Vector3, phase: Color): Color {
        val radians = 2f * PI.toFloat()
        return Color(
            base.r + amplification.r * cos((t - phase.r) * cycle.x * radians),
            base.g + amplification.g * cos((t - phase.g) * cycle.y * radians),
            base.b + amplification.b * cos((t - phase.b) * cycle.z * radians), 1f
        )
    }
}
