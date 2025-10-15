package edu.ucne.prioridadesapp.data.local.mapper

import edu.ucne.prioridadesapp.data.local.entity.PrioridadEntity
import edu.ucne.prioridadesapp.domain.model.Prioridad
import edu.ucne.prioridadesapp.data.remote.dto.PrioridadDto

fun PrioridadEntity.toDomain(): Prioridad = Prioridad(
    prioridadId = prioridadId,
    nombre = nombre
)

fun Prioridad.toEntity(): PrioridadEntity = PrioridadEntity(
    prioridadId = prioridadId,
    nombre = nombre
)


