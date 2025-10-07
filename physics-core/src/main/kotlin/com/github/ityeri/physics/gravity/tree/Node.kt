package com.github.ityeri.physics.gravity.tree

import com.github.ityeri.physics.math.Rect
import com.github.ityeri.physics.math.Vector2

class Node(val rect: Rect, val bodies: List<GravitationalBody>) {
    var center: Vector2? = null
    var radius: Double? = null
    var mass: Double? = null

    val children: MutableList<Node> = mutableListOf()
    var hasChildren = false

    fun calculate() {
        if (bodies.isEmpty()) {
            center = rect.position + rect.size / 2.0
            radius = 0.0
            mass = 0.0
        } else {
            var positionSum = Vector2()
            mass = 0.0
            for (body in bodies) {
                positionSum += body.position
                mass = mass!! + body.mass
            }
            center = positionSum / bodies.size.toDouble()

            var maxDist = 0.0
            for (body in bodies) {
                val relativePos = body.position - center!!

                if (maxDist < relativePos.magnitude) {
                    maxDist = relativePos.magnitude
                }
            }

            radius = maxDist
        }

    }

    fun makeChildren() {
        val halfSize = rect.absoluteSize / 2.0

        val rects = listOf(
            Rect(rect.minPosition, halfSize),
            Rect(rect.minPosition + Vector2(halfSize.x, 0.0), halfSize),
            Rect(rect.minPosition + Vector2(0.0, halfSize.y), halfSize),
            Rect(rect.minPosition + halfSize, halfSize)
        )

        for (rect in rects) {
            val childBodies = bodies.filter { it.position in rect }
            children.add(
                Node(rect, childBodies).apply { calculate() }
            )
        }

        hasChildren = true
    }

    fun recursiveCopy(): Node {
        val node = Node(rect, bodies.toList())
        node.center = center
        node.radius = radius
        node.mass = mass

        if (hasChildren) {
            node.hasChildren = true
            for (childNode in children) {
                node.children.add(childNode.recursiveCopy())
            }
        }

        return node
    }
}
