package com.example.confiadiosnoteolvida.Tarjeta.presentation.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels.TarjetasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdministrarTarjetaScreen(
    viewModel: TarjetasViewModel = hiltViewModel(),
    onRegresar: () -> Unit
) {
    var texto by remember { mutableStateOf("") }
    var cita by remember { mutableStateOf("") }
    var categoria by remember { mutableStateOf("Ansiedad") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Nueva Tarjeta") }) }
    ) { padding ->
        Column(Modifier.padding(padding).padding(16.dp)) {
            OutlinedTextField(value = texto, onValueChange = { texto = it }, label = { Text("Texto") })
            OutlinedTextField(value = cita, onValueChange = { cita = it }, label = { Text("Cita") })

            Text("Categoría seleccionada: $categoria")

            Button(onClick = {
                viewModel.crearTarjeta(texto, cita, categoria)
                onRegresar()
            }) {
                Text("Guardar en BD")
            }
        }
    }
}