package com.valenciacompany.nasa.features.nasa.data.datasources.remote.model

import com.google.gson.annotations.SerializedName

// Para respuesta individual
data class ApodResponse(
    @SerializedName("date") val date: String,
    @SerializedName("explanation") val explanation: String,
    @SerializedName("hdurl") val hdUrl: String?,
    @SerializedName("media_type") val mediaType: String,
    @SerializedName("service_version") val serviceVersion: String,
    @SerializedName("title") val title: String,
    @SerializedName("url") val url: String,
    @SerializedName("copyright") val copyright: String?
)

// ⭐⭐ NUEVO: Para respuesta de múltiples APODs ⭐⭐
typealias ApodListResponse = List<ApodResponse>