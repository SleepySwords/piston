package dev.sleepyswords.piston.system.player

import dev.sleepyswords.piston.PistonDefault
import dev.sleepyswords.piston.entity.EntityManagement
import dev.sleepyswords.piston.event.EventBuffer
import dev.sleepyswords.piston.system.ChunkManagementSystem
import dev.sleepyswords.piston.system.Phase
import dev.sleepyswords.piston.system.System

class PlayerSystem(val entityManagement: EntityManagement) : System {
    val playerJoinSystem = PlayerJoinSystem(entityManagement)

    override val runIn: Set<Phase>
        get() = setOf(PistonDefault.GAME_TICK)

    override val runBefore: Set<Phase>
        get() = setOf(ChunkManagementSystem.UPDATE_BLOCK)

    override fun update(eventBuffer: EventBuffer) {
        playerJoinSystem.update(eventBuffer)
    }

    override fun start() {
        playerJoinSystem.start()
    }
}
