package dev.sleepyswords.piston.entity

import dev.sleepyswords.piston.utility.BlockVertex
import kotlin.reflect.KClass

typealias ArchetypeMap = Map<Long, Int>

class EntityManagement {
    data class Record (
        val archetype: Archetype,
        val row: Int,
    )

    val entityIndex: MutableMap<Entity, Record> = mutableMapOf()
    val componentIndex: MutableMap<KClass<*>, ArchetypeMap> = mutableMapOf()
    var entityID: Long = 0

    // Attempt to add a view like structure
    // so components can be stored in continuous memory and can get them easily.

    // Maybe also experiment with providing a POSITION component instead of storing
    // KClass directly.

    // Use the top 32 bytes of an entity to store the archetype.
    // Archetypes would be indexes in an array
    inline fun <reified T: Component> getComponent(entity: Entity): T? {
        val record = entityIndex[entity]
        val archetype = record?.archetype ?: return null;

        val archetypes = componentIndex[T::class] ?: return null
        // Need to return when ?
        val archRecord = archetypes[archetype.archetypeID] ?: return null
        return archetype.columns[archRecord][record.row] as T?
    }

    fun spawn(): Entity {
        return Entity(entityID++)
    }

    // We need special handling for block entities
    // We need to index block entities by their location in the world
    fun spawnBlockEntity(vertex: BlockVertex): Entity {
        return spawn()
    }

//    inline fun <reified T: Component> addComponent(entity: Entity, component: Long): T? {
//
//    }
}
