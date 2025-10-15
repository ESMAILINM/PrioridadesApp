package edu.ucne.prioridadesapp.presentation.prioridades.edit

sealed class EditPrioridadUiEvent {
    data class Load(val id: Int) : EditPrioridadUiEvent()
    data class NombreChanged(val value: String) : EditPrioridadUiEvent()
    object Save : EditPrioridadUiEvent()
    object Delete : EditPrioridadUiEvent()
}