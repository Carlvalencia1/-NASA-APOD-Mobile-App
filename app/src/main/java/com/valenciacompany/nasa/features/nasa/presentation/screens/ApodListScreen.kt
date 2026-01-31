package com.valenciacompany.nasa.features.nasa.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.valenciacompany.nasa.features.nasa.presentation.components.ApodGridItem
import com.valenciacompany.nasa.features.nasa.presentation.components.ApodDetailBottomSheet
import com.valenciacompany.nasa.features.nasa.presentation.viewmodels.ApodViewModel
import com.valenciacompany.nasa.features.nasa.presentation.viewmodels.ApodViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApodListScreen(
    factory: ApodViewModelFactory,
    daysBack: Int = 7
) {
    val viewModel: ApodViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showDetailSheet by remember { mutableStateOf(false) }
    var selectedApodIndex by remember { mutableStateOf(0) }

    // Cargar lista al inicio
    LaunchedEffect(Unit) {
        viewModel.loadRecentApods(daysBack)
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "NASA APOD - Historial",
                        fontWeight = FontWeight.Bold
                    )
                }
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            when {
                uiState.isLoading -> {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                }
                uiState.error != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center
                    ) {
                        Text(
                            text = "Error",
                            color = Color.Red,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = uiState.error ?: "Error desconocido",
                            modifier = Modifier.padding(top = 8.dp),
                            textAlign = TextAlign.Center
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        Button(
                            onClick = { viewModel.loadRecentApods(daysBack) }
                        ) {
                            Text("Reintentar")
                        }
                    }
                }
                uiState.apodList.isNotEmpty() -> {
                    // Grid de imágenes
                    LazyVerticalGrid(
                        columns = GridCells.Adaptive(minSize = 150.dp),
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(uiState.apodList) { apod ->
                            ApodGridItem(
                                title = apod.title,
                                date = apod.date,
                                imageUrl = apod.url,
                                onClick = {
                                    selectedApodIndex = uiState.apodList.indexOf(apod)
                                    showDetailSheet = true
                                }
                            )
                        }
                    }

                    // Modal de detalle
                    if (showDetailSheet && selectedApodIndex < uiState.apodList.size) {
                        val selectedApod = uiState.apodList[selectedApodIndex]
                        ApodDetailBottomSheet(
                            title = selectedApod.title,
                            explanation = selectedApod.explanation,
                            imageUrl = selectedApod.url,
                            copyright = selectedApod.copyright,
                            date = selectedApod.date,
                            onDismiss = { showDetailSheet = false }
                        )
                    }
                }
                else -> {
                    Text(
                        text = "No hay imágenes disponibles",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
}