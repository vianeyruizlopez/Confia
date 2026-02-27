package com.example.confiadiosnoteolvida

import androidx.compose.runtime.Composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "lista") {
        composable("lista") {
            TarjetasScreen(
                onNavegarAAgregar = { navController.navigate("formulario") }
            )
        }


        composable("formulario") {
            AdministrarTarjetaScreen(
                onRegresar = { navController.popBackStack() }
            )
        }
    }
}