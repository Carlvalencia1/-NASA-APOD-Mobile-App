package com.valenciacompany.nasa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Today
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.valenciacompany.nasa.core.di.AppContainer
import com.valenciacompany.nasa.core.ui.theme.NasaTheme
import com.valenciacompany.nasa.features.nasa.di.ApodModule
import com.valenciacompany.nasa.features.nasa.presentation.screens.ApodListScreen
import com.valenciacompany.nasa.features.nasa.presentation.screens.ApodScreen

class MainActivity : ComponentActivity() {
    private lateinit var appContainer: AppContainer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        appContainer = AppContainer(this)
        val apodModule = ApodModule(appContainer)

        enableEdgeToEdge()
        setContent {
            NasaTheme {
                MainApp(apodModule = apodModule)
            }
        }
    }
}

@Composable
fun MainApp(apodModule: ApodModule) {
    var showHistory by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showHistory = !showHistory },
                modifier = Modifier.navigationBarsPadding()
            ) {
                Icon(
                    imageVector = if (showHistory) Icons.Filled.Today else Icons.Filled.History,
                    contentDescription = if (showHistory) "Ver hoy" else "Ver historial"
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            if (showHistory) {
                // Pantalla de historial
                ApodListScreen(
                    factory = apodModule.provideApodViewModelFactory(),
                    daysBack = 7
                )
            } else {
                // Pantalla principal (imagen del día)
                ApodScreen(
                    factory = apodModule.provideApodViewModelFactory()
                )
            }
        }
    }
}