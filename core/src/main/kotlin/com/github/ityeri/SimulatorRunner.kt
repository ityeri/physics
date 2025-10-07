package com.github.ityeri

import com.badlogic.gdx.Gdx
import com.badlogic.gdx.Input
import com.github.ityeri.scroll.ScrollApplicationAdapter
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

abstract class SimulatorRunner : ScrollApplicationAdapter() {

    var monitoringInterval = 1.0
    var monitoringTimer = 0.0
    var monitoring = true

    var timePerTick = 1000
    val tps: Double
        get() = 1000.0 / timePerTick

    var running = false
    val runningScope = CoroutineScope(Dispatchers.Default)

    override fun create() {
        super.create()
        runningScope.launch { run() }
    }

    suspend fun run() {
        while (true) {
            if (running) {
                val startTime = System.currentTimeMillis()
                onTicking()
                val endTime = System.currentTimeMillis()
                timePerTick = (endTime - startTime).toInt()
                onTickingEnd()
            }
            delay(1L)
        }
    }

    abstract fun onTicking()
    open fun onTickingEnd() {}

    override fun input(dt: Float) {
        super.input(dt)

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            running = !running
        }
    }

    override fun logic(dt: Float) {
        super.logic(dt)
        if (monitoring && running) {
            monitoringTimer += dt.toDouble()
            if (monitoringInterval < monitoringTimer) {
                println("tps: $tps, Time per tick: $timePerTick ms.")
                monitoringTimer = 0.0
            }
        }
    }
}
