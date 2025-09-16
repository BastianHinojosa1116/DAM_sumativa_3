package com.example.formativa_1.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable

private val DarkColorScheme = darkColorScheme(
    primary = BlackButton,
    onPrimary = WhiteButtonText,
    background = BlackBackground,
    onBackground = WhiteText,
    surface = DarkGrayBackground,
    onSurface = WhiteText,
    error = ErrorRed
)

private val AppTypography = Typography(
    bodyLarge = androidx.compose.ui.text.TextStyle(color = WhiteText),
    bodyMedium = androidx.compose.ui.text.TextStyle(color = WhiteText),
    bodySmall = androidx.compose.ui.text.TextStyle(color = WhiteText)
    // Puedes agregar más estilos si quieres
)

@Composable
fun Formativa1Theme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColorScheme,
        typography = AppTypography,
        shapes = Shapes(),
        content = content
    )
}
