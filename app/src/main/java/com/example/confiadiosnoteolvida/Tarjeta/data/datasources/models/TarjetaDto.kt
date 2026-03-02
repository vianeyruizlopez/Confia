package com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models

import com.google.gson.annotations.SerializedName

data class TarjetaDto (
    val id: Int,
    val texto: String,
    val cita: String,
    @SerializedName("categoriaId") 
    val categoriaId: Int,
    @SerializedName("nombreCategoria")
    val nombreCategoria: String
)
