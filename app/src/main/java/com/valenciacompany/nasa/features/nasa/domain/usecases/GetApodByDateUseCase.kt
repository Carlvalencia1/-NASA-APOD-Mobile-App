package com.valenciacompany.nasa.features.nasa.domain.usecases

import com.valenciacompany.nasa.features.nasa.domain.entities.Apod
import com.valenciacompany.nasa.features.nasa.domain.repositories.ApodRepository
import java.util.Date

class GetApodByDateUseCase(
    private val repository: ApodRepository
) {

    suspend operator fun invoke(date: Date): Result<Apod> {
        return try {
            val apod = repository.getApodByDate(date)
            Result.success(apod)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}