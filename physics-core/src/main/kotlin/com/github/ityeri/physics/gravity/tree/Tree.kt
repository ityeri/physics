package com.github.ityeri.physics.gravity.tree

import com.github.ityeri.physics.math.Rect
import com.github.ityeri.physics.math.Vector2

class Tree {
    var rootNode: Node? = null

    fun generateRoot(bodies: List<GravitationalBody>) {
        var minX = Double.POSITIVE_INFINITY
        var minY = Double.POSITIVE_INFINITY
        var maxX = Double.NEGATIVE_INFINITY
        var maxY = Double.NEGATIVE_INFINITY

        for (body in bodies) {
            if (body.position.x < minX) {
                minX = body.position.x
            } else if (maxX < body.position.x) {
                maxX = body.position.x
            }

            if (body.position.y < minY) {
                minY = body.position.y
            } else if (maxY < body.position.y) {
                maxY = body.position.y
            }
        }

        val center = Vector2((minX + maxX) / 2, (minY + maxY) / 2)
        val xRadius = maxX - center.x
        val yRadius = maxY - center.y
        val radius = if (yRadius < xRadius) xRadius else yRadius


        rootNode = Node(
            Rect(
                Vector2(center.x - radius, center.y - radius),
                Vector2(radius * 2, radius * 2)
            ),
            bodies
        )

        rootNode!!.calculate()
    }
}
