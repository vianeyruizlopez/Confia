package com.example.confiadiosnoteolvida.Tarjeta.data.datasources.api

import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models.TarjetaDto
import retrofit2.http.GET

interface TarjetasApi {
    @GET("tarjetas")
    suspend fun getTarjetas(): List<TarjetaDto>
}