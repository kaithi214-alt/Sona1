package com.example.ui.theme

import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

/**
 * Centralized 8dp-grid spacing & layout tokens for NDSS Digital Ecosystem.
 */
object NdssSpacing {
    val xxs = 4.dp
    val xs = 8.dp
    val sm = 12.dp
    val md = 16.dp
    val lg = 20.dp
    val xl = 24.dp
    val xxl = 32.dp

    val screenMaxWidth = 960.dp
    val formMaxWidth = 820.dp
    val minTouchTarget = 48.dp
}

/**
 * Centralized elevation & border stroke weights.
 */
object NdssBorder {
    val hairline = 1.dp
    val emphasis = 1.5.dp
    val accent = 2.dp
}

/**
 * Motion timing constants for smooth transitions and micro-interactions.
 */
object NdssMotion {
    const val pageTransitionMs = 260
    const val hoverTransitionMs = 180
}

/**
 * Curated executive brand gradients aligned to Navy Blue, Royal Blue, and Subtle Gold.
 */
object NdssGradients {
    val parentHeroOverlay: Brush = Brush.verticalGradient(
        colors = listOf(
            Color(0xB8060E1F),
            Color(0xDE0A1931),
            Color(0xFA060E1F),
        ),
    )

    val cafeHeroOverlay: Brush = Brush.verticalGradient(
        colors = listOf(
            Color(0xA60A1931),
            Color(0xD9102A5C),
            Color(0xF50B1D40),
        ),
    )

    val agencyHeroOverlay: Brush = Brush.verticalGradient(
        colors = listOf(
            Color(0xAD060E1F),
            Color(0xE00A1B3D),
            Color(0xFA050B18),
        ),
    )

    val royalButtonGradient: Brush = Brush.horizontalGradient(
        colors = listOf(NdssRoyal600, NdssRoyal500),
    )

    val navyExecutiveGradient: Brush = Brush.linearGradient(
        colors = listOf(NdssNavy950, NdssNavy800),
    )

    val goldHairlineGradient: Brush = Brush.horizontalGradient(
        colors = listOf(
            NdssGold500.copy(alpha = 0.0f),
            NdssGold400,
            NdssGold500.copy(alpha = 0.0f),
        ),
    )
}
