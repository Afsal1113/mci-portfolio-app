package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val MciDarkColorScheme = darkColorScheme(
    primary = VioletPrimary,
    onPrimary = ObsidianBg,
    primaryContainer = VioletTintContainer,
    onPrimaryContainer = ElectricViolet,
    secondary = ChalkWhite,
    onSecondary = ObsidianBg,
    secondaryContainer = SurfaceElevated,
    onSecondaryContainer = ChalkWhite,
    tertiary = WhatsAppEmerald,
    onTertiary = WhatsAppDarkInk,
    background = ObsidianBg,
    onBackground = ChalkWhite,
    surface = SurfaceCard,
    onSurface = ChalkWhite,
    surfaceVariant = SurfaceElevated,
    onSurfaceVariant = SilverBody,
    surfaceContainerLowest = ObsidianBg,
    surfaceContainerLow = SurfaceCard,
    surfaceContainer = SurfaceElevated,
    surfaceContainerHigh = SurfaceVariantDark,
    outline = BorderSubtle,
    outlineVariant = BorderViolet
)

val MciShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun MciPortfolioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = MciDarkColorScheme,
        typography = MciTypography,
        shapes = MciShapes,
        content = content
    )
}
