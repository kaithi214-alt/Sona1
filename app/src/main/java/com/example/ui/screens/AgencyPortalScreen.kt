package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.BusinessDivision
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceItem
import com.example.ui.components.CheckBulletRow
import com.example.ui.components.NdssDivisionHeroHeader
import com.example.ui.components.NdssGoldAccentButton
import com.example.ui.components.NdssGoldDivider
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssBorder
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssNavy800
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal400
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun AgencyPortalScreen(
    language: AppLanguage,
    agencyServices: List<ServiceItem>,
    onRequestProposal: (BusinessDivision, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val agencyCategories = remember {
        listOf(
            null,
            ServiceCategory.AGENCY_WEB_APP,
            ServiceCategory.AGENCY_MARKETING,
            ServiceCategory.AGENCY_AI,
            ServiceCategory.AGENCY_BRANDING,
        )
    }
    var selectedCategory by remember { mutableStateOf<ServiceCategory?>(null) }
    var selectedScopeIndex by remember { mutableStateOf(0) }

    val scopeOptions = listOf(
        Triple(
            tr(language, "Website + Maps", "वेबसाइट + मैप्स"),
            "₹9,999 – ₹14,999",
            tr(language, "Launch in 7–10 days • Best for local shops & clinics", "7–10 दिन में लॉन्च • दुकानों व क्लिनिक के लिए श्रेष्ठ"),
        ),
        Triple(
            tr(language, "SEO + Lead Ads", "SEO + विज्ञापन"),
            "₹5,999 – ₹14,999 / mo",
            tr(language, "Continuous Kaimur & Bihar lead pipeline with ROI tracking", "कैमूर व बिहार में नियमित ग्राहक लीड और ROI रिपोर्ट"),
        ),
        Triple(
            tr(language, "AI WhatsApp Bot", "AI व्हाट्सएप बॉट"),
            "₹7,999 setup",
            tr(language, "24/7 Hindi/English auto-replies & booking qualification", "24/7 हिंदी/अंग्रेजी ऑटो-रिप्लाई एवं बुकिंग"),
        ),
        Triple(
            tr(language, "Full App + Web", "संपूर्ण ऐप + वेब"),
            "₹39,999+",
            tr(language, "Custom Android app, web portal, and Admin CRM stack", "कस्टम एंड्रॉइड ऐप, वेब पोर्टल और एडमिन सिस्टम"),
        ),
    )

    val filteredServices = remember(agencyServices, selectedCategory) {
        if (selectedCategory == null) agencyServices else agencyServices.filter { it.category == selectedCategory }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            // Division 2 Hero: Executive Dark Midnight Navy, Royal Blue & Subtle Gold
            item(key = "agency_hero") {
                NdssDivisionHeroHeader(
                    backgroundImageRes = R.drawable.img_ndss_agency_banner_1796651154710,
                    imageContentDescription = stringResource(R.string.cd_agency_banner),
                    overlayGradient = NdssGradients.agencyHeroOverlay,
                    eyebrowText = tr(language, "DIVISION 02 • EXECUTIVE AI STUDIO", "प्रभाग 02 • प्रीमियम AI स्टूडियो"),
                    eyebrowIcon = Icons.Rounded.RocketLaunch,
                    eyebrowTint = NdssGold400,
                    title = tr(language, "NDSS DIGITAL GROWTH AGENCY", "NDSS डिजिटल ग्रोथ एजेंसी"),
                    tagline = BusinessDivision.AGENCY.subtitle.resolve(language),
                    description = tr(
                        language,
                        "Innovative, technology-focused digital engineering and AI marketing for high-growth businesses across Bihar and India.",
                        "बिहार और भारत के महत्वाकांक्षी व्यवसायों के लिए आधुनिक डिजिटल इंजीनियरिंग, ब्रांडिंग और AI-संचालित मार्केटिंग।",
                    ),
                    minHeight = 240.dp,
                )
            }

            // Executive Dark Interactive Scope & ROI Estimator Card
            item(key = "agency_estimator") {
                NdssInteractiveCard(
                    containerColor = brand.agencySurfaceTint,
                    borderColor = NdssGold400.copy(alpha = 0.45f),
                    borderWidth = NdssBorder.emphasis,
                    contentPadding = PaddingValues(NdssSpacing.lg),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.AutoAwesome,
                                contentDescription = null,
                                tint = NdssGold400,
                            )
                            Text(
                                text = tr(language, "Executive Project Scope Estimator", "प्रोजेक्ट निवेश अनुमानक"),
                                style = MaterialTheme.typography.titleMedium,
                                color = NdssPureWhite,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(scopeOptions.indices.toList()) { idx ->
                                FilterChip(
                                    selected = selectedScopeIndex == idx,
                                    onClick = { selectedScopeIndex = idx },
                                    label = { Text(scopeOptions[idx].first) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        containerColor = NdssNavy800,
                                        labelColor = Color(0xFFD6E4FA),
                                        selectedContainerColor = NdssRoyal600,
                                        selectedLabelColor = NdssPureWhite,
                                    ),
                                    border = FilterChipDefaults.filterChipBorder(
                                        enabled = true,
                                        selected = selectedScopeIndex == idx,
                                        borderColor = Color(0xFF2B4C82),
                                        selectedBorderColor = NdssGold400,
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("agency_estimator_chip_$idx"),
                                )
                            }
                        }
                        val chosen = scopeOptions[selectedScopeIndex]
                        Surface(
                            color = NdssNavy800.copy(alpha = 0.72f),
                            shape = MaterialTheme.shapes.medium,
                            border = BorderStroke(1.dp, NdssRoyal400.copy(alpha = 0.35f)),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(
                                    text = tr(language, "INDICATIVE INVESTMENT", "अनुमानित निवेश"),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = NdssGold400,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = chosen.second,
                                    style = MaterialTheme.typography.headlineSmall,
                                    color = NdssPureWhite,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = chosen.third,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFFBFD4FF),
                                )
                            }
                        }
                        NdssGoldAccentButton(
                            text = tr(language, "Request Executive Strategy Proposal", "रणनीतिक ग्रोथ प्रस्ताव मांगें"),
                            onClick = { onRequestProposal(BusinessDivision.AGENCY, chosen.first) },
                            leadingIcon = Icons.Rounded.Bolt,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("agency_estimator_cta"),
                        )
                    }
                }
            }

            // Capabilities Filter
            item(key = "agency_caps_header") {
                SectionHeader(
                    eyebrow = tr(language, "Technology & Growth Stack", "टेक्नोलॉजी एवं ग्रोथ स्टैक"),
                    title = tr(language, "AI-Powered Digital Solutions", "AI-संचालित डिजिटल समाधान"),
                    accentColor = brand.royalPrimary,
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(agencyCategories) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            label = {
                                Text(cat?.label?.resolve(language) ?: tr(language, "All Solutions", "सभी सेवाएं"))
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = NdssRoyal600,
                                selectedLabelColor = NdssPureWhite,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("agency_filter_${cat?.name ?: "ALL"}"),
                        )
                    }
                }
            }

            // Executive Agency Service Cards
            items(filteredServices, key = { it.id }) { service ->
                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = brand.subtleBorder,
                    hoverBorderColor = brand.goldAccent,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = service.category.label.resolve(language).uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = brand.goldAccent,
                                fontWeight = FontWeight.Bold,
                            )
                            Surface(
                                color = brand.agencyContainer,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, NdssGold400.copy(alpha = 0.4f)),
                            ) {
                                Text(
                                    text = service.feeLabel.resolve(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = brand.agencyOnContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                )
                            }
                        }
                        Text(
                            text = service.name.resolve(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )
                        Text(
                            text = service.shortDescription.resolve(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        NdssGoldDivider()
                        service.requiredDocuments.forEach { req ->
                            CheckBulletRow(
                                text = "${tr(language, "Onboarding:", "आवश्यकता:")} ${req.resolve(language)}",
                                tint = brand.royalPrimary,
                            )
                        }
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = "⚡ ${service.turnaround.resolve(language)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            NdssPrimaryButton(
                                text = tr(language, "Get Quote", "कोटेशन लें"),
                                onClick = {
                                    onRequestProposal(BusinessDivision.AGENCY, service.name.resolve(language))
                                },
                                containerColor = NdssRoyal600,
                                contentColor = NdssPureWhite,
                                modifier = Modifier.testTag("agency_enquire_${service.id}"),
                            )
                        }
                    }
                }
            }
        }
    }
}
