package com.valenciacompany.nasa.features.nasa.presentation.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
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
import com.valenciacompany.nasa.features.nasa.presentation.components.ApodCard
import com.valenciacompany.nasa.features.nasa.presentation.components.ApodDetailBottomSheet
import com.valenciacompany.nasa.features.nasa.presentation.viewmodels.ApodViewModel
import com.valenciacompany.nasa.features.nasa.presentation.viewmodels.ApodViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ApodScreen(
    factory: ApodViewModelFactory
) {
    val viewModel: ApodViewModel = viewModel(factory = factory)
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var showDetailSheet by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        viewModel.loadApod()
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        "NASA APOD",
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
                            onClick = { viewModel.loadApod() }
                        ) {
                            Text("Reintentar")
                        }
                    }
                }
                uiState.apod != null -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                    ) {
                        ApodCard(
                            title = uiState.apod!!.title,
                            explanation = uiState.apod!!.explanation,
                            imageUrl = uiState.apod!!.url,
                            copyright = uiState.apod!!.copyright,
                            date = uiState.apod!!.date,
                            onClick = { showDetailSheet = true },
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    if (showDetailSheet && uiState.apod != null) {
                        ApodDetailBottomSheet(
                            title = uiState.apod!!.title,
                            explanation = uiState.apod!!.explanation,
                            imageUrl = uiState.apod!!.url,
                            copyright = uiState.apod!!.copyright,
                            date = uiState.apod!!.date,
                            onDismiss = { showDetailSheet = false }
                        )
                    }
                }
            }
        }
    }
}