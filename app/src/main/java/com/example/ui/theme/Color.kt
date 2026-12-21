package com.example.ui.theme

import androidx.compose.ui.graphics.Color
import com.example.data.model.Element

// Obsidian Sky Arena — Dark Palette
val ObsidianBg = Color(0xFF0E1117)
val ObsidianSurface = Color(0xFF141922)
val ObsidianSurfaceVariant = Color(0xFF1C2330)
val ObsidianSurfaceHigh = Color(0xFF242D3D)
val ObsidianBorder = Color(0xFF2C364A)

val ManaGold = Color(0xFFE8B954)
val ManaGoldLight = Color(0xFFF5D17A)
val ManaGoldDark = Color(0xFF2D2105)
val ManaGoldContainer = Color(0xFF3A2D12)

val ArcaneCyan = Color(0xFF5CC8E6)
val ArcaneCyanDark = Color(0xFF08252E)
val ArcaneCyanContainer = Color(0xFF13333E)

val RuneViolet = Color(0xFF9E84F5)
val RuneVioletContainer = Color(0xFF271F45)

val TextPrimaryDark = Color(0xFFF1F5FB)
val TextSecondaryDark = Color(0xFFA0AEC0)

val EmeraldSuccess = Color(0xFF4ADE9A)
val CrimsonError = Color(0xFFF26464)
val CrimsonContainer = Color(0xFF3B1A1D)

// Light Palette
val LightBg = Color(0xFFF4F6FA)
val LightSurface = Color(0xFFFFFFFF)
val LightSurfaceVariant = Color(0xFFE8EDF5)
val LightSurfaceHigh = Color(0xFFDCE3EE)
val LightBorder = Color(0xFFC5D0E0)
val LightPrimary = Color(0xFF9A6F10)
val LightPrimaryContainer = Color(0xFFF8E7B9)
val LightSecondary = Color(0xFF0E7490)
val LightSecondaryContainer = Color(0xFFD0F0F8)
val LightTextPrimary = Color(0xFF111827)
val LightTextSecondary = Color(0xFF4B5563)

// Semantic Summoners War Elemental Accents
val ElemFire = Color(0xFFEB5D4B)
val ElemWater = Color(0xFF4DA3F5)
val ElemWind = Color(0xFFE8BE4A)
val ElemLight = Color(0xFFE6EDF7)
val ElemDark = Color(0xFFAE7CF5)

fun Element.accentColor(): Color = when (this) {
  Element.FIRE -> ElemFire
  Element.WATER -> ElemWater
  Element.WIND -> ElemWind
  Element.LIGHT -> ElemLight
  Element.DARK -> ElemDark
}

fun Element.containerColor(): Color = when (this) {
  Element.FIRE -> Color(0xFF3D1D1A)
  Element.WATER -> Color(0xFF172C42)
  Element.WIND -> Color(0xFF3B3014)
  Element.LIGHT -> Color(0xFF2A313D)
  Element.DARK -> Color(0xFF2B1C42)
}

fun Element.contentOnAccent(): Color = when (this) {
  Element.LIGHT, Element.WIND -> Color(0xFF12161F)
  else -> Color(0xFFFFFFFF)
}
