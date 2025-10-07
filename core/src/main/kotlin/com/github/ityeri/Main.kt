package com.github.ityeri

import com.badlogic.gdx.ApplicationListener
import com.github.ityeri.gravity.GravitySimulatorRunner
import com.github.ityeri.particle.ParticleSimulatorRunner

object Main {
    fun getMain(): ApplicationListener {
        return GravitySimulatorRunner()
    }
}
