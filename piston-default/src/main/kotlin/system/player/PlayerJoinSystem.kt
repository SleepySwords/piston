package dev.sleepyswords.piston.system.player

import dev.sleepyswords.piston.entity.EntityManagement
import dev.sleepyswords.piston.event.EventBuffer
import dev.sleepyswords.piston.event.PlayerLoginEvent
import dev.sleepyswords.piston.system.System

class PlayerJoinSystem(val entityManagement: EntityManagement) : System {
    override fun update(eventBuffer: EventBuffer) {
        for (playerLogin in eventBuffer.drain<PlayerLoginEvent>()) {
            // FIXME: add player components
            val entity = entityManagement.spawn()
            // entity.addComponent(PlayerComponent(playerLogin.username))
        }
    }
}
