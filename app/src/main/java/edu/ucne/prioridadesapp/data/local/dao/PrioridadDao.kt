package edu.ucne.prioridadesapp.data.local.dao

import androidx.room.*
import edu.ucne.prioridadesapp.data.local.entity.PrioridadEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PrioridadDao {

    @Query("SELECT * FROM prioridad ORDER BY prioridadId DESC")
    fun observeAll(): Flow<List<PrioridadEntity>>

    @Query("SELECT * FROM prioridad WHERE prioridadId = :id")
    suspend fun getById(id: Int): PrioridadEntity?
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(prioridades: List<PrioridadEntity>)

    @Query("DELETE FROM Prioridad")
    suspend fun clearAll()
    @Upsert
    suspend fun upsert(prioridad: PrioridadEntity): Long

    @Delete
    suspend fun delete(prioridad: PrioridadEntity)

    @Query("DELETE FROM prioridad WHERE prioridadId = :id")
    suspend fun deleteById(id: Int)
}
