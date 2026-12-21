package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.example.data.model.AppThemeMode

private val ColorBorderBlend = androidx.compose.ui.graphics.Color(0xFF2B3547)
private val ColorOutlineSubtle = androidx.compose.ui.graphics.Color(0xFF222A3A)

private val SkyArenaDarkColorScheme = darkColorScheme(
  primary = ManaGold,
  onPrimary = ManaGoldDark,
  primaryContainer = ManaGoldContainer,
  onPrimaryContainer = ManaGoldLight,
  secondary = ArcaneCyan,
  onSecondary = ArcaneCyanDark,
  secondaryContainer = ArcaneCyanContainer,
  onSecondaryContainer = ArcaneCyan,
  tertiary = RuneViolet,
  onTertiary = ObsidianBg,
  tertiaryContainer = RuneVioletContainer,
  onTertiaryContainer = TextPrimaryDark,
  background = ObsidianBg,
  onBackground = TextPrimaryDark,
  surface = ObsidianSurface,
  onSurface = TextPrimaryDark,
  surfaceVariant = ObsidianSurfaceVariant,
  onSurfaceVariant = TextSecondaryDark,
  surfaceContainerLowest = ObsidianBg,
  surfaceContainerLow = ObsidianSurface,
  surfaceContainer = ObsidianSurfaceVariant,
  surfaceContainerHigh = ObsidianSurfaceHigh,
  surfaceContainerHighest = ColorBorderBlend,
  outline = ObsidianBorder,
  outlineVariant = ColorOutlineSubtle,
  error = CrimsonError,
  onError = ObsidianBg,
  errorContainer = CrimsonContainer,
  onErrorContainer = CrimsonError
)

private val SkyArenaLightColorScheme = lightColorScheme(
  primary = LightPrimary,
  onPrimary = LightSurface,
  primaryContainer = LightPrimaryContainer,
  onPrimaryContainer = ManaGoldDark,
  secondary = LightSecondary,
  onSecondary = LightSurface,
  secondaryContainer = LightSecondaryContainer,
  onSecondaryContainer = ArcaneCyanDark,
  tertiary = RuneViolet,
  onTertiary = LightSurface,
  background = LightBg,
  onBackground = LightTextPrimary,
  surface = LightSurface,
  onSurface = LightTextPrimary,
  surfaceVariant = LightSurfaceVariant,
  onSurfaceVariant = LightTextSecondary,
  surfaceContainerLowest = LightSurface,
  surfaceContainerLow = LightSurface,
  surfaceContainer = LightSurfaceVariant,
  surfaceContainerHigh = LightSurfaceHigh,
  surfaceContainerHighest = LightBorder,
  outline = LightBorder,
  outlineVariant = LightSurfaceHigh,
  error = CrimsonError,
  onError = LightSurface,
  errorContainer = androidx.compose.ui.graphics.Color(0xFFFDE8E8),
  onErrorContainer = androidx.compose.ui.graphics.Color(0xFF9B1C1C)
)

val SkyArenaShapes = Shapes(
  small = RoundedCornerShape(8.dp),
  medium = RoundedCornerShape(14.dp),
  large = RoundedCornerShape(20.dp),
  extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun SkyArenaLabTheme(
  themeMode: AppThemeMode = AppThemeMode.DARK,
  content: @Composable () -> Unit
) {
  val useDark = when (themeMode) {
    AppThemeMode.DARK -> true
    AppThemeMode.LIGHT -> false
    AppThemeMode.SYSTEM -> isSystemInDarkTheme()
  }

  MaterialTheme(
    colorScheme = if (useDark) SkyArenaDarkColorScheme else SkyArenaLightColorScheme,
    typography = SkyArenaTypography,
    shapes = SkyArenaShapes,
    content = content
  )
}
