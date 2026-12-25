package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp

private val LuxuryColorScheme = darkColorScheme(
    primary = RoyalGold,
    onPrimary = ObsidianDeep,
    primaryContainer = RoyalGoldMuted,
    onPrimaryContainer = RoyalGoldLight,
    secondary = SapphireMedium,
    onSecondary = ObsidianDeep,
    secondaryContainer = SapphireMediumContainer,
    onSecondaryContainer = SapphireMediumBright,
    tertiary = EmeraldEasy,
    onTertiary = ObsidianDeep,
    tertiaryContainer = EmeraldEasyContainer,
    onTertiaryContainer = EmeraldEasyBright,
    background = ObsidianBg,
    onBackground = IvoryText,
    surface = ObsidianSurface,
    onSurface = IvoryText,
    surfaceVariant = ObsidianCard,
    onSurfaceVariant = PearlText,
    surfaceContainerLowest = ObsidianDeep,
    surfaceContainerLow = ObsidianBg,
    surfaceContainer = ObsidianSurface,
    surfaceContainerHigh = ObsidianCard,
    surfaceContainerHighest = ObsidianCardElevated,
    outline = ObsidianBorder,
    outlineVariant = ObsidianBorder.copy(alpha = 0.5f),
    error = RubyHard,
    onError = IvoryText,
    errorContainer = WrongRedBg,
    onErrorContainer = RubyHardBright,
)

private val LuxuryShapes = Shapes(
    extraSmall = RoundedCornerShape(8.dp),
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(18.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(30.dp),
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        MaterialTheme(
            colorScheme = LuxuryColorScheme,
            typography = Typography,
            shapes = LuxuryShapes,
            content = content
        )
    }
}
