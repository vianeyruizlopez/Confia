package com.example.confiadiosnoteolvida.Tarjeta.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels.TarjetasViewModel
import kotlinx.coroutines.flow.collectLatest

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AdministrarTarjetaScreen(
    id: Int = 0,
    viewModel: TarjetasViewModel,
    onRegresar: () -> Unit
) {
    val uiEstado by viewModel.uiEstado.collectAsState()


    LaunchedEffect(id, uiEstado.Tarjetas) {
        val tarjeta = uiEstado.Tarjetas.find { it.id == id }
        viewModel.prepararEdicion(tarjeta)
    }


    LaunchedEffect(Unit) {
        viewModel.operacionExitosa.collectLatest {
            viewModel.limpiarFormulario()
            onRegresar()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (id == 0) "Crear Nueva Tarjeta" else "Editar Tarjeta") },
                navigationIcon = {
                    IconButton(onClick = onRegresar) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Atrás")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = viewModel.textoForm, // Usamos el del ViewModel
                onValueChange = { viewModel.actualizarTexto(it) },
                label = { Text("Mensaje de Dios") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                enabled = !uiEstado.isLoading
            )

            OutlinedTextField(
                value = viewModel.citaForm, // Usamos el del ViewModel
                onValueChange = { viewModel.actualizarCita(it) },
                label = { Text("Cita Bíblica") },
                modifier = Modifier.fillMaxWidth(),
                enabled = !uiEstado.isLoading
            )

            Text("Categoría:", style = MaterialTheme.typography.titleMedium)

            val categorias = listOf("Ansiedad", "Felicidad", "Tristeza", "Agradecida")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categorias.forEach { nombre ->
                    FilterChip(
                        selected = (viewModel.categoriaForm == nombre),
                        onClick = { viewModel.actualizarCategoria(nombre) },
                        label = { Text(nombre) }
                    )
                }
            }

            Button(
                onClick = {
                    if (id == 0) {
                        viewModel.crearTarjeta(viewModel.textoForm, viewModel.citaForm, viewModel.categoriaForm)
                    } else {
                        viewModel.actualizarTarjeta(
                            Tarjeta(id = id, texto = viewModel.textoForm, cita = viewModel.citaForm, categoria = viewModel.categoriaForm)
                        )
                    }
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                enabled = !uiEstado.isLoading && viewModel.textoForm.isNotBlank() && viewModel.citaForm.isNotBlank()
            ) {
                if (uiEstado.isLoading) {
                    CircularProgressIndicator(
                        modifier = Modifier.size(24.dp), // El tamaño va dentro del Modifier
                        color = MaterialTheme.colorScheme.onPrimary,
                        strokeWidth = 2.dp
                    )
                } else {
                    Text("Guardar")
                }
            }
        }
    }
}