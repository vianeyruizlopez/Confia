package com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.*
import com.example.confiadiosnoteolvida.Tarjeta.presentation.screens.TarjetasUlState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TarjetasViewModel @Inject constructor(
    private val getTarjetaUseCase: GetTarjetaUseCase,
    private val crearTarjetaUseCase: CrearTarjetaUseCase,
    private val eliminarTarjetaUseCase: EliminarTarjetaUseCase,
    private val actualizarTarjetaUseCase: ActualizarTarjetaUseCase,
    private val buscarPorCategoriaUseCase: BuscarPorCategoriaUseCase,
    private val obtenerUnicaTarjetaUseCase: ObtenerUnicaTarjetaUseCase
) : ViewModel() {

    private val _uiEstado = MutableStateFlow(TarjetasUlState())
    val uiEstado = _uiEstado.asStateFlow()

    private val _operacionExitosa = MutableSharedFlow<Unit>()
    val operacionExitosa = _operacionExitosa.asSharedFlow()

    private var listaCompleta: List<Tarjeta> = emptyList()


    var textoForm by mutableStateOf("")
    var citaForm by mutableStateOf("")
    var categoriaForm by mutableStateOf("Ansiedad")

    fun actualizarTexto(nuevo: String) { textoForm = nuevo }
    fun actualizarCita(nuevo: String) { citaForm = nuevo }
    fun actualizarCategoria(nueva: String) { categoriaForm = nueva }

    fun limpiarFormulario() {
        textoForm = ""
        citaForm = ""
        categoriaForm = "Ansiedad"
    }

    fun prepararEdicion(tarjeta: Tarjeta?) {
        if (tarjeta != null) {
            textoForm = tarjeta.texto
            citaForm = tarjeta.cita
            categoriaForm = tarjeta.categoria
        } else {
            limpiarFormulario()
        }
    }


    fun cargarTarjetas() {
        _uiEstado.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            getTarjetaUseCase().fold(
                onSuccess = { lista ->
                    listaCompleta = lista
                    _uiEstado.update { it.copy(isLoading = false, Tarjetas = lista) }
                },
                onFailure = { error ->
                    _uiEstado.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun buscarPorCategoria(categoria: String) {
        _uiEstado.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            buscarPorCategoriaUseCase(categoria).fold(
                onSuccess = { lista ->
                    listaCompleta = lista
                    _uiEstado.update { it.copy(isLoading = false, Tarjetas = lista) }
                },
                onFailure = { error ->
                    _uiEstado.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun crearTarjeta(texto: String, cita: String, categoria: String) {
        viewModelScope.launch {
            _uiEstado.update { it.copy(isLoading = true) }
            val nueva = Tarjeta(id = 0, texto = texto, cita = cita, categoria = categoria)
            crearTarjetaUseCase(nueva).fold(
                onSuccess = {
                    limpiarFormulario()
                    _operacionExitosa.emit(Unit)
                    cargarTarjetas()
                },
                onFailure = { error ->
                    _uiEstado.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun actualizarTarjeta(tarjeta: Tarjeta) {
        viewModelScope.launch {
            _uiEstado.update { it.copy(isLoading = true) }
            actualizarTarjetaUseCase(tarjeta).fold(
                onSuccess = {
                    limpiarFormulario()
                    _operacionExitosa.emit(Unit)
                    cargarTarjetas()
                },
                onFailure = { error ->
                    _uiEstado.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun eliminarTarjeta(id: Int) {
        viewModelScope.launch {
            _uiEstado.update { it.copy(isLoading = true) }
            eliminarTarjetaUseCase(id).fold(
                onSuccess = { cargarTarjetas() },
                onFailure = { error ->
                    _uiEstado.update { it.copy(isLoading = false, error = error.message) }
                }
            )
        }
    }

    fun filtrarTarjetas(texto: String) {
        val listaFiltrada = if (texto.isEmpty()) listaCompleta
        else listaCompleta.filter {
            it.categoria.contains(texto, true) ||
                    it.texto.contains(texto, true) ||
                    it.cita.contains(texto, true)
        }
        _uiEstado.update { it.copy(Tarjetas = listaFiltrada) }
    }
}