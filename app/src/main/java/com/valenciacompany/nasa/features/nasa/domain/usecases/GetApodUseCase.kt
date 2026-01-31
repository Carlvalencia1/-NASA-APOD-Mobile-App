package com.valenciacompany.nasa.features.nasa.domain.usecases

import com.valenciacompany.nasa.features.nasa.domain.repositories.ApodRepository
import com.valenciacompany.nasa.features.nasa.domain.entities.Apod

class GetApodUseCase(
    private val repository: ApodRepository
) {

    suspend operator fun invoke(date: String? = null): Result<Apod> {
        return try {
            val apod = repository.getApod(date)
            if (apod.title.isBlank()) {
                Result.failure(Exception("No se pudo obtener la imagen del día"))
            } else {
                Result.success(apod)
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}