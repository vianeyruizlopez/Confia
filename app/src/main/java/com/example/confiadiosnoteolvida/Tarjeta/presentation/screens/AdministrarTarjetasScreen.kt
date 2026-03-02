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

    val tarjetaAEditar = remember(id, uiEstado.Tarjetas) {
        uiEstado.Tarjetas.find { it.id == id }
    }

    var texto by remember { mutableStateOf("") }
    var cita by remember { mutableStateOf("") }
    val categorias = listOf("Ansiedad", "Felicidad", "Tristeza", "Agradecida")
    var categoriaSeleccionada by remember { mutableStateOf(categorias[0]) }

    LaunchedEffect(tarjetaAEditar) {
        tarjetaAEditar?.let {
            texto = it.texto
            cita = it.cita
            categoriaSeleccionada = it.categoria
        }
    }

    LaunchedEffect(Unit) {
        viewModel.operacionExitosa.collectLatest {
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
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            Column(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = texto,
                    onValueChange = { texto = it },
                    label = { Text("Mensaje de Dios") },
                    modifier = Modifier.fillMaxWidth(),
                    minLines = 3,
                    enabled = !uiEstado.isLoading
                )

                OutlinedTextField(
                    value = cita,
                    onValueChange = { cita = it },
                    label = { Text("Cita Bíblica") },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = !uiEstado.isLoading
                )

                Text("Selecciona una Categoría:", style = MaterialTheme.typography.titleMedium)

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    categorias.forEach { nombre ->
                        FilterChip(
                            selected = (categoriaSeleccionada == nombre),
                            onClick = { if (!uiEstado.isLoading) categoriaSeleccionada = nombre },
                            label = { Text(nombre) }
                        )
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        if (texto.isNotBlank() && cita.isNotBlank()) {
                            if (id == 0) {
                                viewModel.crearTarjeta(texto, cita, categoriaSeleccionada)
                            } else {
                                viewModel.actualizarTarjeta(
                                    Tarjeta(id = id, texto = texto, cita = cita, categoria = categoriaSeleccionada)
                                )
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(56.dp),
                    enabled = !uiEstado.isLoading && texto.isNotBlank() && cita.isNotBlank()
                ) {
                    if (uiEstado.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            color = MaterialTheme.colorScheme.onPrimary,
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text(if (id == 0) "Guardar en Servidor" else "Guardar Cambios")
                    }
                }

                if (uiEstado.error != null) {
                    Text(
                        text = "Error: ${uiEstado.error}",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }
        }
    }
}
