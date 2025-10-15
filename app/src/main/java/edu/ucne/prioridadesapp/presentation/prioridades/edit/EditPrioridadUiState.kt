package edu.ucne.prioridadesapp.presentation.prioridades.edit
data class EditPrioridadUiState(
    val prioridadId: Int = 0,
    val nombre: String = "",
    val isNew: Boolean = true,
    val isSaving: Boolean = false,
    val isDeleting: Boolean = false,
    val saved: Boolean = false,
    val deleted: Boolean = false,
    val error: String? = null
)