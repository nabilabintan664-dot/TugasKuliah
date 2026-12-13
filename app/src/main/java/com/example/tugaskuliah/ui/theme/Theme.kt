package com.example.tugaskuliah.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val PinkColorScheme = lightColorScheme(
    primary = Color(0xFFD81B60),
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFFD9E2),
    onPrimaryContainer = Color(0xFF3E001D),
    secondary = Color(0xFFAD4A6B),
    secondaryContainer = Color(0xFFFFD9E2),
    background = Color(0xFFFFF5F8),
    surface = Color(0xFFFFF5F8),
    surfaceVariant = Color(0xFFFCE4EC),
    surfaceContainerHighest = Color(0xFFFCE4EC)
)

@Composable
fun TugasKuliahTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = PinkColorScheme,
        typography = Typography,
        content = content
    )
}