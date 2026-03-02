package com.example.confiadiosnoteolvida.Tarjeta.data.repository

import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.api.TarjetasApi
import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.mapper.toDomain
import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models.TarjetaDto
import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class TarjetaRepositoryImpl @Inject constructor(
    private val api: TarjetasApi
) : TarjetaRepository {

    override suspend fun getTarjetas(): List<Tarjeta> {
        return api.getTarjetas().map { it.toDomain() }
    }

    override suspend fun obtenerUnicaTarjeta(): Tarjeta {
        return api.obtenerUnicaTarjeta().toDomain()
    }

    override suspend fun buscarPorCategoria(categoria: String): List<Tarjeta> {
        return api.buscarPorCategoria(categoria).map { it.toDomain() }
    }

    private fun obtenerIdDeCategoria(nombre: String): Int {
        return when (nombre) {
            "Ansiedad" -> 1
            "Tristeza" -> 2
            "Felicidad" -> 3
            "Agradecida" -> 4
            else -> 1
        }
    }

    override suspend fun crearTarjeta(tarjeta: Tarjeta): Tarjeta {
        val dto = TarjetaDto(
            id = 0,
            texto = tarjeta.texto,
            cita = tarjeta.cita,
            categoriaId = obtenerIdDeCategoria(tarjeta.categoria),
            nombreCategoria = tarjeta.categoria
        )
        return try {
            api.crearTarjeta(dto)
            tarjeta
        } catch (e: Exception) {
            tarjeta
        }
    }

    override suspend fun actualizarTarjeta(tarjeta: Tarjeta): Tarjeta {
        val dto = TarjetaDto(
            id = tarjeta.id,
            texto = tarjeta.texto,
            cita = tarjeta.cita,
            categoriaId = obtenerIdDeCategoria(tarjeta.categoria),
            nombreCategoria = tarjeta.categoria
        )
        return try {
            api.actualizarTarjeta(dto)
            tarjeta
        } catch (e: Exception) {
            tarjeta
        }
    }

    override suspend fun eliminarTarjeta(id: Int) {
        try {
            api.eliminarTarjeta(id)
        } catch (e: Exception) {
            e.printStackTrace()
            throw e
        }
    }
}
