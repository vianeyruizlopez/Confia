package com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels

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

    fun cargarTarjetaAlAzar(categoria: String) {
        _uiEstado.update { it.copy(isLoading = true, error = null) }
        viewModelScope.launch {
            // Reutilizamos buscarPorCategoria y seleccionamos una al azar
            buscarPorCategoriaUseCase(categoria).fold(
                onSuccess = { lista ->
                    if (lista.isNotEmpty()) {
                        val alAzar = lista.random()
                        _uiEstado.update { it.copy(isLoading = false, Tarjetas = listOf(alAzar)) }
                    } else {
                        _uiEstado.update { it.copy(isLoading = false, Tarjetas = emptyList(), error = "No hay tarjetas") }
                    }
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
            it.categoria.contains(texto, true) || it.texto.contains(texto, true) || it.cita.contains(texto, true)
        }
        _uiEstado.update { it.copy(Tarjetas = listaFiltrada) }
    }
}
