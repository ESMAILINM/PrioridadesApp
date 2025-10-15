package edu.ucne.prioridadesapp.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prioridad")
data class PrioridadEntity(
    @PrimaryKey(autoGenerate = true)
    val prioridadId: Int = 0,
    val nombre: String
)
