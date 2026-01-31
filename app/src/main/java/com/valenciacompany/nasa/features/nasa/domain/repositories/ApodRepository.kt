package com.valenciacompany.nasa.features.nasa.domain.repositories

import com.valenciacompany.nasa.features.nasa.domain.entities.Apod
import java.util.Date

interface ApodRepository {
    suspend fun getApod(date: String? = null): Apod
    suspend fun getApodsByRange(startDate: String, endDate: String): List<Apod>

    suspend fun getRecentApods(days: Int = 7): List<Apod>

    suspend fun getApodByDate(date: Date): Apod
}