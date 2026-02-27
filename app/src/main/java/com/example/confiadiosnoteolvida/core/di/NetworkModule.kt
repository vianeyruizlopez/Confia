package com.example.confiadiosnoteolvida.core.di

import com.example.confiadiosnoteolvida.Tarjeta.data.datasources.api.TarjetasApi
import com.google.android.datatransport.runtime.dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideRetrofit(): Retrofit {
        return Retrofit.Builder()
            //  "http://192.168.1.85:7000/" la ip de mi lap ipv4
            .baseUrl("http://192.168.1.85:7000/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    @Provides
    @Singleton
    fun provideTarjetasApi(retrofit: Retrofit): TarjetasApi {
        return retrofit.create(TarjetasApi::class.java)
    }
}