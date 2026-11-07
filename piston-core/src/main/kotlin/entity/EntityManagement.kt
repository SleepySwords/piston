package dev.sleepyswords.piston.entity

import dev.sleepyswords.piston.utility.BitSet
import dev.sleepyswords.piston.utility.BlockVertex
import dev.sleepyswords.piston.utility.removeSwap
import kotlin.collections.mutableListOf
import kotlin.reflect.KClass

class EntityManagement {
    data class Record (
        var archetype: Archetype,
        var row: Int,
    )

    val entityIndex: MutableMap<Entity, Record> = mutableMapOf()
    private val archetypes: MutableMap<BitSet, Archetype> = mutableMapOf()
    private var entityID: Long = 0

    val componentIDs: MutableMap<KClass<*>, Int> = mutableMapOf()
    private var componentID: Int = 0

    private var archetypeID: Long = 0

    // Attempt to add a view like structure
    // so components can be stored in continuous memory and can get them easily.

    // Maybe also experiment with providing a POSITION component instead of storing
    // KClass directly.

    // Use the top 32 bytes of an entity to store the archetype.
    // Archetypes would be indexes in an array
    inline fun <reified T: Component> getComponent(entity: Entity): T? {
        val componentID = componentIDs[T::class] ?: return null
        val record = entityIndex[entity] ?: return null
        return getComponent(record, componentID) as T?
    }

    fun getComponent(record: Record, componentID: Int): Component? {
        val archetype = record.archetype;

        val columnIndex = archetype.componentToColumn[componentID] ?: return null
        return archetype.columns[columnIndex][record.row]
    }

    fun spawn(): Entity {
        val archetype = createArchetype(BitSet(1024))
        val entity = Entity(entityID++)
        val record = Record(archetype, archetype.records.size)
        archetype.records.add(record)
        entityIndex[entity] = record

        return entity
    }

    // We need special handling for block entities
    // We need to index block entities by their location in the world
    fun spawnBlockEntity(vertex: BlockVertex): Entity {
        return spawn()
    }

    private fun moveEntity(
        archetype: Archetype,
        record: Record,
        newArchetype: Archetype,
        component: Component,
        componentID: Int,
    ) {
        val lastRecord = archetype.records.last()
        val currentRow = record.row
        archetype.componentToColumn.forEach { (id, i) ->
            val archetype = record.archetype;

            val columnIndex = archetype.componentToColumn[id] ?: return
            archetype.columns[columnIndex].removeSwap(index = record.row)

            val newColumnIndex = newArchetype.componentToColumn[id] ?: return
            newArchetype.columns[newColumnIndex].add(component)
        }
        archetype.records.removeSwap(index = currentRow)
        lastRecord.row = currentRow

        val newColumnIndex = newArchetype.componentToColumn[componentID] ?: return
        newArchetype.columns[newColumnIndex].add(component)
        newArchetype.records.add(record)
    }

    private fun createArchetype(type: BitSet): Archetype {
        val columns = mutableListOf<Column>()
        val componentToColumn = mutableMapOf<Int, Int>()
        for (entry in componentIDs.entries) {
            if (type[entry.value]) {
                componentToColumn[entry.value] = columns.size
                columns.add(mutableListOf())
            }
        }

        return Archetype(archetypeID++,
            type = type,
            columns = columns,
            componentToColumn = componentToColumn,
            edges = mutableMapOf(),
            records = mutableListOf(),
        )
    }

    fun <T: Component> addComponent(clazz: KClass<T>, entity: Entity, component: T) {
        val record = entityIndex[entity]
        val archetype = record?.archetype ?: return;
        val componentID = componentIDs.getOrPut(clazz) { componentID++ }
        val edge = archetype.edges.getOrPut(clazz) {
            val newType = archetype.type.clone()
            newType[componentID] = true

            val newArchetype = archetypes.getOrPut(newType) {
                createArchetype(newType)
            }
            ArchetypeEdge(
                add = newArchetype,
                remove = archetype,
            )
        }

        // Migrate this entity over
        moveEntity(archetype, record = record, newArchetype = edge.add, component, componentID)
    }

    inline fun <reified T: Component> addComponent(entity: Entity, component: T) {
        addComponent(T::class, entity, component)
    }
}
