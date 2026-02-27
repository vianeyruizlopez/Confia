package com.example.confiadiosnoteolvida.Tarjeta.domain.usercases

import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class EliminarTarjetaUseCase @Inject constructor(
    private val repository: TarjetaRepository
) {
    suspend operator fun invoke(id: Int): Result<Unit> {
        return try {
            repository.eliminarTarjeta(id)
            Result.success(Unit)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}