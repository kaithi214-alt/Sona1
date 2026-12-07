package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.VerifiedUser
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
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
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssBorder
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssSpacing

@Composable
fun CafePortalScreen(
    language: AppLanguage,
    cafeServices: List<ServiceItem>,
    onEnquireService: (BusinessDivision, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val cafeCategories = remember {
        listOf(
            null,
            ServiceCategory.CAFE_BANKING,
            ServiceCategory.CAFE_GOVT,
            ServiceCategory.CAFE_FORMS,
            ServiceCategory.CAFE_UTILITY,
        )
    }
    var selectedCategory by remember { mutableStateOf<ServiceCategory?>(null) }
    var expandedServiceId by remember { mutableStateOf<String?>(cafeServices.firstOrNull()?.id) }

    val filteredServices = remember(cafeServices, selectedCategory) {
        if (selectedCategory == null) cafeServices else cafeServices.filter { it.category == selectedCategory }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            // Division 1 Hero: Trustworthy, Accessible Navy-Blue Civic Banking Header
            item(key = "cafe_hero") {
                NdssDivisionHeroHeader(
                    backgroundImageRes = R.drawable.img_ndss_cafe_banner_1796651162493,
                    imageContentDescription = stringResource(R.string.cd_cafe_banner),
                    overlayGradient = NdssGradients.cafeHeroOverlay,
                    eyebrowText = tr(language, "DIVISION 01 • TRUSTED LOCAL DESK", "प्रभाग 01 • विश्वसनीय नागरिक केंद्र"),
                    eyebrowIcon = Icons.Rounded.AccountBalance,
                    eyebrowTint = NdssGold400,
                    title = tr(language, "NDSS CAFE", "NDSS कैफे"),
                    tagline = BusinessDivision.CAFE.subtitle.resolve(language),
                    description = tr(
                        language,
                        "Customer-friendly digital banking & citizen assistance in Patti, Kaimur (Bhabua). Transparent government fees, printed receipts, and verified online filing.",
                        "पट्टी, कैमूर (भभुआ) का सुगम एवं विश्वसनीय डिजिटल बैंकिंग व नागरिक सहायता केंद्र। पारदर्शी शुल्क, पक्की रसीद और त्रुटि-रहित ऑनलाइन आवेदन।",
                    ),
                    minHeight = 235.dp,
                )
            }

            // Accessible Center Schedule & Trust Guarantees Card
            item(key = "cafe_info_strip") {
                NdssInteractiveCard(
                    containerColor = brand.cafeSurfaceTint,
                    borderColor = brand.cafeBorderTint,
                    contentPadding = PaddingValues(NdssSpacing.md),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Surface(
                            color = brand.cafePrimary.copy(alpha = 0.14f),
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.size(44.dp),
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                Icon(
                                    imageVector = Icons.Rounded.Schedule,
                                    contentDescription = null,
                                    tint = brand.cafePrimary,
                                    modifier = Modifier.size(22.dp),
                                )
                            }
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(2.dp)) {
                            Text(
                                text = tr(
                                    language,
                                    "Patti Counter Hours: Mon–Sat, 9:00 AM – 7:00 PM",
                                    "पट्टी केंद्र समय: सोम–शनि, सुबह 9:00 – शाम 7:00",
                                ),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = tr(
                                    language,
                                    "Biometric AEPS • Bihar RTPS • NSDL/UTI PAN • Print & Scan Desk",
                                    "बायोमेट्रिक AEPS • बिहार RTPS • NSDL/UTI पैन • प्रिंट एवं स्कैन डेस्क",
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            // Accessible Category Filter Bar
            item(key = "cafe_categories") {
                SectionHeader(
                    eyebrow = tr(language, "Citizen Service Directory", "नागरिक सेवा निर्देशिका"),
                    title = tr(language, "Banking, Certificates & Forms", "बैंकिंग, प्रमाण-पत्र एवं फॉर्म"),
                    accentColor = brand.cafePrimary,
                )
                Spacer(modifier = Modifier.height(10.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(cafeCategories) { cat ->
                        val selected = selectedCategory == cat
                        FilterChip(
                            selected = selected,
                            onClick = { selectedCategory = cat },
                            label = {
                                Text(
                                    text = cat?.label?.resolve(language) ?: tr(language, "All CAFE", "सभी सेवाएं"),
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = brand.cafePrimary,
                                selectedLabelColor = NdssPureWhite,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("cafe_filter_${cat?.name ?: "ALL"}"),
                        )
                    }
                }
            }

            // Customer-Friendly Service Cards with Expandable Document Checklists
            items(filteredServices, key = { it.id }) { service ->
                val isExpanded = expandedServiceId == service.id
                NdssInteractiveCard(
                    onClick = { expandedServiceId = if (isExpanded) null else service.id },
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = if (isExpanded) brand.cafePrimary else brand.subtleBorder,
                    hoverBorderColor = brand.cafePrimary,
                    borderWidth = if (isExpanded) NdssBorder.emphasis else NdssBorder.hairline,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.Top,
                        ) {
                            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = service.category.label.resolve(language).uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = brand.goldAccent,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = service.name.resolve(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                            }
                            Icon(
                                imageVector = if (isExpanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = tr(language, "Toggle document checklist", "दस्तावेज सूची देखें"),
                                tint = brand.cafePrimary,
                            )
                        }

                        Text(
                            text = service.shortDescription.resolve(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Surface(
                                color = brand.cafeContainer,
                                shape = RoundedCornerShape(8.dp),
                                border = BorderStroke(1.dp, brand.cafeBorderTint),
                            ) {
                                Text(
                                    text = service.feeLabel.resolve(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = brand.cafeOnContainer,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
                                )
                            }
                            Text(
                                text = "⏱ ${service.turnaround.resolve(language)}",
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        AnimatedVisibility(visible = isExpanded) {
                            Column(
                                modifier = Modifier.padding(top = 6.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                HorizontalDivider(color = brand.subtleBorder)
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Description,
                                        contentDescription = null,
                                        tint = brand.cafePrimary,
                                        modifier = Modifier.size(16.dp),
                                    )
                                    Text(
                                        text = tr(language, "Documents to Carry", "आवश्यक दस्तावेज"),
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }
                                service.requiredDocuments.forEach { doc ->
                                    CheckBulletRow(text = doc.resolve(language), tint = brand.cafePrimary)
                                }
                                NdssPrimaryButton(
                                    text = tr(language, "Book Counter Slot / Enquire", "काउंटर स्लॉट बुक / पूछताछ करें"),
                                    onClick = {
                                        onEnquireService(BusinessDivision.CAFE, service.name.resolve(language))
                                    },
                                    containerColor = brand.cafePrimary,
                                    contentColor = if (brand.isDark) Color(0xFF060E1F) else NdssPureWhite,
                                    leadingIcon = Icons.Rounded.VerifiedUser,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 4.dp)
                                        .testTag("cafe_book_${service.id}"),
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
