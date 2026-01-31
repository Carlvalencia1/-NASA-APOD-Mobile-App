package com.valenciacompany.nasa.features.nasa.presentation.screens

import com.valenciacompany.nasa.features.nasa.domain.entities.Apod

data class ApodUiState(
    val isLoading: Boolean = false,
    val apod: Apod? = null,
    val apodList: List<Apod> = emptyList(),  // ⭐⭐ NUEVO: Lista de APODs ⭐⭐
    val error: String? = null,
    val viewMode: ViewMode = ViewMode.SINGLE  // ⭐⭐ NUEVO: Modo de vista ⭐⭐
) {
    enum class ViewMode {
        SINGLE,  // Vista individual
        LIST     // Vista de lista/grid
    }
}