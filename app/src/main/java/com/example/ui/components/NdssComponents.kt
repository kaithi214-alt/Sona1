package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.model.BusinessDivision
import com.example.data.model.RequestStatus
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.NdssRoutes
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal200
import com.example.ui.theme.NdssSpacing
import com.example.ui.theme.StatusInfo
import com.example.ui.theme.StatusInfoBg
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessBg
import com.example.ui.theme.StatusWarning
import com.example.ui.theme.StatusWarningBg

@Composable
fun DivisionBadge(
    division: BusinessDivision,
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val isCafe = division == BusinessDivision.CAFE
    val bgColor = if (isCafe) brand.cafeContainer else brand.agencyContainer
    val fgColor = if (isCafe) brand.cafeOnContainer else brand.agencyOnContainer
    val borderTint = if (isCafe) brand.cafeBorderTint else brand.goldAccent.copy(alpha = 0.55f)
    val icon = if (isCafe) Icons.Rounded.AccountBalance else Icons.Rounded.RocketLaunch

    Surface(
        modifier = modifier,
        color = bgColor,
        shape = RoundedCornerShape(999.dp),
        border = BorderStroke(1.dp, borderTint),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isCafe) fgColor else NdssGold400,
                modifier = Modifier.size(13.dp),
            )
            Text(
                text = if (isCafe) {
                    tr(language, "NDSS CAFE", "NDSS कैफे")
                } else {
                    tr(language, "GROWTH AGENCY", "ग्रोथ एजेंसी")
                },
                style = MaterialTheme.typography.labelSmall,
                color = fgColor,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun StatusPill(
    status: RequestStatus,
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    val (bg, fg) = when (status) {
        RequestStatus.PENDING -> StatusWarningBg to StatusWarning
        RequestStatus.IN_REVIEW -> StatusInfoBg to StatusInfo
        RequestStatus.IN_PROGRESS -> MaterialTheme.colorScheme.secondaryContainer to MaterialTheme.colorScheme.onSecondaryContainer
        RequestStatus.COMPLETED -> StatusSuccessBg to StatusSuccess
    }
    Surface(
        modifier = modifier,
        color = bg,
        shape = RoundedCornerShape(999.dp),
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(7.dp)
                    .clip(CircleShape)
                    .background(fg),
            )
            Text(
                text = status.label.resolve(language),
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.SemiBold,
            )
        }
    }
}

@Composable
fun PreviewModeNoticeBanner(
    title: String,
    description: String,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    Surface(
        modifier = modifier.fillMaxWidth(),
        color = brand.goldContainer.copy(alpha = if (brand.isDark) 0.9f else 0.72f),
        shape = MaterialTheme.shapes.medium,
        border = BorderStroke(1.dp, brand.goldAccent.copy(alpha = 0.45f)),
    ) {
        Row(
            modifier = Modifier.padding(14.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalAlignment = Alignment.Top,
        ) {
            Icon(
                imageVector = Icons.Rounded.Info,
                contentDescription = null,
                tint = brand.goldAccent,
                modifier = Modifier.padding(top = 2.dp).size(20.dp),
            )
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
fun SectionHeader(
    eyebrow: String,
    title: String,
    accentColor: Color,
    actionLabel: String? = null,
    onActionClick: (() -> Unit)? = null,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom,
    ) {
        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Box(
                    modifier = Modifier
                        .width(16.dp)
                        .height(2.5.dp)
                        .background(brand.goldAccent, RoundedCornerShape(999.dp)),
                )
                Text(
                    text = eyebrow.uppercase(),
                    style = MaterialTheme.typography.labelSmall,
                    color = accentColor,
                    fontWeight = FontWeight.Bold,
                )
            }
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onBackground,
            )
        }
        if (actionLabel != null && onActionClick != null) {
            TextButton(
                onClick = onActionClick,
                modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
                Text(text = actionLabel, color = accentColor, style = MaterialTheme.typography.labelLarge)
                Spacer(modifier = Modifier.width(4.dp))
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = accentColor,
                    modifier = Modifier.size(16.dp),
                )
            }
        }
    }
}

@Composable
fun StatMetricCard(
    value: String,
    label: String,
    icon: ImageVector,
    accentColor: Color,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    NdssInteractiveCard(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = brand.subtleBorder,
        contentPadding = PaddingValues(14.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                color = accentColor.copy(alpha = 0.12f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, accentColor.copy(alpha = 0.22f)),
                modifier = Modifier.size(36.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accentColor,
                        modifier = Modifier.size(18.dp),
                    )
                }
            }
            Text(
                text = value,
                style = MaterialTheme.typography.headlineSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold,
            )
            Text(
                text = label,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}

@Composable
fun CheckBulletRow(
    text: String,
    tint: Color,
    textColor: Color = MaterialTheme.colorScheme.onSurface,
    modifier: Modifier = Modifier,
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Icon(
            imageVector = Icons.Rounded.CheckCircle,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.padding(top = 2.dp).size(16.dp),
        )
        Text(
            text = text,
            style = MaterialTheme.typography.bodyMedium,
            color = textColor,
        )
    }
}

@Composable
fun EcosystemFooter(
    language: AppLanguage,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.extraLarge,
        colors = CardDefaults.cardColors(containerColor = brand.heroDarkSurface),
        border = BorderStroke(1.dp, NdssGold400.copy(alpha = 0.35f)),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(NdssGradients.navyExecutiveGradient),
        ) {
            BoxWithConstraints(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(NdssSpacing.lg),
            ) {
                val isWide = maxWidth >= 560.dp

                Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                    if (isWide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(24.dp),
                            verticalAlignment = Alignment.Top,
                        ) {
                            FooterBrandColumn(
                                language = language,
                                modifier = Modifier.weight(1.3f),
                            )
                            FooterDivisionsColumn(
                                language = language,
                                onNavigate = onNavigate,
                                modifier = Modifier.weight(1f),
                            )
                            FooterQuickLinksColumn(
                                language = language,
                                onNavigate = onNavigate,
                                modifier = Modifier.weight(0.9f),
                            )
                        }
                    } else {
                        FooterBrandColumn(language = language, modifier = Modifier.fillMaxWidth())
                        NdssGoldDivider()
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(16.dp),
                        ) {
                            FooterDivisionsColumn(
                                language = language,
                                onNavigate = onNavigate,
                                modifier = Modifier.weight(1f),
                            )
                            FooterQuickLinksColumn(
                                language = language,
                                onNavigate = onNavigate,
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }

                    NdssGoldDivider()

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = tr(
                                language,
                                "© 2026 NDSS DIGITAL ECOSYSTEM • Patti, Kaimur (Bhabua), Bihar",
                                "© 2026 NDSS डिजिटल इकोसिस्टम • पट्टी, कैमूर (भभुआ), बिहार",
                            ),
                            style = MaterialTheme.typography.labelSmall,
                            color = Color(0xFF9FB4D4),
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun FooterBrandColumn(
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            NdssBrandEmblem(variant = EmblemVariant.PARENT, size = 38.dp)
            Column {
                Text(
                    text = tr(language, "NDSS DIGITAL ECOSYSTEM", "NDSS डिजिटल इकोसिस्टम"),
                    style = MaterialTheme.typography.titleSmall,
                    color = NdssPureWhite,
                    fontWeight = FontWeight.Bold,
                )
                Text(
                    text = tr(language, "Trust • Banking • AI Growth", "विश्वास • बैंकिंग • AI ग्रोथ"),
                    style = MaterialTheme.typography.labelSmall,
                    color = NdssGold400,
                )
            }
        }
        Text(
            text = tr(
                language,
                "A unified business ecosystem bringing trustworthy local citizen banking and AI-powered digital growth together.",
                "विश्वसनीय नागरिक बैंकिंग और AI-संचालित डिजिटल ग्रोथ को जोड़ने वाला एकीकृत व्यावसायिक प्लेटफॉर्म।",
            ),
            style = MaterialTheme.typography.bodySmall,
            color = Color(0xFFB9CBE6),
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            Icon(
                imageVector = Icons.Rounded.LocationOn,
                contentDescription = null,
                tint = NdssGold400,
                modifier = Modifier.size(15.dp),
            )
            Text(
                text = tr(language, "Main Road, Patti, Kaimur (Bhabua), Bihar", "मेन रोड, पट्टी, कैमूर (भभुआ), बिहार"),
                style = MaterialTheme.typography.labelSmall,
                color = Color(0xFFE3ECF9),
            )
        }
    }
}

@Composable
private fun FooterDivisionsColumn(
    language: AppLanguage,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = tr(language, "DIVISIONS", "व्यावसायिक प्रभाग"),
            style = MaterialTheme.typography.labelSmall,
            color = NdssGold400,
            fontWeight = FontWeight.Bold,
        )
        FooterLink(
            text = tr(language, "NDSS CAFE Portal", "NDSS कैफे पोर्टल"),
            tag = "footer_cafe_link",
            onClick = { onNavigate(NdssRoutes.CAFE_PORTAL) },
        )
        FooterLink(
            text = tr(language, "Digital Growth Agency", "डिजिटल ग्रोथ एजेंसी"),
            tag = "footer_agency_link",
            onClick = { onNavigate(NdssRoutes.AGENCY_PORTAL) },
        )
        FooterLink(
            text = tr(language, "Services & Pricing", "सेवाएं एवं शुल्क"),
            tag = "footer_pricing_link",
            onClick = { onNavigate(NdssRoutes.SERVICES_PRICING) },
        )
        FooterLink(
            text = tr(language, "Portfolio & Projects", "पोर्टफोलियो एवं प्रोजेक्ट्स"),
            tag = "footer_portfolio_link",
            onClick = { onNavigate(NdssRoutes.PORTFOLIO) },
        )
    }
}

@Composable
private fun FooterQuickLinksColumn(
    language: AppLanguage,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(modifier = modifier, verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(
            text = tr(language, "SUPPORT & LEGAL", "सहायता एवं कानूनी"),
            style = MaterialTheme.typography.labelSmall,
            color = NdssGold400,
            fontWeight = FontWeight.Bold,
        )
        FooterLink(
            text = tr(language, "Customer Enquiry", "ग्राहक पूछताछ"),
            tag = "footer_enquiry_link",
            onClick = { onNavigate(NdssRoutes.ENQUIRY) },
        )
        FooterLink(
            text = tr(language, "Contact & Support", "संपर्क एवं सहायता"),
            tag = "footer_contact_link",
            onClick = { onNavigate(NdssRoutes.CONTACT_SUPPORT) },
        )
        FooterLink(
            text = tr(language, "Privacy Policy", "गोपनीयता नीति"),
            tag = "footer_privacy_link",
            onClick = { onNavigate(NdssRoutes.PRIVACY_POLICY) },
        )
        FooterLink(
            text = tr(language, "Terms & Conditions", "नियम एवं शर्तें"),
            tag = "footer_terms_link",
            onClick = { onNavigate(NdssRoutes.TERMS_CONDITIONS) },
        )
    }
}

@Composable
private fun FooterLink(
    text: String,
    tag: String,
    onClick: () -> Unit,
) {
    Text(
        text = text,
        style = MaterialTheme.typography.labelMedium,
        color = NdssRoyal200,
        modifier = Modifier
            .testTag(tag)
            .clip(RoundedCornerShape(6.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 4.dp, horizontal = 2.dp),
    )
}
