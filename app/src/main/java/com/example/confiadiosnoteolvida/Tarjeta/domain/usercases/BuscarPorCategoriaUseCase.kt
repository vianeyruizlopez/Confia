package com.example.confiadiosnoteolvida.Tarjeta.domain.usercases

import com.example.confiadiosnoteolvida.Tarjeta.domain.entities.Tarjeta
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import javax.inject.Inject

class BuscarPorCategoriaUseCase @Inject constructor(
    private val repository: TarjetaRepository
){
    suspend operator fun invoke(categoria: String): Result<List<Tarjeta>> {
        return try {
            val listaTarjeta = repository.buscarPorCategoria(categoria)
            Result.success(listaTarjeta)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}