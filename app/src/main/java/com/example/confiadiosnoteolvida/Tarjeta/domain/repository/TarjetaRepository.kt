package com.example.confiadiosnoteolvida.Tarjeta.domain.repository

import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta

interface TarjetaRepository {
    suspend fun getTarjetas(): List<Tarjeta>
    suspend fun obtenerUnicaTarjeta(): Tarjeta
    suspend fun buscarPorCategoria(categoria: String): List<Tarjeta>
    suspend fun crearTarjeta(tarjeta: Tarjeta): Tarjeta
    suspend fun actualizarTarjeta(tarjeta: Tarjeta): Tarjeta
    suspend fun eliminarTarjeta(id: Int)

}