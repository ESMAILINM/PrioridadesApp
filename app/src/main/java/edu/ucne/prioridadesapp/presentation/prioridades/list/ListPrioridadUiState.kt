package edu.ucne.prioridadesapp.presentation.prioridad.list

import edu.ucne.prioridadesapp.domain.model.Prioridad

data class ListPrioridadUiState(
    val prioridades: List<Prioridad> = emptyList(),
    val isLoading: Boolean = false
)


