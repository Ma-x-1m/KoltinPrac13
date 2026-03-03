package com.example.koltinprac13.presentation.ui.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.material3.MaterialTheme

@Composable
fun ExchangeRateAppTheme(content: @Composable () -> Unit) {
    val lightColorScheme = lightColorScheme(
        primary = Color(0xFF006687),
        background = Color.White,
        surface = Color.White
    )

    MaterialTheme(
        colorScheme = lightColorScheme,
        content = content
    )
}