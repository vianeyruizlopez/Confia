package com.example.confiadiosnoteolvida.Tarjeta.domain.usercases

import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class ActualizarTarjetaUseCase @Inject constructor(
    private val repository: TarjetaRepository//instancia del servicio para aceder a los metodos del repositorio
){
    suspend operator fun invoke(tarjeta: Tarjeta): Result<Tarjeta> {
        return try {
            val resultado = repository.actualizarTarjeta(tarjeta)
            Result.success(resultado)
        }
        catch (e: Exception) {
            Result.failure(e)
        }
    }
}