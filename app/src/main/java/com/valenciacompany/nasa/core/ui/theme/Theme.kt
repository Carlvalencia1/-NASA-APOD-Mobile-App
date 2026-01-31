package com.valenciacompany.nasa.core.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Si quieres mantener "NasaTheme" como nombre, usa este:
@Composable
fun NasaTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

// O si prefieres mantener "Theme" como nombre:
@Composable
fun Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

// Esquemas de color NASA
private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF0B3D91),    // Azul NASA
    secondary = Color(0xFFFC3D21),  // Rojo NASA
    tertiary = Color(0xFF1E96FC),   // Azul claro
    background = Color(0xFF000814), // Negro espacial
    surface = Color(0xFF001233),    // Azul muy oscuro
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFE6F1FF),
    onSurface = Color(0xFFC3D7FF)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF0B3D91),
    secondary = Color(0xFFFC3D21),
    tertiary = Color(0xFF1E96FC),
    background = Color(0xFFF8F9FA),
    surface = Color.White,
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF1A1A1A),
    onSurface = Color(0xFF333333)
)