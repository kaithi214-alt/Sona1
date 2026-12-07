package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class NdssBrandPalette(
    val isDark: Boolean,
    val navyPrimary: Color,
    val royalPrimary: Color,
    val cafePrimary: Color,
    val cafeOnPrimary: Color,
    val cafeContainer: Color,
    val cafeOnContainer: Color,
    val cafeSurfaceTint: Color,
    val cafeBorderTint: Color,
    val agencyPrimary: Color,
    val agencyOnPrimary: Color,
    val agencyAccent: Color,
    val agencyContainer: Color,
    val agencyOnContainer: Color,
    val agencySurfaceTint: Color,
    val agencyOnSurfaceTint: Color,
    val agencyMutedOnDark: Color,
    val goldAccent: Color,
    val goldSoft: Color,
    val goldContainer: Color,
    val heroDarkSurface: Color,
    val subtleBorder: Color,
    val hoverBorder: Color,
)

private val LightBrandPalette = NdssBrandPalette(
    isDark = false,
    navyPrimary = NdssNavy900,
    royalPrimary = NdssRoyal600,
    // Division 1: NDSS CAFE — Trustworthy, accessible, warm porcelain & banking blue
    cafePrimary = CafePrimaryLight,
    cafeOnPrimary = NdssPureWhite,
    cafeContainer = CafeContainerLight,
    cafeOnContainer = CafeOnContainerLight,
    cafeSurfaceTint = CafeSurfaceTintLight,
    cafeBorderTint = Color(0xFFB7CEF5),
    // Division 2: NDSS Digital Growth Agency — Executive dark navy, royal blue & champagne gold
    agencyPrimary = AgencyPrimaryLight,
    agencyOnPrimary = NdssPureWhite,
    agencyAccent = AgencyAccentGoldLight,
    agencyContainer = AgencyContainerLight,
    agencyOnContainer = AgencyOnContainerLight,
    agencySurfaceTint = AgencySurfaceTintLight,
    agencyOnSurfaceTint = NdssPureWhite,
    agencyMutedOnDark = Color(0xFFB9CBE6),
    goldAccent = NdssGold600,
    goldSoft = NdssGold400,
    goldContainer = NdssGold100,
    heroDarkSurface = NdssNavy900,
    subtleBorder = NdssBorderLight,
    hoverBorder = NdssRoyal400,
)

private val DarkBrandPalette = NdssBrandPalette(
    isDark = true,
    navyPrimary = NdssNavy800,
    royalPrimary = NdssRoyal400,
    // Division 1: NDSS CAFE — Accessible deep slate-blue with luminous clarity
    cafePrimary = CafePrimaryDark,
    cafeOnPrimary = NdssNavy950,
    cafeContainer = CafeContainerDark,
    cafeOnContainer = CafeOnContainerDark,
    cafeSurfaceTint = CafeSurfaceTintDark,
    cafeBorderTint = Color(0xFF284880),
    // Division 2: NDSS Digital Growth Agency — Midnight obsidian navy, bright royal blue & gold
    agencyPrimary = AgencyPrimaryDark,
    agencyOnPrimary = NdssNavy950,
    agencyAccent = AgencyAccentGoldDark,
    agencyContainer = AgencyContainerDark,
    agencyOnContainer = AgencyOnContainerDark,
    agencySurfaceTint = AgencySurfaceTintDark,
    agencyOnSurfaceTint = NdssInkPrimaryDark,
    agencyMutedOnDark = Color(0xFF9FB4D4),
    goldAccent = NdssGold400,
    goldSoft = NdssGold500,
    goldContainer = NdssGoldDarkContainer,
    heroDarkSurface = NdssNavy950,
    subtleBorder = NdssBorderDark,
    hoverBorder = NdssGold400,
)

val LocalNdssBrand = staticCompositionLocalOf { LightBrandPalette }

private val NdssLightColorScheme = lightColorScheme(
    primary = NdssNavy900,
    onPrimary = NdssPureWhite,
    primaryContainer = NdssRoyal100,
    onPrimaryContainer = NdssNavy900,
    secondary = NdssRoyal600,
    onSecondary = NdssPureWhite,
    secondaryContainer = CafeContainerLight,
    onSecondaryContainer = CafeOnContainerLight,
    tertiary = NdssGold600,
    onTertiary = NdssPureWhite,
    tertiaryContainer = NdssGold100,
    onTertiaryContainer = NdssGold700,
    background = NdssCanvasLight,
    onBackground = NdssInkPrimaryLight,
    surface = NdssPureWhite,
    onSurface = NdssInkPrimaryLight,
    surfaceVariant = NdssSurfaceMutedLight,
    onSurfaceVariant = NdssInkSecondaryLight,
    outline = NdssBorderLight,
    outlineVariant = Color(0xFFE3EAF5),
    error = StatusError,
    onError = NdssPureWhite,
)

private val NdssDarkColorScheme = darkColorScheme(
    primary = NdssRoyal400,
    onPrimary = NdssNavy950,
    primaryContainer = NdssNavy800,
    onPrimaryContainer = NdssInkPrimaryDark,
    secondary = CafePrimaryDark,
    onSecondary = NdssNavy950,
    secondaryContainer = CafeContainerDark,
    onSecondaryContainer = CafeOnContainerDark,
    tertiary = NdssGold400,
    onTertiary = NdssNavy950,
    tertiaryContainer = NdssGoldDarkContainer,
    onTertiaryContainer = NdssGold400,
    background = NdssCanvasDark,
    onBackground = NdssInkPrimaryDark,
    surface = NdssSurfaceDark,
    onSurface = NdssInkPrimaryDark,
    surfaceVariant = NdssSurfaceElevatedDark,
    onSurfaceVariant = NdssInkSecondaryDark,
    outline = NdssBorderDark,
    outlineVariant = Color(0xFF182B4C),
    error = Color(0xFFF87171),
    onError = NdssNavy950,
)

@Composable
fun NdssEcosystemTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    isHindi: Boolean = false,
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) NdssDarkColorScheme else NdssLightColorScheme
    val brandPalette = if (darkTheme) DarkBrandPalette else LightBrandPalette
    val typography = buildNdssTypography(isHindi = isHindi)

    CompositionLocalProvider(LocalNdssBrand provides brandPalette) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = NdssShapes,
            content = content,
        )
    }
}
