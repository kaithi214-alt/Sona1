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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BusinessDivision
import com.example.data.model.PricingPackage
import com.example.data.model.ServiceItem
import com.example.ui.components.CheckBulletRow
import com.example.ui.components.DivisionBadge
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
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun ServicesPricingScreen(
    language: AppLanguage,
    packages: List<PricingPackage>,
    services: List<ServiceItem>,
    onSelectPlan: (BusinessDivision, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    var selectedDivision by remember { mutableStateOf<BusinessDivision?>(null) }

    val filteredPackages = remember(packages, selectedDivision) {
        if (selectedDivision == null) packages else packages.filter { it.division == selectedDivision }
    }
    val filteredServices = remember(services, selectedDivision) {
        if (selectedDivision == null) services else services.filter { it.division == selectedDivision }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "pricing_header") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = tr(language, "Transparent Pricing", "पारदर्शी शुल्क सूची"),
                        title = tr(language, "Services & Packages", "सेवाएं एवं पैकेज"),
                        accentColor = brand.royalPrimary,
                    )
                    Text(
                        text = tr(
                            language,
                            "Compare clear citizen rates at NDSS CAFE with executive AI growth packages from NDSS Digital Growth Agency.",
                            "NDSS कैफे के स्पष्ट नागरिक शुल्क और NDSS डिजिटल ग्रोथ एजेंसी के AI ग्रोथ पैकेज की तुलना करें।",
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = selectedDivision == null,
                            onClick = { selectedDivision = null },
                            label = { Text(tr(language, "All", "सभी")) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("pricing_filter_all"),
                        )
                        FilterChip(
                            selected = selectedDivision == BusinessDivision.CAFE,
                            onClick = { selectedDivision = BusinessDivision.CAFE },
                            label = { Text(tr(language, "NDSS CAFE", "NDSS कैफे")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = brand.cafePrimary,
                                selectedLabelColor = NdssPureWhite,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("pricing_filter_cafe"),
                        )
                        FilterChip(
                            selected = selectedDivision == BusinessDivision.AGENCY,
                            onClick = { selectedDivision = BusinessDivision.AGENCY },
                            label = { Text(tr(language, "Growth Agency", "ग्रोथ एजेंसी")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = brand.navyPrimary,
                                selectedLabelColor = NdssGold400,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("pricing_filter_agency"),
                        )
                    }
                }
            }

            items(filteredPackages, key = { it.id }) { pkg ->
                val isAgencyRecommended = pkg.division == BusinessDivision.AGENCY && pkg.isRecommended
                val isCafe = pkg.division == BusinessDivision.CAFE
                val cardBg = if (isAgencyRecommended) brand.agencySurfaceTint else MaterialTheme.colorScheme.surface
                val primaryText = if (isAgencyRecommended) NdssPureWhite else MaterialTheme.colorScheme.onSurface
                val secondaryText = if (isAgencyRecommended) brand.agencyMutedOnDark else MaterialTheme.colorScheme.onSurfaceVariant
                val priceColor = when {
                    isAgencyRecommended -> NdssGold400
                    isCafe -> brand.cafePrimary
                    else -> brand.royalPrimary
                }

                NdssInteractiveCard(
                    containerColor = cardBg,
                    borderColor = when {
                        isAgencyRecommended -> NdssGold400.copy(alpha = 0.7f)
                        pkg.isRecommended -> brand.cafePrimary
                        else -> brand.subtleBorder
                    },
                    borderWidth = if (pkg.isRecommended) NdssBorder.accent else NdssBorder.hairline,
                    contentPadding = PaddingValues(NdssSpacing.lg),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DivisionBadge(division = pkg.division, language = language)
                            if (pkg.isRecommended) {
                                Surface(
                                    color = if (isAgencyRecommended) NdssGold400.copy(alpha = 0.2f) else brand.goldContainer,
                                    shape = RoundedCornerShape(999.dp),
                                    border = BorderStroke(1.dp, NdssGold400.copy(alpha = 0.55f)),
                                ) {
                                    Text(
                                        text = tr(language, "RECOMMENDED", "लोकप्रिय पैक"),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = if (isAgencyRecommended) NdssGold400 else brand.goldAccent,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                                    )
                                }
                            }
                        }

                        Text(
                            text = pkg.tierName.resolve(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = primaryText,
                            fontWeight = FontWeight.Bold,
                        )

                        Row(
                            verticalAlignment = Alignment.Bottom,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Text(
                                text = pkg.priceDisplay.resolve(language),
                                style = MaterialTheme.typography.headlineMedium,
                                color = priceColor,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = pkg.billingNote.resolve(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = secondaryText,
                                modifier = Modifier.padding(bottom = 4.dp),
                            )
                        }

                        Text(
                            text = pkg.summary.resolve(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = secondaryText,
                        )

                        if (isAgencyRecommended) {
                            NdssGoldDivider()
                        } else {
                            HorizontalDivider(color = brand.subtleBorder)
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            pkg.features.forEach { feat ->
                                CheckBulletRow(
                                    text = feat.resolve(language),
                                    tint = priceColor,
                                    textColor = primaryText,
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        if (isAgencyRecommended) {
                            NdssGoldAccentButton(
                                text = tr(language, "Enquire About This Package", "इस पैकेज के लिए पूछताछ करें"),
                                onClick = { onSelectPlan(pkg.division, pkg.tierName.resolve(language)) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("pricing_cta_${pkg.id}"),
                            )
                        } else {
                            NdssPrimaryButton(
                                text = tr(language, "Enquire About This Package", "इस पैकेज के लिए पूछताछ करें"),
                                onClick = { onSelectPlan(pkg.division, pkg.tierName.resolve(language)) },
                                containerColor = if (isCafe) brand.cafePrimary else NdssRoyal600,
                                contentColor = if (isCafe && brand.isDark) Color(0xFF060E1F) else NdssPureWhite,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("pricing_cta_${pkg.id}"),
                            )
                        }
                    }
                }
            }

            item(key = "rate_card_header") {
                Spacer(modifier = Modifier.height(4.dp))
                SectionHeader(
                    eyebrow = tr(language, "Individual Rate Matrix", "व्यक्तिगत सेवा दर सूची"),
                    title = tr(language, "Per-Service Quick Reference", "प्रति-सेवा त्वरित शुल्क"),
                    accentColor = brand.cafePrimary,
                )
            }

            item(key = "rate_card_table") {
                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = brand.subtleBorder,
                    contentPadding = PaddingValues(16.dp),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    filteredServices.forEachIndexed { index, svc ->
                        val isCafe = svc.division == BusinessDivision.CAFE
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f).padding(end = 10.dp)) {
                                Text(
                                    text = svc.name.resolve(language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Text(
                                    text = "${svc.division.title.resolve(language)} • ${svc.turnaround.resolve(language)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Text(
                                text = svc.feeLabel.resolve(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = if (isCafe) brand.cafePrimary else brand.goldAccent,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        if (index < filteredServices.lastIndex) {
                            HorizontalDivider(color = brand.subtleBorder)
                        }
                    }
                }
            }
        }
    }
}
