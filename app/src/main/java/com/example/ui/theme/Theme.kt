package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

@Immutable
data class SafetyColors(
    val safe: Color,
    val safeContainer: Color,
    val onSafeContainer: Color,
    val caution: Color,
    val cautionContainer: Color,
    val onCautionContainer: Color,
    val critical: Color,
    val criticalContainer: Color,
    val onCriticalContainer: Color
)

val LocalSafetyColors = staticCompositionLocalOf {
    SafetyColors(
        safe = SafeEmeraldLight,
        safeContainer = SafeContainerLight,
        onSafeContainer = OnSafeContainerLight,
        caution = CautionAmberLight,
        cautionContainer = CautionContainerLight,
        onCautionContainer = OnCautionContainerLight,
        critical = CriticalRedLight,
        criticalContainer = CriticalContainerLight,
        onCriticalContainer = OnCriticalContainerLight
    )
}

private val LightSafetyColors = SafetyColors(
    safe = SafeEmeraldLight,
    safeContainer = SafeContainerLight,
    onSafeContainer = OnSafeContainerLight,
    caution = CautionAmberLight,
    cautionContainer = CautionContainerLight,
    onCautionContainer = OnCautionContainerLight,
    critical = CriticalRedLight,
    criticalContainer = CriticalContainerLight,
    onCriticalContainer = OnCriticalContainerLight
)

private val DarkSafetyColors = SafetyColors(
    safe = SafeEmeraldDark,
    safeContainer = SafeContainerDark,
    onSafeContainer = OnSafeContainerDark,
    caution = CautionAmberDark,
    cautionContainer = CautionContainerDark,
    onCautionContainer = OnCautionContainerDark,
    critical = CriticalRedDark,
    criticalContainer = CriticalContainerDark,
    onCriticalContainer = OnCriticalContainerDark
)

private val DarkColorScheme = darkColorScheme(
    primary = CobaltPrimaryDark,
    onPrimary = OnCobaltPrimaryDark,
    primaryContainer = CobaltContainerDark,
    onPrimaryContainer = OnCobaltContainerDark,
    secondary = AmberSecondaryDark,
    onSecondary = OnAmberSecondaryDark,
    secondaryContainer = AmberContainerDark,
    onSecondaryContainer = OnAmberContainerDark,
    tertiary = SteelTertiaryDark,
    onTertiary = OnSteelTertiaryDark,
    tertiaryContainer = SteelContainerDark,
    onTertiaryContainer = OnSteelContainerDark,
    background = BackgroundDark,
    onBackground = OnBackgroundDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark
)

private val LightColorScheme = lightColorScheme(
    primary = CobaltPrimaryLight,
    onPrimary = OnCobaltPrimaryLight,
    primaryContainer = CobaltContainerLight,
    onPrimaryContainer = OnCobaltContainerLight,
    secondary = AmberSecondaryLight,
    onSecondary = OnAmberSecondaryLight,
    secondaryContainer = AmberContainerLight,
    onSecondaryContainer = OnAmberContainerLight,
    tertiary = SteelTertiaryLight,
    onTertiary = OnSteelTertiaryLight,
    tertiaryContainer = SteelContainerLight,
    onTertiaryContainer = OnSteelContainerLight,
    background = BackgroundLight,
    onBackground = OnBackgroundLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight
)

val AppShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(22.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun HamrahMechanicTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val safetyColors = if (darkTheme) DarkSafetyColors else LightSafetyColors

    CompositionLocalProvider(LocalSafetyColors provides safetyColors) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = AppTypography,
            shapes = AppShapes,
            content = content
        )
    }
}
