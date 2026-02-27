package com.example.confiadiosnoteolvida.Tarjeta.domain.usercases

import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class ObtenerUnicaTarjetaUseCase @Inject constructor(
    private val repository: TarjetaRepository
){
    suspend operator fun invoke(): Result<Tarjeta> {
        return try {
            val resultado = repository.obtenerUnicaTarjeta()
            Result.success(resultado)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

}