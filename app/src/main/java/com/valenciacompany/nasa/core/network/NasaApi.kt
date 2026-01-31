package com.valenciacompany.nasa.core.network

import com.valenciacompany.nasa.features.nasa.data.datasources.remote.model.ApodResponse
import com.valenciacompany.nasa.BuildConfig
import retrofit2.http.GET
import retrofit2.http.Query


interface NasaApi {
    @GET("planetary/apod")
    suspend fun getApod(
        @Query("api_key") apiKey: String = BuildConfig.NASA_API_KEY,
        @Query("date") date: String? = null,           // Fecha específica
        @Query("start_date") startDate: String? = null, // Fecha inicio
        @Query("end_date") endDate: String? = null,     // Fecha fin
        @Query("count") count: Int? = null              // Cantidad aleatoria
    ): ApodResponse

    @GET("planetary/apod")
    suspend fun getApodsInRange(
        @Query("api_key") apiKey: String = BuildConfig.NASA_API_KEY,
        @Query("start_date") startDate: String,
        @Query("end_date") endDate: String
    ): List<ApodResponse>  // La API devuelve lista cuando usas range
}