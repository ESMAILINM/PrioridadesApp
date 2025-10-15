package edu.ucne.prioridadesapp.data.remote.mapper

import edu.ucne.prioridadesapp.data.local.entity.PrioridadEntity
import edu.ucne.prioridadesapp.data.remote.dto.PrioridadDto
import edu.ucne.prioridadesapp.domain.model.Prioridad

fun Prioridad.toDto(): PrioridadDto = PrioridadDto(
    id = this.prioridadId,
    nombre = this.nombre
)

fun PrioridadDto.toDomain(): Prioridad = Prioridad(
    prioridadId = this.id ?: 0,
    nombre = this.nombre
)

fun PrioridadDto.toEntity(): PrioridadEntity = PrioridadEntity(
    prioridadId = this.id ?: 0,
    nombre = this.nombre
)
