package com.github.ityeri.particle

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.badlogic.gdx.graphics.Color
import com.badlogic.gdx.graphics.glutils.ShapeRenderer
import com.badlogic.gdx.math.Vector3
import com.github.ityeri.ColorMaps
import com.github.ityeri.SimulatorRunner
import com.github.ityeri.physics.math.Vector2
import com.github.ityeri.physics.particle.Particle
import com.github.ityeri.physics.particle.ParticleSimulator
import com.github.ityeri.physics.particle.garvity.CenterGravity
import com.github.ityeri.physics.particle.garvity.DirectionalGravity
import com.github.ityeri.physics.particle.solidcase.BoxCase
import kotlin.random.Random

/*
2500 개
8 스텝
1/60 dt
0.5 반발계수

일반

195 ms.
196 ms.
183 ms.
195 ms.
180 ms.
195 ms.
199 ms.
205 ms.

청크 뭐시기 적용

9 ms.
9 ms.
8 ms.
9 ms.
8 ms.
9 ms.
10 ms.
8 ms.

대학원생

4 ms.
3 ms.
3 ms.
3 ms.
3 ms.
4 ms.
4 ms.
3 ms.
4 ms.
 */

/** [com.badlogic.gdx.ApplicationListener] implementation shared by all platforms. */
class ParticleSimulatorRunner : SimulatorRunner() {

    val generateRadius = 100.0
    val boxRadius = 100.0

    val simulator = ParticleSimulator(
        0.5, 1.0,
        gravitationalConstant = 9.8,
//        gravities = mutableListOf(CenterGravity(100.0)),
        gravities = mutableListOf(DirectionalGravity()),
        cases = mutableListOf(BoxCase(-boxRadius, boxRadius, -boxRadius, boxRadius)),
        subSteps = 16,
        repulsiveForce = 1.0
    )

    var serializedParticlesData: List<SerializedParticle> = listOf()

    override fun create() {
        super.create()

        repeat(15000) {
            var position: Vector2
            while (true) {
                position = Vector2(
                    (Random.Default.nextDouble() * 2 - 1) * generateRadius,
                    (Random.Default.nextDouble() * 2 - 1) * generateRadius
                )
                if (position.magnitude < generateRadius) {
                    break
                }
            }
            simulator.particles.add(Particle(simulator, position))
        }
    }

    override fun onTicking() {
        simulator.update(1.0 / 500)
    }

    override fun onTickingEnd() {
        serializedParticlesData = simulator.particles.map {
            SerializedParticle(it.position, it.pressure)
        }
    }

    override fun input(dt: Float) {
        super.input(dt)

        if (Gdx.input.isKeyJustPressed(Input.Keys.UP)) {
            simulator.subSteps += 1
        } else if (Gdx.input.isKeyJustPressed(Input.Keys.DOWN)) {
            simulator.subSteps -= 1
        }

        if (Gdx.input.isKeyJustPressed(Input.Keys.T)) {
            println("테스트를 하고 싶으신가요? 여기로 얼마든지 찾아오세요!")
        }

        if (Gdx.input.isKeyPressed(Input.Keys.N)) {
            val worldPosition = Vector3(Gdx.input.x.toFloat(), Gdx.input.y.toFloat(), 0f)
            camera.unproject(worldPosition)
//            addedParticle.add(
//                Particle(
//                    simulator,
//                    Vector2(worldPosition.x.toDouble(), worldPosition.y.toDouble())
//                )
//            )
        }

        if (Gdx.input.isButtonPressed(Input.Buttons.RIGHT)) {

        }
    }

    override fun spriteDraw() {
    }

    override fun shapeDraw() {
        for (particle in serializedParticlesData) {
            // particle.pressure.toFloat() * 10000f
            useShapeRenderer(ShapeRenderer.ShapeType.Filled) {
                shapeRenderer.color = ColorMaps.father(particle.pressure * 10000)
                shapeRenderer.circle(
                    particle.position.x.toFloat(),
                    particle.position.y.toFloat(),
                    simulator.particleRadius.toFloat()
                )
            }
        }
    }
}
