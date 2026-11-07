package dev.sleepyswords.piston.utility

import dev.sleepyswords.piston.Utility

class BitSet(
    private val nBits: Int = 0,
    val backingArray: LongArray = LongArray(Utility.ceilDiv(nBits, Long.SIZE_BITS))
) : Iterable<Boolean> {
    // TODO: resize automatically
    operator fun set(
        index: Int,
        value: Boolean,
    ) {
        val longIndex = index / 64
        val bitIndex = index % 64
        var l = backingArray[longIndex]

        val mask = (1L shl bitIndex)
        l = l and mask.inv()
        if (value) l = l or mask

        backingArray[longIndex] = l
    }

    operator fun get(index: Int): Boolean {
        val longIndex = index / 64
        val bitIndex = index % 64
        val l = backingArray[longIndex]

        val value = (l shr bitIndex) and 1
        return value.toInt() != 0
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as BitSet

        return backingArray.contentEquals(other.backingArray)
    }

    override fun hashCode(): Int {
        return backingArray.contentHashCode()
    }

    override fun iterator(): Iterator<Boolean> {
        return object : Iterator<Boolean> {
            private var current = 0

            override fun next(): Boolean {
                return get(current++)
            }

            override fun hasNext(): Boolean {
                return current < nBits
            }
        }
    }

    fun clone(): BitSet {
        return BitSet(nBits = nBits, backingArray = backingArray.clone())
    }
}
