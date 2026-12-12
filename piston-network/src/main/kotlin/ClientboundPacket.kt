package dev.sleepyswords.piston.network

import dev.sleepyswords.piston.network.NetworkExtensions.writeVarInt
import io.ktor.utils.io.ByteWriteChannel
import io.ktor.utils.io.core.buildPacket
import io.ktor.utils.io.core.remaining
import io.ktor.utils.io.writePacket
import kotlinx.io.Sink

// FIXME: Maybe make this a separate deserialiser like kotlinx serialisation
interface ClientboundPacket {
    fun encode(out: Sink)

    val opcode: Int
}

suspend fun ByteWriteChannel.writeServerPacket(packet: ClientboundPacket) {
    // Maybe use a pool later on
    val packet = buildPacket {
        writeVarInt(packet.opcode)
        packet.encode(this)
    }

    writeVarInt(packet.remaining.toInt())
    writePacket(packet)
}
