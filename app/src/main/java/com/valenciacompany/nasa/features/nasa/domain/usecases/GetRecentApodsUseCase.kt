package com.valenciacompany.nasa.features.nasa.domain.usecases

import com.valenciacompany.nasa.features.nasa.domain.entities.Apod
import com.valenciacompany.nasa.features.nasa.domain.repositories.ApodRepository

class GetRecentApodsUseCase(
    private val repository: ApodRepository
) {

    suspend operator fun invoke(days: Int = 7): Result<List<Apod>> {
        return try {
            val apods = repository.getRecentApods(days)
            if (apods.isEmpty()) {
                Result.failure(Exception("No se encontraron imágenes para los últimos $days días"))
            } else {
                Result.success(apods)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}