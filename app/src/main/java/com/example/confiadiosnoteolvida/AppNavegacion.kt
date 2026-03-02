package com.example.confiadiosnoteolvida

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.confiadiosnoteolvida.Tarjeta.presentation.screens.*
import com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels.TarjetasViewModel

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()
    val viewModel: TarjetasViewModel = hiltViewModel()

    NavHost(navController = navController, startDestination = "menu") {

        composable("menu") {
            MenuPrincipalScreen { ruta -> navController.navigate(ruta) }
        }

        composable(
            route = "tarjetas/{modo}",
            arguments = listOf(navArgument("modo") { type = NavType.StringType })
        ) { backStackEntry ->
            val modo = backStackEntry.arguments?.getString("modo") ?: "admin"
            TarjetasScreen(
                modo = modo,
                viewModel = viewModel, // Usamos el mismo viewModel para consistencia
                onBack = { navController.popBackStack() },
                onNavigateToForm = { id ->
                    val ruta = if (id == null) "formulario" else "formulario?id=$id"
                    navController.navigate(ruta)
                }
            )
        }

        composable(
            route = "formulario?id={id}",
            arguments = listOf(
                navArgument("id") {
                    type = NavType.IntType
                    defaultValue = 0
                }
            )
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt("id") ?: 0
            AdministrarTarjetaScreen(
                id = id,
                viewModel = viewModel,
                onRegresar = { navController.popBackStack() }
            )
        }
    }
}