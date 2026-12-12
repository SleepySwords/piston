package dev.sleepyswords.piston.network.packet.clientbound.status

import dev.sleepyswords.piston.network.ClientboundPacket
import kotlinx.io.Sink

class PongPacket(
    private val timestamp: Long,
) : ClientboundPacket {
    override fun encode(out: Sink) {
        out.writeLong(timestamp)
    }

    override val opcode: Int = 0x01
}
