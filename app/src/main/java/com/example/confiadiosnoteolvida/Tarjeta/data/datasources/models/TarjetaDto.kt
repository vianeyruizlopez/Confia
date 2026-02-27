package com.example.confiadiosnoteolvida.Tarjeta.data.datasources.models

data class TarjetaDto (
    val id: Int,
    val texto: String,
    val cita: String,
    val categoria_id: Int,
    val nombreCategoria: String
)