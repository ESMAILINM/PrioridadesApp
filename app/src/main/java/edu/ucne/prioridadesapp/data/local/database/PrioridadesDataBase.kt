package edu.ucne.prioridadesapp.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import edu.ucne.prioridadesapp.data.local.dao.PrioridadDao
import edu.ucne.prioridadesapp.data.local.entity.PrioridadEntity

@Database(
    entities = [PrioridadEntity::class],
    version = 2,
    exportSchema = false
)
abstract class PrioridadesDataBase : RoomDatabase() {
    abstract fun prioridadDao(): PrioridadDao
}

