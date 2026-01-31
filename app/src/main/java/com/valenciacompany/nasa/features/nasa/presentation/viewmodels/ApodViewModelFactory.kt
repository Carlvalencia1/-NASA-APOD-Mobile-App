package com.valenciacompany.nasa.features.nasa.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetApodUseCase
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetRecentApodsUseCase

class ApodViewModelFactory(
    private val getApodUseCase: GetApodUseCase,
    private val getRecentApodsUseCase: GetRecentApodsUseCase  // ⭐⭐ AGREGAR ⭐⭐
) : ViewModelProvider.Factory {

    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ApodViewModel::class.java)) {
            return ApodViewModel(
                getApodUseCase = getApodUseCase,
                getRecentApodsUseCase = getRecentApodsUseCase  // ⭐⭐ PASAR EL SEGUNDO PARÁMETRO ⭐⭐
            ) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
}