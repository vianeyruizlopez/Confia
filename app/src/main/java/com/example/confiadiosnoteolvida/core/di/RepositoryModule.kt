package com.example.confiadiosnoteolvida.core.di

import com.example.confiadiosnoteolvida.Tarjeta.data.repository.TarjetaRepositoryImpl
import com.example.confiadiosnoteolvida.Tarjeta.domain.repository.TarjetaRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindTarjetaRepository(
        tarjetaRepositoryImpl: TarjetaRepositoryImpl
    ): TarjetaRepository
}