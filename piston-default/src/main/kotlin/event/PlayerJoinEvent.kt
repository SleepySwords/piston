package dev.sleepyswords.piston.event

import dev.sleepyswords.piston.entity.Entity
import kotlinx.coroutines.CompletableDeferred
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@OptIn(ExperimentalUuidApi::class)
data class PlayerLoginEvent(
    val playerName: String,
    val uuid: Uuid,
    val channel: CompletableDeferred<Entity>,
): Event
