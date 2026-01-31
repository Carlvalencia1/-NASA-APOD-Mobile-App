package com.valenciacompany.nasa.core.di

import android.content.Context
import com.valenciacompany.nasa.BuildConfig
import com.valenciacompany.nasa.core.network.NasaApi
import com.valenciacompany.nasa.features.nasa.data.repositories.ApodRepositoryImpl
import com.valenciacompany.nasa.features.nasa.domain.repositories.ApodRepository
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer(context: Context) {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BuildConfig.BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val nasaApi: NasaApi by lazy {
        retrofit.create(NasaApi::class.java)
    }

    val apodRepository: ApodRepository by lazy {
        ApodRepositoryImpl(nasaApi)
    }
}