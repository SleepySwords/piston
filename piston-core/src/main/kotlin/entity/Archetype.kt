package dev.sleepyswords.piston.entity

import dev.sleepyswords.piston.utility.BitSet
import kotlin.reflect.KClass

typealias Column = MutableList<Component>

data class Archetype(
    val archetypeID: Long,
    val type: BitSet,
    val columns: MutableList<Column>,

    // Slightly ugly keeping the record here
    // This is required as we might need to update the record on removal
    val records: MutableList<EntityManagement.Record>,

    val componentToColumn: MutableMap<Int, Int>,
    val edges: MutableMap<KClass<*>, ArchetypeEdge>,
)

data class ArchetypeEdge(
    val add: Archetype,
    val remove: Archetype,
)
