package edu.ucne.prioridadesapp.presentation.prioridad.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import edu.ucne.prioridadesapp.domain.model.Prioridad
import edu.ucne.prioridadesapp.navigation.Screen
import edu.ucne.prioridadesapp.presentation.prioridades.list.ListPrioridadUiEvent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListPrioridadScreen(
    navController: NavController,
    viewModel: ListPrioridadViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text( "Prioridades") },
                actions = {
                    IconButton(onClick = { viewModel.loadPrioridades() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Actualizar prioridades")
                    }

                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.PrioridadEdit.createRoute(0)) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Añadir prioridad")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            when {
                state.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }

                state.prioridades.isEmpty() -> {
                    Text(
                        "No hay prioridades registradas. ¡Añade una!",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(state.prioridades, key = { it.prioridadId }) { prioridad ->
                            PrioridadItem(
                                prioridad = prioridad,
                                onClick = {
                                    navController.navigate(Screen.PrioridadEdit.createRoute(prioridad.prioridadId))
                                },
                                onDeleteClick = {
                                    viewModel.onEvent(ListPrioridadUiEvent.OnDeletePrioridadClick(prioridad))
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun PrioridadItem(
    prioridad: Prioridad,
    onClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Botón eliminar
            IconButton(
                onClick = onDeleteClick,
                modifier = Modifier.align(Alignment.TopEnd)
            ) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = "Eliminar prioridad",
                    tint = MaterialTheme.colorScheme.error
                )
            }

            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Nombre: ${prioridad.nombre}",
                    style = MaterialTheme.typography.bodyMedium
                )
            }
        }
    }
}
