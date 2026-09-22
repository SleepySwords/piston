package dev.sleepyswords.piston.entity

import dev.sleepyswords.piston.utility.BitSet

typealias Column = List<Component>

data class Archetype(
    val archetypeID: Long,
    val type: BitSet = BitSet(1024),
    val columns: List<Column>,
) {

}
