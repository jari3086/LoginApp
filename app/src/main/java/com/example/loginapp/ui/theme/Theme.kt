package com.example.loginapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = GreenButton,
    onPrimary = White,
    background = GreenPastel,
    onBackground = DarkText,
    surface = GreenPastel,
    onSurface = DarkText
)

@Composable
fun LoginAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        content = content
    )
}