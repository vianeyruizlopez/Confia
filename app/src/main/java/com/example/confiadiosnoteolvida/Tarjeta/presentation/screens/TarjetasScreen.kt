package com.example.confiadiosnoteolvida.Tarjeta.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.confiadiosnoteolvida.Tarjeta.presentation.componentes.AdminCard
import com.example.confiadiosnoteolvida.Tarjeta.presentation.componentes.TarjetasCard
import com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels.TarjetasViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TarjetasScreen(
    modo: String,
    viewModel: TarjetasViewModel,
    onBack: () -> Unit,
    onNavigateToForm: (Int?) -> Unit
) {
    val uiEstado by viewModel.uiEstado.collectAsState()
    var textoBusqueda by remember { mutableStateOf("") }
    var mostrandoBusqueda by remember { mutableStateOf(false) }

    fun refrescar() {
        if (modo == "admin") {
            viewModel.cargarTarjetas()
        } else {
            viewModel.buscarPorCategoria(modo)
        }
    }

    LaunchedEffect(modo) {
        refrescar()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { 
                    if (mostrandoBusqueda && modo == "admin") {
                        TextField(
                            value = textoBusqueda,
                            onValueChange = {
                                textoBusqueda = it
                                viewModel.filtrarTarjetas(it)
                            },
                            placeholder = { Text("Buscar...") },
                            singleLine = true,
                            colors = TextFieldDefaults.colors(
                                focusedContainerColor = androidx.compose.ui.graphics.Color.Transparent,
                                unfocusedContainerColor = androidx.compose.ui.graphics.Color.Transparent
                            )
                        )
                    } else {
                        Text(if (modo == "admin") "Administración" else modo)
                    }
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Regresar")
                    }
                },
                actions = {
                    if (modo == "admin") {
                        IconButton(onClick = { mostrandoBusqueda = !mostrandoBusqueda }) {
                            Icon(Icons.Default.Search, contentDescription = "Buscar")
                        }
                    }
                    IconButton(onClick = { refrescar() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "Actualizar")
                    }
                }
            )
        },
        floatingActionButton = {
            if (modo == "admin") {
                FloatingActionButton(onClick = { onNavigateToForm(null) }) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar Tarjeta")
                }
            }
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding).fillMaxSize()) {
            if (uiEstado.isLoading) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            }

            if (uiEstado.error != null) {
                Text(
                    text = "Error: ${uiEstado.error}",
                    color = MaterialTheme.colorScheme.error,
                    modifier = Modifier.padding(16.dp).align(Alignment.Center)
                )
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(bottom = 80.dp)
            ) {
                items(uiEstado.Tarjetas) { tarjeta ->
                    if (modo == "admin") {
                        AdminCard(
                            tarjeta = tarjeta,
                            onDelete = { viewModel.eliminarTarjeta(tarjeta.id) },
                            onEdit = { onNavigateToForm(tarjeta.id) }
                        )
                    } else {
                        TarjetasCard(
                            id = tarjeta.id,
                            texto = tarjeta.texto,
                            cita = tarjeta.cita,
                            categoria = tarjeta.categoria
                        )
                    }
                }
            }
        }
    }
}
