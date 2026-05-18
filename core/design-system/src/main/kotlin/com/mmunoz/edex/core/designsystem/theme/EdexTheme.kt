package com.mmunoz.edex.core.designsystem.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable

@Composable
fun EdexTheme(
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = LightEdexColorScheme,
        typography = EdexTypography,
        shapes = EdexShapes,
        content = content,
    )
}
