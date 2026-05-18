package com.mmunoz.edex.core.designsystem.theme

import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val BrandNavy = Color(0xFF1F2235)
val BrandSurface = Color(0xFFFFFFFF)
val BrandWatermark = Color(0xFFEEF1F4)
val BrandAccent = Color(0xFF5C4FE0)

internal val LightEdexColorScheme = lightColorScheme(
    primary = BrandAccent,
    onPrimary = Color.White,
    background = BrandSurface,
    onBackground = BrandNavy,
    surface = BrandSurface,
    onSurface = BrandNavy,
    surfaceVariant = BrandWatermark,
    onSurfaceVariant = BrandNavy,
)
