package edu.ucne.prioridadesapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import androidx.navigation.NavType
import edu.ucne.prioridadesapp.presentation.prioridad.list.ListPrioridadScreen
import edu.ucne.prioridadesapp.presentation.prioridades.edit.EditPrioridadScreen

@Composable
fun PrioridadesNavHost(
    navController: NavHostController
) {
    NavHost(
        navController = navController,
        startDestination = Screen.PrioridadList.route
    ) {
        composable(Screen.PrioridadList.route) {
            ListPrioridadScreen(navController)
        }
        composable(
            route = Screen.PrioridadEdit.route,
            arguments = listOf(navArgument("prioridadId") { type = NavType.IntType })
        ) { backStackEntry ->
            val prioridadId = backStackEntry.arguments?.getInt("prioridadId") ?: 0
            EditPrioridadScreen(navController, prioridadId)
        }
    }
}
