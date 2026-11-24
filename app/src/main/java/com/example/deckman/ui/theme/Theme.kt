package com.example.deckman
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.example.deckman.ui.theme.AppTypography
import com.example.deckman.ui.theme.backgroundDark
import com.example.deckman.ui.theme.backgroundDarkHighContrast
import com.example.deckman.ui.theme.backgroundDarkMediumContrast
import com.example.deckman.ui.theme.backgroundLight
import com.example.deckman.ui.theme.backgroundLightHighContrast
import com.example.deckman.ui.theme.backgroundLightMediumContrast
import com.example.deckman.ui.theme.errorContainerDark
import com.example.deckman.ui.theme.errorContainerDarkHighContrast
import com.example.deckman.ui.theme.errorContainerDarkMediumContrast
import com.example.deckman.ui.theme.errorContainerLight
import com.example.deckman.ui.theme.errorContainerLightHighContrast
import com.example.deckman.ui.theme.errorContainerLightMediumContrast
import com.example.deckman.ui.theme.errorDark
import com.example.deckman.ui.theme.errorDarkHighContrast
import com.example.deckman.ui.theme.errorDarkMediumContrast
import com.example.deckman.ui.theme.errorLight
import com.example.deckman.ui.theme.errorLightHighContrast
import com.example.deckman.ui.theme.errorLightMediumContrast
import com.example.deckman.ui.theme.inverseOnSurfaceDark
import com.example.deckman.ui.theme.inverseOnSurfaceDarkHighContrast
import com.example.deckman.ui.theme.inverseOnSurfaceDarkMediumContrast
import com.example.deckman.ui.theme.inverseOnSurfaceLight
import com.example.deckman.ui.theme.inverseOnSurfaceLightHighContrast
import com.example.deckman.ui.theme.inverseOnSurfaceLightMediumContrast
import com.example.deckman.ui.theme.inversePrimaryDark
import com.example.deckman.ui.theme.inversePrimaryDarkHighContrast
import com.example.deckman.ui.theme.inversePrimaryDarkMediumContrast
import com.example.deckman.ui.theme.inversePrimaryLight
import com.example.deckman.ui.theme.inversePrimaryLightHighContrast
import com.example.deckman.ui.theme.inversePrimaryLightMediumContrast
import com.example.deckman.ui.theme.inverseSurfaceDark
import com.example.deckman.ui.theme.inverseSurfaceDarkHighContrast
import com.example.deckman.ui.theme.inverseSurfaceDarkMediumContrast
import com.example.deckman.ui.theme.inverseSurfaceLight
import com.example.deckman.ui.theme.inverseSurfaceLightHighContrast
import com.example.deckman.ui.theme.inverseSurfaceLightMediumContrast
import com.example.deckman.ui.theme.onBackgroundDark
import com.example.deckman.ui.theme.onBackgroundDarkHighContrast
import com.example.deckman.ui.theme.onBackgroundDarkMediumContrast
import com.example.deckman.ui.theme.onBackgroundLight
import com.example.deckman.ui.theme.onBackgroundLightHighContrast
import com.example.deckman.ui.theme.onBackgroundLightMediumContrast
import com.example.deckman.ui.theme.onErrorContainerDark
import com.example.deckman.ui.theme.onErrorContainerDarkHighContrast
import com.example.deckman.ui.theme.onErrorContainerDarkMediumContrast
import com.example.deckman.ui.theme.onErrorContainerLight
import com.example.deckman.ui.theme.onErrorContainerLightHighContrast
import com.example.deckman.ui.theme.onErrorContainerLightMediumContrast
import com.example.deckman.ui.theme.onErrorDark
import com.example.deckman.ui.theme.onErrorDarkHighContrast
import com.example.deckman.ui.theme.onErrorDarkMediumContrast
import com.example.deckman.ui.theme.onErrorLight
import com.example.deckman.ui.theme.onErrorLightHighContrast
import com.example.deckman.ui.theme.onErrorLightMediumContrast
import com.example.deckman.ui.theme.onPrimaryContainerDark
import com.example.deckman.ui.theme.onPrimaryContainerDarkHighContrast
import com.example.deckman.ui.theme.onPrimaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.onPrimaryContainerLight
import com.example.deckman.ui.theme.onPrimaryContainerLightHighContrast
import com.example.deckman.ui.theme.onPrimaryContainerLightMediumContrast
import com.example.deckman.ui.theme.onPrimaryDark
import com.example.deckman.ui.theme.onPrimaryDarkHighContrast
import com.example.deckman.ui.theme.onPrimaryDarkMediumContrast
import com.example.deckman.ui.theme.onPrimaryLight
import com.example.deckman.ui.theme.onPrimaryLightHighContrast
import com.example.deckman.ui.theme.onPrimaryLightMediumContrast
import com.example.deckman.ui.theme.onSecondaryContainerDark
import com.example.deckman.ui.theme.onSecondaryContainerDarkHighContrast
import com.example.deckman.ui.theme.onSecondaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.onSecondaryContainerLight
import com.example.deckman.ui.theme.onSecondaryContainerLightHighContrast
import com.example.deckman.ui.theme.onSecondaryContainerLightMediumContrast
import com.example.deckman.ui.theme.onSecondaryDark
import com.example.deckman.ui.theme.onSecondaryDarkHighContrast
import com.example.deckman.ui.theme.onSecondaryDarkMediumContrast
import com.example.deckman.ui.theme.onSecondaryLight
import com.example.deckman.ui.theme.onSecondaryLightHighContrast
import com.example.deckman.ui.theme.onSecondaryLightMediumContrast
import com.example.deckman.ui.theme.onSurfaceDark
import com.example.deckman.ui.theme.onSurfaceDarkHighContrast
import com.example.deckman.ui.theme.onSurfaceDarkMediumContrast
import com.example.deckman.ui.theme.onSurfaceLight
import com.example.deckman.ui.theme.onSurfaceLightHighContrast
import com.example.deckman.ui.theme.onSurfaceLightMediumContrast
import com.example.deckman.ui.theme.onSurfaceVariantDark
import com.example.deckman.ui.theme.onSurfaceVariantDarkHighContrast
import com.example.deckman.ui.theme.onSurfaceVariantDarkMediumContrast
import com.example.deckman.ui.theme.onSurfaceVariantLight
import com.example.deckman.ui.theme.onSurfaceVariantLightHighContrast
import com.example.deckman.ui.theme.onSurfaceVariantLightMediumContrast
import com.example.deckman.ui.theme.onTertiaryContainerDark
import com.example.deckman.ui.theme.onTertiaryContainerDarkHighContrast
import com.example.deckman.ui.theme.onTertiaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.onTertiaryContainerLight
import com.example.deckman.ui.theme.onTertiaryContainerLightHighContrast
import com.example.deckman.ui.theme.onTertiaryContainerLightMediumContrast
import com.example.deckman.ui.theme.onTertiaryDark
import com.example.deckman.ui.theme.onTertiaryDarkHighContrast
import com.example.deckman.ui.theme.onTertiaryDarkMediumContrast
import com.example.deckman.ui.theme.onTertiaryLight
import com.example.deckman.ui.theme.onTertiaryLightHighContrast
import com.example.deckman.ui.theme.onTertiaryLightMediumContrast
import com.example.deckman.ui.theme.outlineDark
import com.example.deckman.ui.theme.outlineDarkHighContrast
import com.example.deckman.ui.theme.outlineDarkMediumContrast
import com.example.deckman.ui.theme.outlineLight
import com.example.deckman.ui.theme.outlineLightHighContrast
import com.example.deckman.ui.theme.outlineLightMediumContrast
import com.example.deckman.ui.theme.outlineVariantDark
import com.example.deckman.ui.theme.outlineVariantDarkHighContrast
import com.example.deckman.ui.theme.outlineVariantDarkMediumContrast
import com.example.deckman.ui.theme.outlineVariantLight
import com.example.deckman.ui.theme.outlineVariantLightHighContrast
import com.example.deckman.ui.theme.outlineVariantLightMediumContrast
import com.example.deckman.ui.theme.primaryContainerDark
import com.example.deckman.ui.theme.primaryContainerDarkHighContrast
import com.example.deckman.ui.theme.primaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.primaryContainerLight
import com.example.deckman.ui.theme.primaryContainerLightHighContrast
import com.example.deckman.ui.theme.primaryContainerLightMediumContrast
import com.example.deckman.ui.theme.primaryDark
import com.example.deckman.ui.theme.primaryDarkHighContrast
import com.example.deckman.ui.theme.primaryDarkMediumContrast
import com.example.deckman.ui.theme.primaryLight
import com.example.deckman.ui.theme.primaryLightHighContrast
import com.example.deckman.ui.theme.primaryLightMediumContrast
import com.example.deckman.ui.theme.scrimDark
import com.example.deckman.ui.theme.scrimDarkHighContrast
import com.example.deckman.ui.theme.scrimDarkMediumContrast
import com.example.deckman.ui.theme.scrimLight
import com.example.deckman.ui.theme.scrimLightHighContrast
import com.example.deckman.ui.theme.scrimLightMediumContrast
import com.example.deckman.ui.theme.secondaryContainerDark
import com.example.deckman.ui.theme.secondaryContainerDarkHighContrast
import com.example.deckman.ui.theme.secondaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.secondaryContainerLight
import com.example.deckman.ui.theme.secondaryContainerLightHighContrast
import com.example.deckman.ui.theme.secondaryContainerLightMediumContrast
import com.example.deckman.ui.theme.secondaryDark
import com.example.deckman.ui.theme.secondaryDarkHighContrast
import com.example.deckman.ui.theme.secondaryDarkMediumContrast
import com.example.deckman.ui.theme.secondaryLight
import com.example.deckman.ui.theme.secondaryLightHighContrast
import com.example.deckman.ui.theme.secondaryLightMediumContrast
import com.example.deckman.ui.theme.surfaceBrightDark
import com.example.deckman.ui.theme.surfaceBrightDarkHighContrast
import com.example.deckman.ui.theme.surfaceBrightDarkMediumContrast
import com.example.deckman.ui.theme.surfaceBrightLight
import com.example.deckman.ui.theme.surfaceBrightLightHighContrast
import com.example.deckman.ui.theme.surfaceBrightLightMediumContrast
import com.example.deckman.ui.theme.surfaceContainerDark
import com.example.deckman.ui.theme.surfaceContainerDarkHighContrast
import com.example.deckman.ui.theme.surfaceContainerDarkMediumContrast
import com.example.deckman.ui.theme.surfaceContainerHighDark
import com.example.deckman.ui.theme.surfaceContainerHighDarkHighContrast
import com.example.deckman.ui.theme.surfaceContainerHighDarkMediumContrast
import com.example.deckman.ui.theme.surfaceContainerHighLight
import com.example.deckman.ui.theme.surfaceContainerHighLightHighContrast
import com.example.deckman.ui.theme.surfaceContainerHighLightMediumContrast
import com.example.deckman.ui.theme.surfaceContainerHighestDark
import com.example.deckman.ui.theme.surfaceContainerHighestDarkHighContrast
import com.example.deckman.ui.theme.surfaceContainerHighestDarkMediumContrast
import com.example.deckman.ui.theme.surfaceContainerHighestLight
import com.example.deckman.ui.theme.surfaceContainerHighestLightHighContrast
import com.example.deckman.ui.theme.surfaceContainerHighestLightMediumContrast
import com.example.deckman.ui.theme.surfaceContainerLight
import com.example.deckman.ui.theme.surfaceContainerLightHighContrast
import com.example.deckman.ui.theme.surfaceContainerLightMediumContrast
import com.example.deckman.ui.theme.surfaceContainerLowDark
import com.example.deckman.ui.theme.surfaceContainerLowDarkHighContrast
import com.example.deckman.ui.theme.surfaceContainerLowDarkMediumContrast
import com.example.deckman.ui.theme.surfaceContainerLowLight
import com.example.deckman.ui.theme.surfaceContainerLowLightHighContrast
import com.example.deckman.ui.theme.surfaceContainerLowLightMediumContrast
import com.example.deckman.ui.theme.surfaceContainerLowestDark
import com.example.deckman.ui.theme.surfaceContainerLowestDarkHighContrast
import com.example.deckman.ui.theme.surfaceContainerLowestDarkMediumContrast
import com.example.deckman.ui.theme.surfaceContainerLowestLight
import com.example.deckman.ui.theme.surfaceContainerLowestLightHighContrast
import com.example.deckman.ui.theme.surfaceContainerLowestLightMediumContrast
import com.example.deckman.ui.theme.surfaceDark
import com.example.deckman.ui.theme.surfaceDarkHighContrast
import com.example.deckman.ui.theme.surfaceDarkMediumContrast
import com.example.deckman.ui.theme.surfaceDimDark
import com.example.deckman.ui.theme.surfaceDimDarkHighContrast
import com.example.deckman.ui.theme.surfaceDimDarkMediumContrast
import com.example.deckman.ui.theme.surfaceDimLight
import com.example.deckman.ui.theme.surfaceDimLightHighContrast
import com.example.deckman.ui.theme.surfaceDimLightMediumContrast
import com.example.deckman.ui.theme.surfaceLight
import com.example.deckman.ui.theme.surfaceLightHighContrast
import com.example.deckman.ui.theme.surfaceLightMediumContrast
import com.example.deckman.ui.theme.surfaceVariantDark
import com.example.deckman.ui.theme.surfaceVariantDarkHighContrast
import com.example.deckman.ui.theme.surfaceVariantDarkMediumContrast
import com.example.deckman.ui.theme.surfaceVariantLight
import com.example.deckman.ui.theme.surfaceVariantLightHighContrast
import com.example.deckman.ui.theme.surfaceVariantLightMediumContrast
import com.example.deckman.ui.theme.tertiaryContainerDark
import com.example.deckman.ui.theme.tertiaryContainerDarkHighContrast
import com.example.deckman.ui.theme.tertiaryContainerDarkMediumContrast
import com.example.deckman.ui.theme.tertiaryContainerLight
import com.example.deckman.ui.theme.tertiaryContainerLightHighContrast
import com.example.deckman.ui.theme.tertiaryContainerLightMediumContrast
import com.example.deckman.ui.theme.tertiaryDark
import com.example.deckman.ui.theme.tertiaryDarkHighContrast
import com.example.deckman.ui.theme.tertiaryDarkMediumContrast
import com.example.deckman.ui.theme.tertiaryLight
import com.example.deckman.ui.theme.tertiaryLightHighContrast
import com.example.deckman.ui.theme.tertiaryLightMediumContrast

private val lightScheme = lightColorScheme(
    primary = primaryLight,
    onPrimary = onPrimaryLight,
    primaryContainer = primaryContainerLight,
    onPrimaryContainer = onPrimaryContainerLight,
    secondary = secondaryLight,
    onSecondary = onSecondaryLight,
    secondaryContainer = secondaryContainerLight,
    onSecondaryContainer = onSecondaryContainerLight,
    tertiary = tertiaryLight,
    onTertiary = onTertiaryLight,
    tertiaryContainer = tertiaryContainerLight,
    onTertiaryContainer = onTertiaryContainerLight,
    error = errorLight,
    onError = onErrorLight,
    errorContainer = errorContainerLight,
    onErrorContainer = onErrorContainerLight,
    background = backgroundLight,
    onBackground = onBackgroundLight,
    surface = surfaceLight,
    onSurface = onSurfaceLight,
    surfaceVariant = surfaceVariantLight,
    onSurfaceVariant = onSurfaceVariantLight,
    outline = outlineLight,
    outlineVariant = outlineVariantLight,
    scrim = scrimLight,
    inverseSurface = inverseSurfaceLight,
    inverseOnSurface = inverseOnSurfaceLight,
    inversePrimary = inversePrimaryLight,
    surfaceDim = surfaceDimLight,
    surfaceBright = surfaceBrightLight,
    surfaceContainerLowest = surfaceContainerLowestLight,
    surfaceContainerLow = surfaceContainerLowLight,
    surfaceContainer = surfaceContainerLight,
    surfaceContainerHigh = surfaceContainerHighLight,
    surfaceContainerHighest = surfaceContainerHighestLight,
)

private val darkScheme = darkColorScheme(
    primary = primaryDark,
    onPrimary = onPrimaryDark,
    primaryContainer = primaryContainerDark,
    onPrimaryContainer = onPrimaryContainerDark,
    secondary = secondaryDark,
    onSecondary = onSecondaryDark,
    secondaryContainer = secondaryContainerDark,
    onSecondaryContainer = onSecondaryContainerDark,
    tertiary = tertiaryDark,
    onTertiary = onTertiaryDark,
    tertiaryContainer = tertiaryContainerDark,
    onTertiaryContainer = onTertiaryContainerDark,
    error = errorDark,
    onError = onErrorDark,
    errorContainer = errorContainerDark,
    onErrorContainer = onErrorContainerDark,
    background = backgroundDark,
    onBackground = onBackgroundDark,
    surface = surfaceDark,
    onSurface = onSurfaceDark,
    surfaceVariant = surfaceVariantDark,
    onSurfaceVariant = onSurfaceVariantDark,
    outline = outlineDark,
    outlineVariant = outlineVariantDark,
    scrim = scrimDark,
    inverseSurface = inverseSurfaceDark,
    inverseOnSurface = inverseOnSurfaceDark,
    inversePrimary = inversePrimaryDark,
    surfaceDim = surfaceDimDark,
    surfaceBright = surfaceBrightDark,
    surfaceContainerLowest = surfaceContainerLowestDark,
    surfaceContainerLow = surfaceContainerLowDark,
    surfaceContainer = surfaceContainerDark,
    surfaceContainerHigh = surfaceContainerHighDark,
    surfaceContainerHighest = surfaceContainerHighestDark,
)

private val mediumContrastLightColorScheme = lightColorScheme(
    primary = primaryLightMediumContrast,
    onPrimary = onPrimaryLightMediumContrast,
    primaryContainer = primaryContainerLightMediumContrast,
    onPrimaryContainer = onPrimaryContainerLightMediumContrast,
    secondary = secondaryLightMediumContrast,
    onSecondary = onSecondaryLightMediumContrast,
    secondaryContainer = secondaryContainerLightMediumContrast,
    onSecondaryContainer = onSecondaryContainerLightMediumContrast,
    tertiary = tertiaryLightMediumContrast,
    onTertiary = onTertiaryLightMediumContrast,
    tertiaryContainer = tertiaryContainerLightMediumContrast,
    onTertiaryContainer = onTertiaryContainerLightMediumContrast,
    error = errorLightMediumContrast,
    onError = onErrorLightMediumContrast,
    errorContainer = errorContainerLightMediumContrast,
    onErrorContainer = onErrorContainerLightMediumContrast,
    background = backgroundLightMediumContrast,
    onBackground = onBackgroundLightMediumContrast,
    surface = surfaceLightMediumContrast,
    onSurface = onSurfaceLightMediumContrast,
    surfaceVariant = surfaceVariantLightMediumContrast,
    onSurfaceVariant = onSurfaceVariantLightMediumContrast,
    outline = outlineLightMediumContrast,
    outlineVariant = outlineVariantLightMediumContrast,
    scrim = scrimLightMediumContrast,
    inverseSurface = inverseSurfaceLightMediumContrast,
    inverseOnSurface = inverseOnSurfaceLightMediumContrast,
    inversePrimary = inversePrimaryLightMediumContrast,
    surfaceDim = surfaceDimLightMediumContrast,
    surfaceBright = surfaceBrightLightMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestLightMediumContrast,
    surfaceContainerLow = surfaceContainerLowLightMediumContrast,
    surfaceContainer = surfaceContainerLightMediumContrast,
    surfaceContainerHigh = surfaceContainerHighLightMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestLightMediumContrast,
)

private val highContrastLightColorScheme = lightColorScheme(
    primary = primaryLightHighContrast,
    onPrimary = onPrimaryLightHighContrast,
    primaryContainer = primaryContainerLightHighContrast,
    onPrimaryContainer = onPrimaryContainerLightHighContrast,
    secondary = secondaryLightHighContrast,
    onSecondary = onSecondaryLightHighContrast,
    secondaryContainer = secondaryContainerLightHighContrast,
    onSecondaryContainer = onSecondaryContainerLightHighContrast,
    tertiary = tertiaryLightHighContrast,
    onTertiary = onTertiaryLightHighContrast,
    tertiaryContainer = tertiaryContainerLightHighContrast,
    onTertiaryContainer = onTertiaryContainerLightHighContrast,
    error = errorLightHighContrast,
    onError = onErrorLightHighContrast,
    errorContainer = errorContainerLightHighContrast,
    onErrorContainer = onErrorContainerLightHighContrast,
    background = backgroundLightHighContrast,
    onBackground = onBackgroundLightHighContrast,
    surface = surfaceLightHighContrast,
    onSurface = onSurfaceLightHighContrast,
    surfaceVariant = surfaceVariantLightHighContrast,
    onSurfaceVariant = onSurfaceVariantLightHighContrast,
    outline = outlineLightHighContrast,
    outlineVariant = outlineVariantLightHighContrast,
    scrim = scrimLightHighContrast,
    inverseSurface = inverseSurfaceLightHighContrast,
    inverseOnSurface = inverseOnSurfaceLightHighContrast,
    inversePrimary = inversePrimaryLightHighContrast,
    surfaceDim = surfaceDimLightHighContrast,
    surfaceBright = surfaceBrightLightHighContrast,
    surfaceContainerLowest = surfaceContainerLowestLightHighContrast,
    surfaceContainerLow = surfaceContainerLowLightHighContrast,
    surfaceContainer = surfaceContainerLightHighContrast,
    surfaceContainerHigh = surfaceContainerHighLightHighContrast,
    surfaceContainerHighest = surfaceContainerHighestLightHighContrast,
)

private val mediumContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkMediumContrast,
    onPrimary = onPrimaryDarkMediumContrast,
    primaryContainer = primaryContainerDarkMediumContrast,
    onPrimaryContainer = onPrimaryContainerDarkMediumContrast,
    secondary = secondaryDarkMediumContrast,
    onSecondary = onSecondaryDarkMediumContrast,
    secondaryContainer = secondaryContainerDarkMediumContrast,
    onSecondaryContainer = onSecondaryContainerDarkMediumContrast,
    tertiary = tertiaryDarkMediumContrast,
    onTertiary = onTertiaryDarkMediumContrast,
    tertiaryContainer = tertiaryContainerDarkMediumContrast,
    onTertiaryContainer = onTertiaryContainerDarkMediumContrast,
    error = errorDarkMediumContrast,
    onError = onErrorDarkMediumContrast,
    errorContainer = errorContainerDarkMediumContrast,
    onErrorContainer = onErrorContainerDarkMediumContrast,
    background = backgroundDarkMediumContrast,
    onBackground = onBackgroundDarkMediumContrast,
    surface = surfaceDarkMediumContrast,
    onSurface = onSurfaceDarkMediumContrast,
    surfaceVariant = surfaceVariantDarkMediumContrast,
    onSurfaceVariant = onSurfaceVariantDarkMediumContrast,
    outline = outlineDarkMediumContrast,
    outlineVariant = outlineVariantDarkMediumContrast,
    scrim = scrimDarkMediumContrast,
    inverseSurface = inverseSurfaceDarkMediumContrast,
    inverseOnSurface = inverseOnSurfaceDarkMediumContrast,
    inversePrimary = inversePrimaryDarkMediumContrast,
    surfaceDim = surfaceDimDarkMediumContrast,
    surfaceBright = surfaceBrightDarkMediumContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkMediumContrast,
    surfaceContainerLow = surfaceContainerLowDarkMediumContrast,
    surfaceContainer = surfaceContainerDarkMediumContrast,
    surfaceContainerHigh = surfaceContainerHighDarkMediumContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkMediumContrast,
)

private val highContrastDarkColorScheme = darkColorScheme(
    primary = primaryDarkHighContrast,
    onPrimary = onPrimaryDarkHighContrast,
    primaryContainer = primaryContainerDarkHighContrast,
    onPrimaryContainer = onPrimaryContainerDarkHighContrast,
    secondary = secondaryDarkHighContrast,
    onSecondary = onSecondaryDarkHighContrast,
    secondaryContainer = secondaryContainerDarkHighContrast,
    onSecondaryContainer = onSecondaryContainerDarkHighContrast,
    tertiary = tertiaryDarkHighContrast,
    onTertiary = onTertiaryDarkHighContrast,
    tertiaryContainer = tertiaryContainerDarkHighContrast,
    onTertiaryContainer = onTertiaryContainerDarkHighContrast,
    error = errorDarkHighContrast,
    onError = onErrorDarkHighContrast,
    errorContainer = errorContainerDarkHighContrast,
    onErrorContainer = onErrorContainerDarkHighContrast,
    background = backgroundDarkHighContrast,
    onBackground = onBackgroundDarkHighContrast,
    surface = surfaceDarkHighContrast,
    onSurface = onSurfaceDarkHighContrast,
    surfaceVariant = surfaceVariantDarkHighContrast,
    onSurfaceVariant = onSurfaceVariantDarkHighContrast,
    outline = outlineDarkHighContrast,
    outlineVariant = outlineVariantDarkHighContrast,
    scrim = scrimDarkHighContrast,
    inverseSurface = inverseSurfaceDarkHighContrast,
    inverseOnSurface = inverseOnSurfaceDarkHighContrast,
    inversePrimary = inversePrimaryDarkHighContrast,
    surfaceDim = surfaceDimDarkHighContrast,
    surfaceBright = surfaceBrightDarkHighContrast,
    surfaceContainerLowest = surfaceContainerLowestDarkHighContrast,
    surfaceContainerLow = surfaceContainerLowDarkHighContrast,
    surfaceContainer = surfaceContainerDarkHighContrast,
    surfaceContainerHigh = surfaceContainerHighDarkHighContrast,
    surfaceContainerHighest = surfaceContainerHighestDarkHighContrast,
)

@Immutable
data class ColorFamily(
    val color: Color,
    val onColor: Color,
    val colorContainer: Color,
    val onColorContainer: Color
)

val unspecified_scheme = ColorFamily(
    Color.Unspecified, Color.Unspecified, Color.Unspecified, Color.Unspecified
)

@Composable
fun DeckManTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // Dynamic color is available on Android 12+
    dynamicColor: Boolean = true,
    content: @Composable() () -> Unit
) {
  val colorScheme = when {
      dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
          val context = LocalContext.current
          if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
      }
      
      darkTheme -> darkScheme
      else -> lightScheme
  }

  MaterialTheme(
    colorScheme = colorScheme,
    typography = AppTypography,
    content = content
  )
}
