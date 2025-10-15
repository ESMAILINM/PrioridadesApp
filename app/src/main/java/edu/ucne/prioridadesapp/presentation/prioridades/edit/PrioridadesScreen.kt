package edu.ucne.prioridadesapp.presentation.prioridades.edit

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditPrioridadScreen(
    navController: NavController,
    prioridadId: Int?,
    viewModel: EditPrioridadViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()
    val scope = rememberCoroutineScope()

    LaunchedEffect(prioridadId) {
        viewModel.onEvent(EditPrioridadUiEvent.Load(prioridadId ?: 0))
    }

    LaunchedEffect(state.saved, state.deleted) {
        if (state.saved || state.deleted) {
            navController.popBackStack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (state.isNew) "Nueva Prioridad" else "Editar Prioridad") }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = state.nombre,
                onValueChange = { viewModel.onEvent(EditPrioridadUiEvent.NombreChanged(it)) },
                label = { Text("Nombre de Prioridad") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            Row(horizontalArrangement = Arrangement.spacedBy(16.dp), modifier = Modifier.fillMaxWidth()) {
                Button(
                    onClick = { viewModel.onEvent(EditPrioridadUiEvent.Save) },
                    enabled = !state.isSaving,
                    modifier = Modifier.weight(1f)
                ) {
                    Text(if (state.isNew) "Crear" else "Guardar")
                }

                if (!state.isNew) {
                    OutlinedButton(
                        onClick = { viewModel.onEvent(EditPrioridadUiEvent.Delete) },
                        enabled = !state.isDeleting,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.error
                        )
                    ) {
                        Text("Eliminar")
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            when {
                state.saved -> Text("¡Prioridad guardada correctamente!", color = MaterialTheme.colorScheme.primary)
                state.deleted -> Text("Prioridad eliminada", color = MaterialTheme.colorScheme.error)
                state.error != null -> Text("Error: ${state.error}", color = MaterialTheme.colorScheme.error)
            }
        }
    }
}
