package com.example.ui.components

import androidx.annotation.DrawableRes
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssBorder
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGold500
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssMotion
import com.example.ui.theme.NdssNavy900
import com.example.ui.theme.NdssNavy950
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal500
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

enum class EmblemVariant {
    PARENT,
    CAFE,
    AGENCY,
}

/**
 * Custom architectural geometric brand crest for NDSS Digital Ecosystem & its two divisions.
 */
@Composable
fun NdssBrandEmblem(
    variant: EmblemVariant = EmblemVariant.PARENT,
    size: Dp = 36.dp,
    modifier: Modifier = Modifier,
) {
    val bgColor = when (variant) {
        EmblemVariant.PARENT -> NdssNavy900
        EmblemVariant.CAFE -> Color(0xFF15429E)
        EmblemVariant.AGENCY -> NdssNavy950
    }
    val borderColor = when (variant) {
        EmblemVariant.PARENT -> NdssGold400
        EmblemVariant.CAFE -> Color(0xFF93B8FF)
        EmblemVariant.AGENCY -> NdssRoyal500
    }
    val accentStroke = when (variant) {
        EmblemVariant.PARENT -> NdssRoyal500
        EmblemVariant.CAFE -> NdssGold400
        EmblemVariant.AGENCY -> NdssGold400
    }

    Surface(
        modifier = modifier.size(size),
        shape = RoundedCornerShape(size * 0.28f),
        color = bgColor,
        border = BorderStroke(1.2.dp, borderColor.copy(alpha = 0.7f)),
    ) {
        Canvas(modifier = Modifier.padding(size * 0.18f)) {
            val w = this.size.width
            val h = this.size.height
            val strokePx = w * 0.12f

            // Precision stylized "N" architectural path
            val nPath = Path().apply {
                moveTo(w * 0.15f, h * 0.84f)
                lineTo(w * 0.15f, h * 0.18f)
                lineTo(w * 0.85f, h * 0.82f)
                lineTo(w * 0.85f, h * 0.16f)
            }
            drawPath(
                path = nPath,
                color = NdssPureWhite,
                style = Stroke(
                    width = strokePx,
                    cap = StrokeCap.Round,
                    join = StrokeJoin.Round,
                ),
            )

            // Signature Gold / Royal precision accent bar
            drawLine(
                color = accentStroke,
                start = Offset(w * 0.56f, h * 0.14f),
                end = Offset(w * 0.88f, h * 0.14f),
                strokeWidth = strokePx * 0.85f,
                cap = StrokeCap.Round,
            )
            drawCircle(
                color = NdssGold400,
                radius = strokePx * 0.52f,
                center = Offset(w * 0.15f, h * 0.84f),
            )
        }
    }
}

@Composable
fun NdssGoldDivider(
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(1.dp)
            .background(NdssGradients.goldHairlineGradient),
    )
}

/**
 * Primary interactive brand button with tactile spring scale & subtle hover elevation.
 */
@Composable
fun NdssPrimaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    containerColor: Color = NdssRoyal600,
    contentColor: Color = NdssPureWhite,
    leadingIcon: ImageVector? = null,
    trailingIcon: ImageVector? = null,
    enabled: Boolean = true,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()

    val scale by animateFloatAsState(
        targetValue = when {
            isPressed -> 0.98f
            isHovered -> 1.015f
            else -> 1f
        },
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "primary_btn_scale",
    )
    val animatedElevation by animateDpAsState(
        targetValue = if (isHovered) 6.dp else 2.dp,
        animationSpec = tween(NdssMotion.hoverTransitionMs),
        label = "primary_btn_elev",
    )

    Button(
        onClick = onClick,
        enabled = enabled,
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.small,
        colors = ButtonDefaults.buttonColors(
            containerColor = containerColor,
            contentColor = contentColor,
        ),
        elevation = ButtonDefaults.buttonElevation(
            defaultElevation = animatedElevation,
            pressedElevation = 0.dp,
            hoveredElevation = 6.dp,
        ),
        contentPadding = PaddingValues(horizontal = 18.dp, vertical = 12.dp),
        modifier = modifier
            .heightIn(min = NdssSpacing.minTouchTarget)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        if (trailingIcon != null) {
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = trailingIcon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
        }
    }
}

/**
 * Executive Subtle Gold button — high-contrast deep navy text on champagne gold.
 */
@Composable
fun NdssGoldAccentButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    leadingIcon: ImageVector? = null,
) {
    NdssPrimaryButton(
        text = text,
        onClick = onClick,
        containerColor = NdssGold400,
        contentColor = NdssNavy950,
        leadingIcon = leadingIcon,
        modifier = modifier,
    )
}

/**
 * Refined architectural secondary button with hover border glow.
 */
@Composable
fun NdssSecondaryButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    accentColor: Color = MaterialTheme.colorScheme.secondary,
    borderColor: Color = accentColor.copy(alpha = 0.55f),
    leadingIcon: ImageVector? = null,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()

    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.985f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "secondary_btn_scale",
    )
    val animatedBorder by animateColorAsState(
        targetValue = if (isHovered) accentColor else borderColor,
        animationSpec = tween(NdssMotion.hoverTransitionMs),
        label = "secondary_btn_border",
    )

    OutlinedButton(
        onClick = onClick,
        interactionSource = interactionSource,
        shape = MaterialTheme.shapes.small,
        border = BorderStroke(if (isHovered) NdssBorder.emphasis else NdssBorder.hairline, animatedBorder),
        colors = ButtonDefaults.outlinedButtonColors(contentColor = accentColor),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
        modifier = modifier
            .heightIn(min = NdssSpacing.minTouchTarget)
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            },
    ) {
        if (leadingIcon != null) {
            Icon(
                imageVector = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(18.dp),
            )
            Spacer(modifier = Modifier.width(8.dp))
        }
        Text(
            text = text,
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.SemiBold,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
    }
}

/**
 * Reusable interactive card with subtle pointer hover border illumination,
 * spring press physics, and Light/Dark executive surface styling.
 */
@Composable
fun NdssInteractiveCard(
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surface,
    borderColor: Color = LocalNdssBrand.current.subtleBorder,
    hoverBorderColor: Color = LocalNdssBrand.current.hoverBorder,
    borderWidth: Dp = NdssBorder.hairline,
    contentPadding: PaddingValues = PaddingValues(NdssSpacing.md),
    content: @Composable ColumnScope.() -> Unit,
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isHovered by interactionSource.collectIsHoveredAsState()
    val isPressed by interactionSource.collectIsPressedAsState()

    val animatedBorder by animateColorAsState(
        targetValue = if (isHovered && onClick != null) hoverBorderColor else borderColor,
        animationSpec = tween(NdssMotion.hoverTransitionMs),
        label = "card_hover_border",
    )
    val scale by animateFloatAsState(
        targetValue = if (isPressed && onClick != null) 0.99f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessMediumLow),
        label = "card_press_scale",
    )

    val clickModifier = if (onClick != null) {
        Modifier
            .clip(MaterialTheme.shapes.large)
            .hoverable(interactionSource = interactionSource)
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick,
            )
    } else {
        Modifier
    }

    Card(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .then(clickModifier),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = containerColor),
        border = BorderStroke(
            width = if (isHovered && onClick != null) NdssBorder.emphasis else borderWidth,
            color = animatedBorder,
        ),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (isHovered && onClick != null) 4.dp else 1.dp,
        ),
    ) {
        Column(
            modifier = Modifier.padding(contentPadding),
            content = content,
        )
    }
}

/**
 * Reusable Hero Banner with bespoke background art, brand gradient overlay, gold rule,
 * division eyebrow badge, display headline, and optional CTA slot.
 */
@Composable
fun NdssDivisionHeroHeader(
    @DrawableRes backgroundImageRes: Int,
    imageContentDescription: String,
    overlayGradient: Brush,
    eyebrowText: String,
    eyebrowIcon: ImageVector,
    eyebrowTint: Color,
    title: String,
    tagline: String,
    description: String,
    minHeight: Dp = 250.dp,
    borderAccent: Color = NdssGold400.copy(alpha = 0.35f),
    modifier: Modifier = Modifier,
    footerSlot: (@Composable () -> Unit)? = null,
) {
    Card(
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = NdssNavy950),
        border = BorderStroke(1.dp, borderAccent),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = modifier.fillMaxWidth(),
    ) {
        Box(modifier = Modifier.fillMaxWidth()) {
            Image(
                painter = painterResource(id = backgroundImageRes),
                contentDescription = imageContentDescription,
                contentScale = ContentScale.Crop,
                modifier = Modifier.matchParentSize(),
            )
            Box(
                modifier = Modifier
                    .matchParentSize()
                    .background(overlayGradient),
            )
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = minHeight)
                    .padding(NdssSpacing.lg),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Surface(
                    color = Color.White.copy(alpha = 0.10f),
                    shape = RoundedCornerShape(999.dp),
                    border = BorderStroke(1.dp, eyebrowTint.copy(alpha = 0.45f)),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 5.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Icon(
                            imageVector = eyebrowIcon,
                            contentDescription = null,
                            tint = eyebrowTint,
                            modifier = Modifier.size(14.dp),
                        )
                        Text(
                            text = eyebrowText,
                            style = MaterialTheme.typography.labelSmall,
                            color = NdssPureWhite,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                        )
                    }
                }

                Text(
                    text = title,
                    style = MaterialTheme.typography.displaySmall,
                    color = NdssPureWhite,
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .width(22.dp)
                            .height(2.dp)
                            .background(NdssGold400, RoundedCornerShape(999.dp)),
                    )
                    Text(
                        text = tagline,
                        style = MaterialTheme.typography.titleSmall,
                        color = NdssGold400,
                        fontWeight = FontWeight.SemiBold,
                    )
                }

                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color(0xFFDDE7F7),
                )

                if (footerSlot != null) {
                    Spacer(modifier = Modifier.height(4.dp))
                    footerSlot()
                }
            }
        }
    }
}
