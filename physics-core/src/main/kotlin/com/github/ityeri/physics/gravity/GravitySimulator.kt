package com.github.ityeri.physics.gravity

import com.github.ityeri.physics.Simulator

class GravitySimulator(var gravitationalConstant: Double, var resistance: Double) : Simulator {
    val bodies: MutableList<GravitationalBody> = mutableListOf()

    fun addBody(body: GravitationalBody) {
        bodies.add(body)
    }

    override fun update(dt: Double) {
        bodies.forEach { if (!it.removed) { it.updateInteraction(dt) } }
        bodies.forEach { it.force(-it.force * resistance) }
        bodies.reversed().forEach {
            if (it.removed) {
                bodies.remove(it)
            }
            it.updatePosition(dt)
        }
    }
}
