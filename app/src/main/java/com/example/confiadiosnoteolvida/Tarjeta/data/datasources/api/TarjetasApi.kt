package com.example.confiadiosnoteolvida.Tarjeta.data.datasources.api

import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models.TarjetaDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface TarjetasApi {
    @GET("tarjetas/todos")
    suspend fun getTarjetas(): List<TarjetaDto>

    @GET("tarjetas/unica")
    suspend fun obtenerUnicaTarjeta(): TarjetaDto

    @GET("tarjetas/buscar")///para buscar es Query
    suspend fun buscarPorCategoria(@Query("categoria") categoria: String): List<TarjetaDto>

    @POST("tarjetas/crear") ///body es para convertirlo a json
    suspend fun crearTarjeta(@Body tarjeta: TarjetaDto): TarjetaDto

    @PUT("tarjetas/actualizar")
    suspend fun actualizarTarjeta(@Body tarjeta: TarjetaDto): TarjetaDto

    @DELETE("tarjetas/eliminar/{id}")///path es para pasar el id como cuando no lleva nada
    suspend fun eliminarTarjeta(@Path("id") id: Int)
}