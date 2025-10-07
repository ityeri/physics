package com.github.ityeri.physics.gravity.tree

import com.github.ityeri.physics.Simulator

class GravitySimulator(
    var gravitationalConstant: Double,
    var resistance: Double,
    var maxNodeRadiusRatio: Double
) : Simulator {
    val bodies: MutableList<GravitationalBody> = mutableListOf()
    var tree = Tree()

    fun addBody(body: GravitationalBody) {
        bodies.add(body)
    }

    override fun update(dt: Double) {
        tree.generateRoot(bodies)

        bodies.forEach { if (!it.removed) { it.updateByNode(tree.rootNode!!) } }
        bodies.forEach { it.addForce(-it.force * resistance) }
        bodies.reversed().forEach {
            if (it.removed) {
                bodies.remove(it)
            }
            it.updatePosition(dt)
        }
    }
}
