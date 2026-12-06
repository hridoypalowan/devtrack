package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val DevTrackColorScheme = darkColorScheme(
    primary = EmeraldPrimary,
    onPrimary = ObsidianBackground,
    primaryContainer = EmeraldDim,
    onPrimaryContainer = EmeraldBright,
    secondary = Priority2Accent,
    onSecondary = ObsidianBackground,
    secondaryContainer = Priority2Container,
    onSecondaryContainer = Priority2Accent,
    tertiary = Priority3Accent,
    onTertiary = ObsidianBackground,
    tertiaryContainer = Priority3Container,
    onTertiaryContainer = Priority3Accent,
    background = ObsidianBackground,
    onBackground = TextPrimary,
    surface = ZincSurface,
    onSurface = TextPrimary,
    surfaceVariant = ZincSurfaceElevated,
    onSurfaceVariant = TextSecondary,
    outline = ZincBorder,
    outlineVariant = ZincBorderSubtle,
    error = DangerRed,
    onError = TextPrimary
)

val DevTrackShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(20.dp),
    extraLarge = RoundedCornerShape(24.dp)
)

@Composable
fun DevTrackTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = DevTrackColorScheme,
        typography = DevTrackTypography,
        shapes = DevTrackShapes,
        content = content
    )
}
