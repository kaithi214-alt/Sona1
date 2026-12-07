package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ContactSupport
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BusinessDivision
import com.example.data.model.ServiceItem
import com.example.ui.components.DivisionBadge
import com.example.ui.components.EcosystemFooter
import com.example.ui.components.EmblemVariant
import com.example.ui.components.NdssBrandEmblem
import com.example.ui.components.NdssDivisionHeroHeader
import com.example.ui.components.NdssGoldAccentButton
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMetricCard
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.NdssRoutes
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssBorder
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal500
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun HomeScreen(
    language: AppLanguage,
    featuredServices: List<ServiceItem>,
    totalEnquiries: Int,
    onNavigate: (String) -> Unit,
    onStartEnquiry: (BusinessDivision, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.lg),
        ) {
            // 1. Unified Parent Brand Hero Banner (Navy Blue + Royal Blue + Subtle Gold)
            item(key = "hero") {
                NdssDivisionHeroHeader(
                    backgroundImageRes = R.drawable.img_ndss_ecosystem_hero_1796651150224,
                    imageContentDescription = stringResource(R.string.cd_ecosystem_hero),
                    overlayGradient = NdssGradients.parentHeroOverlay,
                    eyebrowText = tr(
                        language,
                        "PATTI, KAIMUR (BHABUA), BIHAR • UNIFIED PLATFORM",
                        "पट्टी, कैमूर (भभुआ), बिहार • एकीकृत प्लेटफॉर्म",
                    ),
                    eyebrowIcon = Icons.Rounded.LocationOn,
                    eyebrowTint = NdssGold400,
                    title = tr(language, "NDSS DIGITAL ECOSYSTEM", "NDSS डिजिटल इकोसिस्टम"),
                    tagline = tr(
                        language,
                        "Trusted Local Banking • AI-Powered Digital Growth",
                        "विश्वसनीय नागरिक बैंकिंग • AI-संचालित डिजिटल ग्रोथ",
                    ),
                    description = tr(
                        language,
                        "One authoritative parent brand uniting customer-friendly citizen & banking services at NDSS CAFE with executive AI digital growth solutions at NDSS Digital Growth Agency.",
                        "एक विश्वसनीय ब्रांड जो NDSS कैफे की सुगम बैंकिंग एवं सरकारी सेवाओं तथा NDSS डिजिटल ग्रोथ एजेंसी के आधुनिक AI बिजनेस समाधान को एक साथ लाता है।",
                    ),
                    minHeight = 290.dp,
                    footerSlot = {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            NdssPrimaryButton(
                                text = tr(language, "Start Enquiry", "पूछताछ करें"),
                                onClick = { onStartEnquiry(BusinessDivision.CAFE, "") },
                                containerColor = NdssRoyal600,
                                contentColor = NdssPureWhite,
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_enquiry_button"),
                            )
                            NdssGoldAccentButton(
                                text = tr(language, "Services & Pricing", "सेवाएं एवं शुल्क"),
                                onClick = { onNavigate(NdssRoutes.SERVICES_PRICING) },
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("hero_pricing_button"),
                            )
                        }
                    },
                )
            }

            // 2. Dual Brand Architecture — Two Related, Distinct Visual Identities
            item(key = "divisions_header") {
                SectionHeader(
                    eyebrow = tr(language, "Brand Architecture", "ब्रांड संरचना"),
                    title = tr(language, "Two Distinct Business Divisions", "दो विशिष्ट व्यावसायिक प्रभाग"),
                    accentColor = brand.royalPrimary,
                )
            }

            item(key = "division_cards") {
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val sideBySide = maxWidth >= 680.dp
                    if (sideBySide) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            CafeIdentityCard(
                                language = language,
                                onClick = { onNavigate(NdssRoutes.CAFE_PORTAL) },
                                modifier = Modifier.weight(1f),
                            )
                            AgencyIdentityCard(
                                language = language,
                                onClick = { onNavigate(NdssRoutes.AGENCY_PORTAL) },
                                modifier = Modifier.weight(1f),
                            )
                        }
                    } else {
                        Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                            CafeIdentityCard(
                                language = language,
                                onClick = { onNavigate(NdssRoutes.CAFE_PORTAL) },
                                modifier = Modifier.fillMaxWidth(),
                            )
                            AgencyIdentityCard(
                                language = language,
                                onClick = { onNavigate(NdssRoutes.AGENCY_PORTAL) },
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }

            // 3. Trust & Platform Metrics
            item(key = "metrics") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    StatMetricCard(
                        value = "3,500+",
                        label = tr(language, "Citizens Assisted", "सेवित नागरिक"),
                        icon = Icons.Rounded.Groups,
                        accentColor = brand.cafePrimary,
                        modifier = Modifier.weight(1f),
                    )
                    StatMetricCard(
                        value = "12",
                        label = tr(language, "Platform Modules", "पोर्टल मॉड्यूल"),
                        icon = Icons.Rounded.Verified,
                        accentColor = brand.royalPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    StatMetricCard(
                        value = "$totalEnquiries",
                        label = tr(language, "Session Enquiries", "सक्रिय पूछताछ"),
                        icon = Icons.Rounded.Mail,
                        accentColor = brand.goldAccent,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            // 4. Unified Portals & Dashboards Hub
            item(key = "portals_header") {
                SectionHeader(
                    eyebrow = tr(language, "Ecosystem Modules", "इकोसिस्टम मॉड्यूल"),
                    title = tr(language, "Portals, Dashboards & Tools", "पोर्टल, डैशबोर्ड एवं टूल्स"),
                    accentColor = brand.royalPrimary,
                )
            }

            item(key = "portals_grid") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        QuickPortalTile(
                            title = tr(language, "Customer Dashboard", "ग्राहक डैशबोर्ड"),
                            subtitle = tr(language, "Track orders & status", "ऑर्डर स्टेटस ट्रैक करें"),
                            icon = Icons.Rounded.Dashboard,
                            accent = brand.cafePrimary,
                            tag = "tile_customer_dashboard",
                            onClick = { onNavigate(NdssRoutes.CUSTOMER_DASHBOARD) },
                            modifier = Modifier.weight(1f),
                        )
                        QuickPortalTile(
                            title = tr(language, "Admin Dashboard", "एडमिन डैशबोर्ड"),
                            subtitle = tr(language, "Manage leads & queue", "लीड व कतार प्रबंधन"),
                            icon = Icons.Rounded.AdminPanelSettings,
                            accent = brand.goldAccent,
                            tag = "tile_admin_dashboard",
                            onClick = { onNavigate(NdssRoutes.ADMIN_DASHBOARD) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        QuickPortalTile(
                            title = tr(language, "Portfolio & Projects", "पोर्टफोलियो एवं कार्य"),
                            subtitle = tr(language, "Kaimur & Bihar results", "कैमूर व बिहार केस स्टडी"),
                            icon = Icons.Rounded.Work,
                            accent = brand.royalPrimary,
                            tag = "tile_portfolio",
                            onClick = { onNavigate(NdssRoutes.PORTFOLIO) },
                            modifier = Modifier.weight(1f),
                        )
                        QuickPortalTile(
                            title = tr(language, "AI Smart Guide", "AI स्मार्ट सहायक"),
                            subtitle = tr(language, "Hindi/EN preview chat", "हिंदी/अंग्रेजी चैट गाइड"),
                            icon = Icons.Rounded.AutoAwesome,
                            accent = brand.goldAccent,
                            tag = "tile_ai_assistant",
                            onClick = { onNavigate(NdssRoutes.AI_ASSISTANT) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        QuickPortalTile(
                            title = tr(language, "Enquiry System", "ग्राहक पूछताछ"),
                            subtitle = tr(language, "Book CAFE or Agency", "सेवा हेतु पूछताछ दर्ज करें"),
                            icon = Icons.Rounded.Mail,
                            accent = brand.cafePrimary,
                            tag = "tile_enquiry",
                            onClick = { onStartEnquiry(BusinessDivision.CAFE, "") },
                            modifier = Modifier.weight(1f),
                        )
                        QuickPortalTile(
                            title = tr(language, "Contact & Support", "संपर्क एवं सहायता"),
                            subtitle = tr(language, "Patti center & FAQs", "पट्टी केंद्र व प्रश्नोत्तर"),
                            icon = Icons.Rounded.ContactSupport,
                            accent = brand.royalPrimary,
                            tag = "tile_contact",
                            onClick = { onNavigate(NdssRoutes.CONTACT_SUPPORT) },
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // 5. Featured Services across Divisions
            item(key = "featured_header") {
                SectionHeader(
                    eyebrow = tr(language, "Popular Solutions", "लोकप्रिय समाधान"),
                    title = tr(language, "Most Requested Services", "सर्वाधिक मांग वाली सेवाएं"),
                    accentColor = brand.cafePrimary,
                    actionLabel = tr(language, "See All", "सभी देखें"),
                    onActionClick = { onNavigate(NdssRoutes.SERVICES_PRICING) },
                )
            }

            item(key = "featured_list") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    featuredServices.take(4).forEach { service ->
                        val isCafe = service.division == BusinessDivision.CAFE
                        NdssInteractiveCard(
                            onClick = { onStartEnquiry(service.division, service.name.resolve(language)) },
                            containerColor = MaterialTheme.colorScheme.surface,
                            borderColor = brand.subtleBorder,
                            hoverBorderColor = if (isCafe) brand.cafePrimary else brand.goldAccent,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    DivisionBadge(division = service.division, language = language)
                                    Text(
                                        text = service.feeLabel.resolve(language),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = if (isCafe) brand.cafePrimary else brand.goldAccent,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                                Text(
                                    text = service.name.resolve(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = service.shortDescription.resolve(language),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                        }
                    }
                }
            }

            // 6. Executive Multi-Column Footer
            item(key = "footer") {
                EcosystemFooter(language = language, onNavigate = onNavigate)
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

/**
 * Division 1 Card — NDSS CAFE: Light, open, trustworthy, customer-friendly civic banking aesthetic.
 */
@Composable
private fun CafeIdentityCard(
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    NdssInteractiveCard(
        onClick = onClick,
        containerColor = brand.cafeSurfaceTint,
        borderColor = brand.cafeBorderTint,
        hoverBorderColor = brand.cafePrimary,
        borderWidth = NdssBorder.emphasis,
        contentPadding = PaddingValues(NdssSpacing.lg),
        modifier = modifier.testTag("home_open_cafe_portal"),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                NdssBrandEmblem(variant = EmblemVariant.CAFE, size = 46.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = tr(language, "DIVISION 01 • TRUST & ACCESS", "प्रभाग 01 • विश्वास एवं सुगम सेवा"),
                        style = MaterialTheme.typography.labelSmall,
                        color = brand.goldAccent,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = BusinessDivision.CAFE.title.resolve(language),
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = BusinessDivision.CAFE.subtitle.resolve(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = brand.cafePrimary,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Text(
                text = tr(
                    language,
                    "Accessible walk-in digital banking, AEPS cash withdrawal, DMT transfers, PAN cards, Bihar RTPS certificates, and exam forms in Patti, Kaimur.",
                    "पट्टी, कैमूर में सुगम डिजिटल बैंकिंग, AEPS नकद निकासी, मनी ट्रांसफर, पैन कार्ड, बिहार RTPS प्रमाण-पत्र और ऑनलाइन फॉर्म सेवा।",
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = tr(language, "Open NDSS CAFE Portal", "NDSS कैफे पोर्टल खोलें"),
                    style = MaterialTheme.typography.labelLarge,
                    color = brand.cafePrimary,
                    fontWeight = FontWeight.Bold,
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = brand.cafePrimary,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

/**
 * Division 2 Card — NDSS DIGITAL GROWTH AGENCY: Executive dark navy, electric royal blue & subtle gold.
 */
@Composable
private fun AgencyIdentityCard(
    language: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    NdssInteractiveCard(
        onClick = onClick,
        containerColor = brand.agencySurfaceTint,
        borderColor = NdssGold400.copy(alpha = 0.42f),
        hoverBorderColor = NdssGold400,
        borderWidth = NdssBorder.emphasis,
        contentPadding = PaddingValues(NdssSpacing.lg),
        modifier = modifier.testTag("home_open_agency_portal"),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                NdssBrandEmblem(variant = EmblemVariant.AGENCY, size = 46.dp)
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = tr(language, "DIVISION 02 • EXECUTIVE AI STUDIO", "प्रभाग 02 • प्रीमियम AI स्टूडियो"),
                        style = MaterialTheme.typography.labelSmall,
                        color = NdssGold400,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = BusinessDivision.AGENCY.title.resolve(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = brand.agencyOnSurfaceTint,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = BusinessDivision.AGENCY.subtitle.resolve(language),
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFF93C5FD),
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }

            Text(
                text = tr(
                    language,
                    "High-impact websites, Android apps, Local SEO, performance Meta & Google ads, and 24/7 bilingual AI automation built to scale ambitious businesses.",
                    "महत्वाकांक्षी व्यवसायों के लिए आधुनिक वेबसाइट, एंड्रॉइड ऐप, लोकल SEO, परफॉर्मेंस विज्ञापन और 24/7 द्विभाषी AI ऑटोमेशन समाधान।",
                ),
                style = MaterialTheme.typography.bodyMedium,
                color = brand.agencyMutedOnDark,
            )

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = tr(language, "Enter Growth Agency Portal", "ग्रोथ एजेंसी पोर्टल खोलें"),
                    style = MaterialTheme.typography.labelLarge,
                    color = NdssGold400,
                    fontWeight = FontWeight.Bold,
                )
                Icon(
                    imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                    contentDescription = null,
                    tint = NdssGold400,
                    modifier = Modifier.size(18.dp),
                )
            }
        }
    }
}

@Composable
private fun QuickPortalTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    accent: Color,
    tag: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    NdssInteractiveCard(
        onClick = onClick,
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = brand.subtleBorder,
        hoverBorderColor = accent,
        contentPadding = PaddingValues(14.dp),
        modifier = modifier.testTag(tag),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Surface(
                color = accent.copy(alpha = 0.12f),
                shape = RoundedCornerShape(10.dp),
                border = BorderStroke(1.dp, accent.copy(alpha = 0.25f)),
                modifier = Modifier.size(36.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(
                        imageVector = icon,
                        contentDescription = null,
                        tint = accent,
                        modifier = Modifier.size(20.dp),
                    )
                }
            }
            Text(
                text = title,
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
            )
            Text(
                text = subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
            )
        }
    }
}
