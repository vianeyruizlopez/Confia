package com.example.confiadiosnoteolvida.Tarjeta.domain.usercases

import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject


class CrearTarjetaUseCase @Inject constructor(
    private val repository: TarjetaRepository
) {
    suspend operator fun invoke(tarjeta: Tarjeta): Result<Tarjeta> {
        return try {
            val resultado = repository.crearTarjeta(tarjeta)
            Result.success(resultado)
        }
        catch (e: Exception) {
            Result.failure(e)
        }

    }

}
