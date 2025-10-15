package edu.ucne.prioridadesapp.presentation.prioridades.list

import edu.ucne.prioridadesapp.domain.model.Prioridad

sealed class ListPrioridadUiEvent {
    data class OnDeletePrioridadClick(val prioridad: Prioridad) : ListPrioridadUiEvent()
}