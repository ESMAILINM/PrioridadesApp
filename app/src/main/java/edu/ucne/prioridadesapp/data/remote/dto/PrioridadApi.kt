package edu.ucne.prioridadesapp.data.remote

import edu.ucne.prioridadesapp.data.remote.dto.PrioridadDto
import edu.ucne.prioridadesapp.domain.model.Prioridad
import retrofit2.Response
import retrofit2.http.*

interface PrioridadApi {
    @GET("api/prioridades")
    suspend fun getPrioridades(): List<Prioridad>

    @POST("api/prioridades")
    suspend fun postPrioridad(@Body prioridad: PrioridadDto): Prioridad

    @DELETE("prioridades/{id}")
    suspend fun deletePrioridad(@Path("id") id: Int): Response<Unit>
    @PUT("prioridades/{id}")

    suspend fun updatePrioridad(@Path("id") id: Int, @Body prioridad: PrioridadDto): PrioridadDto


}
