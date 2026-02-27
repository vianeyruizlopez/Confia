package com.example.confiadiosnoteolvida.Tarjeta.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.ActualizarTarjetaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.BuscarPorCategoriaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.CrearTarjetaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.EliminarTarjetaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.GetTarjetaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.domain.usercases.ObtenerUnicaTarjetaUseCase
import com.example.confiadiosnoteolvida.Tarjeta.presentation.screens.TarjetasUlState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TarjetasViewModel @Inject constructor (
    private val getTarjetaUseCase: GetTarjetaUseCase,
    private val crearTarjetaUseCase: CrearTarjetaUseCase,
    private val eliminarTarjetaUseCase: EliminarTarjetaUseCase,
    private val actualizarTarjetaUseCase: ActualizarTarjetaUseCase,
    private val obtenerUnicaTarjetaUseCase: ObtenerUnicaTarjetaUseCase,
    private val buscarPorCategoriaUseCase: BuscarPorCategoriaUseCase
): ViewModel() {
    private val _uiEstado = MutableStateFlow(TarjetasUlState())
    val uiEstado = _uiEstado.asStateFlow()

    private var listaCompleta: List<Tarjeta> = emptyList()

    init {
        cargarTarjetas()
    }

    private fun cargarTarjetas() {
        _uiEstado.update { it.copy(isLoading = true) }
        viewModelScope.launch {
            val resultado = getTarjetaUseCase()
            _uiEstado.update{ estadoActual ->
                resultado.fold(
                    onSuccess = { lista ->
                        listaCompleta = lista
                        estadoActual.copy(isLoading = false, Tarjetas = lista)
                    },
                    onFailure = { error ->
                        estadoActual.copy(isLoading = false, error = error.message)
                    }
                )
            }
        }

    }
    fun crearTarjeta(texto: String, cita: String, categoria: String) {
        viewModelScope.launch {
            _uiEstado.update { it.copy(isLoading = true) }
            val nuevaTarjeta = Tarjeta(id = 0, texto = texto, cita = cita, categoria = categoria)

            crearTarjetaUseCase(nuevaTarjeta).onSuccess {
                cargarTarjetas()
            }.onFailure { error ->
                _uiEstado.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }

    fun actualizarTarjeta(tarjeta: Tarjeta) {
        viewModelScope.launch {
            _uiEstado.update { it.copy(isLoading = true) }
            actualizarTarjetaUseCase(tarjeta).onSuccess {
                cargarTarjetas()
            }.onFailure { error ->
                _uiEstado.update { it.copy(isLoading = false, error = error.message) }
            }
        }
    }

    fun eliminarTarjeta(id: Int) {
        viewModelScope.launch {
            eliminarTarjetaUseCase(id).onSuccess {
                cargarTarjetas()
            }
        }
    }
    fun filtrarTarjetas(texto: String) {
        val listaFiltrada = if (texto.isEmpty()) {
            listaCompleta
        } else {
            listaCompleta.filter { tarjeta ->
                tarjeta.categoria.contains(texto, ignoreCase = true) ||
                        tarjeta.texto.contains(texto, ignoreCase = true)
            }
        }
        _uiEstado.update { it.copy(Tarjetas = listaFiltrada) }
    }

}

