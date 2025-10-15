package edu.ucne.prioridadesapp.presentation.prioridades.edit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.prioridadesapp.domain.repository.PrioridadRepository
import edu.ucne.prioridadesapp.domain.model.Prioridad
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditPrioridadViewModel @Inject constructor(
    private val repository: PrioridadRepository
) : ViewModel() {

    private val _state = MutableStateFlow(EditPrioridadUiState())
    val state = _state.asStateFlow()

    fun onEvent(event: EditPrioridadUiEvent) {
        when (event) {
            is EditPrioridadUiEvent.Load -> loadPrioridades(event.id)
            is EditPrioridadUiEvent.NombreChanged -> _state.value =
                _state.value.copy(nombre = event.value)
            is EditPrioridadUiEvent.Save -> save()
            is EditPrioridadUiEvent.Delete -> delete()
        }
    }

     fun loadPrioridades(id: Int) {
        if (id == 0) {
            _state.value = EditPrioridadUiState(isNew = true)
            return
        }

        viewModelScope.launch {
            try {
                val prioridad = repository.getPrioridad(id)
                prioridad?.let {
                    _state.value = _state.value.copy(
                        prioridadId = it.prioridadId,
                        nombre = it.nombre,
                        isNew = false
                    )
                } ?: run {
                    _state.value = _state.value.copy(error = "Prioridad no encontrada")
                }
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message ?: "Error al cargar prioridad")
            }
        }
    }

    private fun save() {
        viewModelScope.launch {
            try {
                val prioridad = Prioridad(
                    prioridadId = _state.value.prioridadId,
                    nombre = _state.value.nombre
                )

                if (_state.value.isNew || prioridad.prioridadId == 0) {
                    repository.insertPrioridad(prioridad)
                } else {
                    repository.updatePrioridad(prioridad)
                }

                _state.value = _state.value.copy(saved = true)

            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message ?: "Error al guardar prioridad")
            }
        }
    }


    private fun delete() {
        viewModelScope.launch {
            try {
                val id = _state.value.prioridadId
                if (id != 0) {
                    repository.deletePrioridad(id)
                }
                _state.value = _state.value.copy(deleted = true)
            } catch (e: Exception) {
                _state.value = _state.value.copy(error = e.message ?: "Error al eliminar prioridad")
            }
        }
    }
}
