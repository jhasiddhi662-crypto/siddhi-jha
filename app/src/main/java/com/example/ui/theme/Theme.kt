package com.example.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val DarkColorScheme =
  darkColorScheme(
    primary = EarthyOrange,
    onPrimary = PureWhite,
    primaryContainer = EarthyCharcoal,
    onPrimaryContainer = EarthyHighlight,
    secondary = EarthyGreen,
    onSecondary = EarthyCharcoal,
    background = EarthyCharcoal,
    onBackground = EarthyBackground,
    surface = Color(0xFF1F1D1B),
    onSurface = EarthyBackground,
    surfaceVariant = Color(0xFF2C2A27),
    onSurfaceVariant = MutedGrey,
    outline = WarmDivider
  )

private val LightColorScheme =
  lightColorScheme(
    primary = EarthyOrange,
    onPrimary = PureWhite,
    primaryContainer = EarthyHighlight,
    onPrimaryContainer = EarthyCharcoal,
    secondary = EarthyGreen,
    onSecondary = PureWhite,
    secondaryContainer = SoftGreenBg,
    onSecondaryContainer = LeafGreen,
    background = EarthyBackground,
    onBackground = EarthyCharcoal,
    surface = PureWhite,
    onSurface = EarthyCharcoal,
    surfaceVariant = SoftCream,
    onSurfaceVariant = WarmGrey,
    outline = WarmDivider
  )

@Composable
fun MyApplicationTheme(
  darkTheme: Boolean = isSystemInDarkTheme(),
  dynamicColor: Boolean = false, // Disable default dynamic coloring to keep brand identity
  content: @Composable () -> Unit,
) {
  val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

  MaterialTheme(colorScheme = colorScheme, typography = Typography, content = content)
}
