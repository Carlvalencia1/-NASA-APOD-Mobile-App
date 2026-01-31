package com.valenciacompany.nasa.features.nasa.di

import com.valenciacompany.nasa.core.di.AppContainer
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetApodUseCase
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetRecentApodsUseCase  // ⭐⭐ IMPORTAR ⭐⭐
import com.valenciacompany.nasa.features.nasa.presentation.viewmodels.ApodViewModelFactory

class ApodModule(
    private val appContainer: AppContainer
) {

    private fun provideGetApodUseCase(): GetApodUseCase {
        return GetApodUseCase(appContainer.apodRepository)
    }

    // ⭐⭐ NUEVO: Crear el segundo UseCase ⭐⭐
    private fun provideGetRecentApodsUseCase(): GetRecentApodsUseCase {
        return GetRecentApodsUseCase(appContainer.apodRepository)
    }

    fun provideApodViewModelFactory(): ApodViewModelFactory {
        return ApodViewModelFactory(
            getApodUseCase = provideGetApodUseCase(),
            getRecentApodsUseCase = provideGetRecentApodsUseCase()
        )
    }
}