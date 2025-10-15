package edu.ucne.prioridadesapp.presentation.prioridad.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.ucne.prioridadesapp.domain.model.Prioridad
import edu.ucne.prioridadesapp.domain.repository.PrioridadRepository
import edu.ucne.prioridadesapp.presentation.prioridades.list.ListPrioridadUiEvent
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ListPrioridadViewModel @Inject constructor(
    private val repository: PrioridadRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ListPrioridadUiState())
    val state = _state.asStateFlow()

    private var hasLoaded = false

    init {
        loadPrioridades()
    }

    fun loadPrioridades(forceReload: Boolean = false) {
        // 👇 Evita volver a sincronizar si ya están cargadas y no se pide recarga forzada
        if (hasLoaded && !forceReload) return

        viewModelScope.launch {
            try {
                _state.update { it.copy(isLoading = true) }

                // 🔹 Primero sincronizamos desde la API (solo una vez)
                if (!hasLoaded || forceReload) {
                    if (repository is edu.ucne.prioridadesapp.data.local.repository.PrioridadRepositoryImpl) {
                        repository.syncPrioridades()
                    }
                }

                // 🔹 Luego observamos la base local
                repository.getPrioridades().collectLatest { prioridades ->
                    _state.update {
                        it.copy(prioridades = prioridades, isLoading = false)
                    }
                }

                hasLoaded = true

            } catch (e: Exception) {
                e.printStackTrace()
                _state.update { it.copy(isLoading = false) }
            }
        }
    }

    fun onEvent(event: ListPrioridadUiEvent) {
        when (event) {
            is ListPrioridadUiEvent.OnDeletePrioridadClick -> {
                deletePrioridad(event.prioridad)
            }
        }
    }

    private fun deletePrioridad(prioridad: Prioridad) {
        viewModelScope.launch {
            try {
                _state.update {
                    it.copy(
                        prioridades = _state.value.prioridades.filterNot { p -> p.prioridadId == prioridad.prioridadId }
                    )
                }
                repository.deletePrioridad(prioridad.prioridadId)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /** 🔄 Permite recargar manualmente desde el botón Refresh */
    fun refresh() {
        loadPrioridades(forceReload = true)
    }
}
