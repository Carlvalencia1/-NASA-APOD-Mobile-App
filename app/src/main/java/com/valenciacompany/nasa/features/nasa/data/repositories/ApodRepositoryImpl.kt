package com.valenciacompany.nasa.features.nasa.data.repositories

import com.valenciacompany.nasa.core.network.NasaApi
import com.valenciacompany.nasa.features.nasa.data.datasources.remote.mapper.toDomain
import com.valenciacompany.nasa.features.nasa.domain.repositories.ApodRepository
import com.valenciacompany.nasa.features.nasa.domain.entities.Apod
import java.text.SimpleDateFormat
import java.util.*

class ApodRepositoryImpl(
    private val api: NasaApi
) : ApodRepository {

    override suspend fun getApod(date: String?): Apod {
        val response = api.getApod(date = date)
        return response.toDomain()
    }

    // ⭐⭐ NUEVO: Obtener APODs por rango de fechas ⭐⭐
    override suspend fun getApodsByRange(startDate: String, endDate: String): List<Apod> {
        val response = api.getApodsInRange(startDate = startDate, endDate = endDate)
        return response.map { it.toDomain() }
    }

    // ⭐⭐ NUEVO: Obtener APODs de los últimos N días ⭐⭐
    override suspend fun getRecentApods(days: Int): List<Apod> {
        val calendar = Calendar.getInstance()
        val endDate = formatDate(calendar.time)

        calendar.add(Calendar.DAY_OF_YEAR, -days + 1)
        val startDate = formatDate(calendar.time)

        return getApodsByRange(startDate, endDate)
    }

    // ⭐⭐ NUEVO: Obtener APOD por fecha específica ⭐⭐
    override suspend fun getApodByDate(date: Date): Apod {
        val dateStr = formatDate(date)
        return getApod(dateStr)
    }

    private fun formatDate(date: Date): String {
        val formatter = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        return formatter.format(date)
    }
}