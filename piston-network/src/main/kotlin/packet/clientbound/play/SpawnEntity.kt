package dev.sleepyswords.piston.network.packet.clientbound.play

import dev.sleepyswords.piston.network.ClientboundPacket
import dev.sleepyswords.piston.network.NetworkExtensions.writeLpVec3
import dev.sleepyswords.piston.network.NetworkExtensions.writePosition
import dev.sleepyswords.piston.network.NetworkExtensions.writeUuid
import dev.sleepyswords.piston.network.NetworkExtensions.writeVarInt
import kotlinx.io.Sink
import kotlin.uuid.Uuid

enum class EntityType {
    ACCACIA
}

class SpawnEntityPacket(
    val entityID: Int,
    val uuid: Uuid,
    val type: EntityType,
    val position: Position,
    val velocity: Velocity,
    val pitch: Byte,
    val yaw: Byte,
    val headYaw: Byte,
    val data: Int,

) : ClientboundPacket {
    override fun encode(out: Sink) {
        out.writeVarInt(value = entityID)
        out.writeUuid(uuid)
        out.writeVarInt(type.ordinal)
        out.writePosition(position)
        out.writeLpVec3(velocity)
        out.writeByte(pitch)
        out.writeByte(yaw)
        out.writeByte(headYaw)
        out.writeVarInt(data)
    }

    override val opcode: Int = 0x1
}
