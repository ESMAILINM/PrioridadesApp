package edu.ucne.prioridadesapp.data.local.repository

import edu.ucne.prioridadesapp.data.local.dao.PrioridadDao
import edu.ucne.prioridadesapp.data.local.mapper.toDomain
import edu.ucne.prioridadesapp.data.local.mapper.toEntity
import edu.ucne.prioridadesapp.data.remote.PrioridadApi
import edu.ucne.prioridadesapp.data.remote.mapper.toDto
import edu.ucne.prioridadesapp.data.remote.mapper.toEntity
import edu.ucne.prioridadesapp.domain.model.Prioridad
import edu.ucne.prioridadesapp.domain.repository.PrioridadRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.launch
import javax.inject.Inject

class PrioridadRepositoryImpl @Inject constructor(
    private val api: PrioridadApi,
    private val dao: PrioridadDao
) : PrioridadRepository {

    /** 🔹 Observa la base local (Room) */
    override fun getPrioridades(): Flow<List<Prioridad>> {
        return dao.observeAll().map { entidades ->
            entidades.map { it.toDomain() }
        }
    }

    override suspend fun getPrioridad(id: Int): Prioridad? {
        return dao.getById(id)?.toDomain()
    }

    override suspend fun insertPrioridad(prioridad: Prioridad) {
        val created = api.postPrioridad(prioridad.toDto())
        dao.upsert(created.toEntity())
    }

    override suspend fun updatePrioridad(prioridad: Prioridad) {
        val id = prioridad.prioridadId
        if (id == 0) throw IllegalArgumentException("PrioridadId inválido para actualizar")
        val updated = api.updatePrioridad(id, prioridad.toDto())
        dao.upsert(updated.toEntity())
    }

    override suspend fun deletePrioridad(id: Int) {
        dao.deleteById(id)
        api.deletePrioridad(id)
    }
    override suspend fun syncPrioridades() {
        try {
            val remoteList = api.getPrioridades()
            dao.clearAll()
            dao.insertAll(remoteList.map { it.toEntity() })
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

}
