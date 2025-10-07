package com.github.ityeri.gravity

import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.github.ityeri.ColorMaps
import com.github.ityeri.SimulatorRunner
import com.github.ityeri.physics.gravity.tree.GravitationalBody
import com.github.ityeri.physics.gravity.tree.GravitySimulator
import com.github.ityeri.physics.gravity.tree.Node
import com.github.ityeri.physics.math.Vector2
import com.github.ityeri.physics.math.toRadian
import kotlin.math.log2
import kotlin.random.Random

/*
생성 범위: 500
중력 상수: 9.8
저항: 0
개체수: 5000
dt: 1 / 1200

일반
218 ms.
212 ms.
214 ms.
223 ms.
217 ms.
215 ms.
217 ms.
211 ms.
215 ms.
214 ms.
217 ms.
216 ms.
216 ms.
216 ms.

나무
최대 비율: 0.1
90 ms.
87 ms.
92 ms.
96 ms.
93 ms.
102 ms.
97 ms.
100 ms.
104 ms.
104 ms.
108 ms.
93 ms.
128 ms.
107 ms.
97 ms.
103 ms.
106 ms.
106 ms.
100 ms.
96 ms.
106 ms.
102 ms.
114 ms.
 */

class GravitySimulatorRunner : SimulatorRunner() {

    val generateRadius = 2000.0

    val simulator = GravitySimulator(9.8, 0.0, 0.7)

    var serializedBodiesData: List<Vector2>? = null
    var simulatorRootNode: Node? = null

    override fun create() {
        super.create()

        repeat(3_0000) {
            var position = Vector2(
                (Random.Default.nextDouble() * 2 - 1) * generateRadius,
                (Random.Default.nextDouble() * 2 - 1) * generateRadius
            )

            while (true) {
                if (generateRadius < position.magnitude) {
                    position = Vector2(
                        (Random.Default.nextDouble() * 2 - 1) * generateRadius,
                        (Random.Default.nextDouble() * 2 - 1) * generateRadius
                    )
                } else {
                    break
                }
            }

            val initialVelocity = Vector2(position.angle + 90.0.toRadian()) * 40000.0
//            val initialVelocity = Vector2()

            simulator.bodies.add(
                GravitationalBody(
                    simulator,
                    position,
                    10.0,
                    velocity = initialVelocity
                )
            )
        }

        println("초기 틱킹 시작")
        onTicking()
        println("초기 틱킹 끝")
        onTickingEnd()
    }

    override fun onTicking() {
        simulator.update(1.0 / 1200)
    }
    override fun onTickingEnd() {
        serializedBodiesData = simulator.bodies.map {
            it.position
        }
        simulatorRootNode = simulator.tree.rootNode
    }

    override fun spriteDraw() {
    }

    override fun shapeDraw() {

        if (simulatorRootNode != null) {
            useShapeRenderer(ShapeRenderer.ShapeType.Line) {
                drawNode(simulatorRootNode!!)
            }
        }

        if (serializedBodiesData != null) {
            shapeRenderer.color = Color(1f, 1f, 1f, 0.7f)
            useShapeRenderer(ShapeRenderer.ShapeType.Filled) {
                for (pos in serializedBodiesData) {
                    circle(pos.x.toFloat(), pos.y.toFloat(), 1f)
                }
            }
        }
    }

    fun drawNode(node: Node) {
        if (!node.hasChildren) {
            shapeRenderer.color = ColorMaps.darkFather(log2(node.rect.size.magnitude / simulatorRootNode!!.rect.size.magnitude) * 0.5)
            shapeRenderer.rect(
                node.rect.position.x.toFloat(), node.rect.position.y.toFloat(),
                node.rect.size.x.toFloat(), node.rect.size.y.toFloat()
            )
//            shapeRenderer.color = Color.RED
//            shapeRenderer.circle(node.center!!.x.toFloat(), node.center!!.y.toFloat(), 1f)
        } else {
            for (childNode in node.children) {
                drawNode(childNode)
            }
        }
    }
}
