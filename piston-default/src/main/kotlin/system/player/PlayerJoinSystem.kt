package dev.sleepyswords.piston.system.player

import dev.sleepyswords.piston.entity.EntityManagement
import dev.sleepyswords.piston.entity.PlayerComponent
import dev.sleepyswords.piston.event.EventBuffer
import dev.sleepyswords.piston.event.PlayerLoginEvent
import dev.sleepyswords.piston.system.System
import io.github.oshai.kotlinlogging.KotlinLogging

val logger = KotlinLogging.logger {}

class PlayerJoinSystem(val entityManagement: EntityManagement) : System {
    override fun update(eventBuffer: EventBuffer) {
        for (playerLogin in eventBuffer.drain<PlayerLoginEvent>()) {
            val entity = entityManagement.spawn()
            entityManagement.addComponent(entity,
                component = PlayerComponent(
                    username = playerLogin.playerName
                )
            )

            playerLogin.channel.complete(value = entity)

            logger.debug { entityManagement.getComponent<PlayerComponent>(entity) }
        }
    }
}
