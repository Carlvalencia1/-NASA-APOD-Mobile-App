package com.valenciacompany.nasa.features.nasa.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetApodUseCase
import com.valenciacompany.nasa.features.nasa.domain.usecases.GetRecentApodsUseCase
import com.valenciacompany.nasa.features.nasa.presentation.screens.ApodUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ApodViewModel(
    private val getApodUseCase: GetApodUseCase,
    private val getRecentApodsUseCase: GetRecentApodsUseCase  // ⭐⭐ NUEVO ⭐⭐
) : ViewModel() {

    private val _uiState = MutableStateFlow(ApodUiState())
    val uiState = _uiState.asStateFlow()

    // ⭐⭐ NUEVO: Modo de vista (single vs list) ⭐⭐
    private var viewMode = ViewMode.SINGLE  // SINGLE o LIST

    enum class ViewMode {
        SINGLE,  // Solo la imagen del día
        LIST     // Lista de imágenes anteriores
    }

    fun loadApod(date: String? = null) {
        _uiState.update { it.copy(isLoading = true, error = null) }

        viewModelScope.launch {
            val result = getApodUseCase(date)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { apod ->
                        currentState.copy(
                            isLoading = false,
                            apod = apod,
                            apodList = listOf(apod)  // Convertir a lista
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = error.message ?: "Error al cargar la imagen"
                        )
                    }
                )
            }
        }
    }

    // ⭐⭐ NUEVO: Cargar imágenes recientes ⭐⭐
    fun loadRecentApods(days: Int = 7) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        viewMode = ViewMode.LIST

        viewModelScope.launch {
            val result = getRecentApodsUseCase(days)
            _uiState.update { currentState ->
                result.fold(
                    onSuccess = { apods ->
                        currentState.copy(
                            isLoading = false,
                            apodList = apods,
                            viewMode = ApodUiState.ViewMode.LIST
                        )
                    },
                    onFailure = { error ->
                        currentState.copy(
                            isLoading = false,
                            error = error.message ?: "Error al cargar imágenes"
                        )
                    }
                )
            }
        }
    }

    // ⭐⭐ NUEVO: Cambiar entre modos ⭐⭐
    fun switchToSingleView() {
        viewMode = ViewMode.SINGLE
        loadApod()  // Cargar imagen del día actual
    }

    fun switchToListView(days: Int = 7) {
        loadRecentApods(days)
    }
}