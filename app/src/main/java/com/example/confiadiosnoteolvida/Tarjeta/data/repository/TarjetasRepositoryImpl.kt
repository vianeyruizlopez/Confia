package com.example.confiadiosnoteolvida.Tarjeta.data.repository

import android.util.Log
import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.api.TarjetasApi
import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.mapper.toDomain
import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models.TarjetaDto
import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class TarjetaRepositoryImpl @Inject constructor(
    private val api: TarjetasApi
) {

    suspend fun obtenerTodas(): List<Tarjeta> {
        return api.getTarjetas().map { it.toDomain() }
    }

    suspend fun obtenerUnicaTarjeta(): Tarjeta {
        return api.obtenerUnicaTarjeta().toDomain()
    }

    suspend fun buscarPorCategoria(categoria: String): List<Tarjeta> {
        return api.buscarPorCategoria(categoria).map { it.toDomain() }
    }

    suspend fun crearTarjeta(tarjeta: TarjetaDto) {
        api.crearTarjeta(tarjeta)
    }

    suspend fun actualizarTarjeta(tarjeta: TarjetaDto) {
        api.actualizarTarjeta(tarjeta)
    }

    suspend fun eliminarTarjeta(id: Int) {
        api.eliminarTarjeta(id)
    }

}