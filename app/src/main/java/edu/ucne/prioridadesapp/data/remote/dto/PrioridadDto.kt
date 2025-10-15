package edu.ucne.prioridadesapp.data.remote.dto

import com.squareup.moshi.JsonClass
import edu.ucne.prioridadesapp.data.local.entity.PrioridadEntity

@JsonClass(generateAdapter = true)
data class PrioridadDto(
    val id: Int?,
    val nombre: String
)


