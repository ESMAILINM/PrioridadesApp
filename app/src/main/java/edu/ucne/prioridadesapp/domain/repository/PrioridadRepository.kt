package edu.ucne.prioridadesapp.domain.repository

import edu.ucne.prioridadesapp.domain.model.Prioridad
import kotlinx.coroutines.flow.Flow

interface PrioridadRepository {
        fun getPrioridades(): Flow<List<Prioridad>>
        suspend fun getPrioridad(id: Int): Prioridad?
        suspend fun insertPrioridad(prioridad: Prioridad)
        suspend fun updatePrioridad(prioridad: Prioridad)
        suspend fun deletePrioridad(id: Int)
        suspend fun syncPrioridades()

}
