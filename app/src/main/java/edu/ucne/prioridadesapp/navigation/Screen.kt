package edu.ucne.prioridadesapp.navigation

sealed class Screen(val route: String) {
    object PrioridadList : Screen("prioridad_list")
    object PrioridadEdit : Screen("prioridad/{prioridadId}") {
        fun createRoute(prioridadId: Int) = "prioridad/$prioridadId"
    }
}
