package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Call
import androidx.compose.material.icons.rounded.ContentCopy
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ExpandLess
import androidx.compose.material.icons.rounded.ExpandMore
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.mock.StaticEcosystemData
import com.example.data.model.BusinessDivision
import com.example.data.model.FaqItem
import com.example.ui.components.NdssGoldDivider
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.NdssSecondaryButton
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.NdssRoutes
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun ContactSupportScreen(
    language: AppLanguage,
    faqs: List<FaqItem>,
    onStartEnquiry: (BusinessDivision, String) -> Unit,
    onNavigate: (String) -> Unit,
    onShowToastMessage: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val clipboard = LocalClipboardManager.current
    var expandedFaqId by remember { mutableStateOf<String?>(faqs.firstOrNull()?.id) }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "contact_header") {
                SectionHeader(
                    eyebrow = tr(language, "Patti, Kaimur (Bhabua), Bihar", "पट्टी, कैमूर (भभुआ), बिहार"),
                    title = tr(language, "Contact & Support", "संपर्क एवं सहायता केंद्र"),
                    accentColor = brand.royalPrimary,
                )
            }

            // Executive Navy Location Card
            item(key = "contact_location") {
                Card(
                    shape = MaterialTheme.shapes.extraLarge,
                    colors = CardDefaults.cardColors(containerColor = brand.heroDarkSurface),
                    border = BorderStroke(1.dp, NdssGold400.copy(alpha = 0.42f)),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(NdssGradients.navyExecutiveGradient)
                            .padding(NdssSpacing.lg),
                        verticalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.LocationOn,
                                contentDescription = null,
                                tint = NdssGold400,
                            )
                            Text(
                                text = tr(language, "Headquarters & Walk-In Center", "मुख्यालय एवं सेवा केंद्र"),
                                style = MaterialTheme.typography.titleMedium,
                                color = NdssPureWhite,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                        Text(
                            text = StaticEcosystemData.businessAddress.resolve(language),
                            style = MaterialTheme.typography.bodyLarge,
                            color = Color(0xFFE3ECF9),
                        )
                        NdssGoldDivider()
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Schedule,
                                contentDescription = null,
                                tint = NdssGold400,
                                modifier = Modifier.size(18.dp),
                            )
                            Text(
                                text = tr(
                                    language,
                                    "CAFE Desk: Mon–Sat 9:00 AM – 7:00 PM • Agency Calls: Mon–Sat 10:00 AM – 8:00 PM",
                                    "कैफे काउंटर: सोम–शनि सुबह 9–शाम 7 • एजेंसी परामर्श: सुबह 10–रात 8",
                                ),
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFBFD4FF),
                            )
                        }
                    }
                }
            }

            // Support Channels with Copy-to-Clipboard
            item(key = "contact_channels") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    ContactChannelCard(
                        icon = Icons.Rounded.Call,
                        accent = brand.cafePrimary,
                        title = tr(language, "NDSS CAFE Helpdesk (Placeholder)", "NDSS कैफे हेल्पडेस्क (डेमो नंबर)"),
                        value = "+91 98000-00101",
                        onCopy = {
                            clipboard.setText(AnnotatedString("+91 98000-00101"))
                            onShowToastMessage(tr(language, "Phone copied to clipboard", "फ़ोन नंबर कॉपी किया गया"))
                        },
                    )
                    ContactChannelCard(
                        icon = Icons.Rounded.Email,
                        accent = brand.goldAccent,
                        title = tr(language, "Growth Agency & Enterprise Desk", "ग्रोथ एजेंसी एवं एंटरप्राइज ईमेल"),
                        value = "hello@ndssdigital.example",
                        onCopy = {
                            clipboard.setText(AnnotatedString("hello@ndssdigital.example"))
                            onShowToastMessage(tr(language, "Email copied to clipboard", "ईमेल कॉपी किया गया"))
                        },
                    )
                }
            }

            // Direct Support Actions
            item(key = "contact_ctas") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    NdssPrimaryButton(
                        text = tr(language, "Submit Enquiry", "पूछताछ दर्ज करें"),
                        onClick = { onStartEnquiry(BusinessDivision.CAFE, "") },
                        containerColor = NdssRoyal600,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("contact_enquiry_button"),
                    )
                    NdssSecondaryButton(
                        text = tr(language, "Ask AI Guide", "AI सहायक से पूछें"),
                        onClick = { onNavigate(NdssRoutes.AI_ASSISTANT) },
                        accentColor = brand.royalPrimary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("contact_ai_button"),
                    )
                }
            }

            // FAQ Accordion
            item(key = "faq_header") {
                SectionHeader(
                    eyebrow = tr(language, "Quick Answers", "त्वरित उत्तर"),
                    title = tr(language, "Frequently Asked Questions", "अक्सर पूछे जाने वाले प्रश्न"),
                    accentColor = brand.royalPrimary,
                )
            }

            items(faqs, key = { it.id }) { faq ->
                val expanded = expandedFaqId == faq.id
                NdssInteractiveCard(
                    onClick = { expandedFaqId = if (expanded) null else faq.id },
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = if (expanded) brand.royalPrimary else brand.subtleBorder,
                    hoverBorderColor = brand.royalPrimary,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(
                                text = faq.question.resolve(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.weight(1f).padding(end = 8.dp),
                            )
                            Icon(
                                imageVector = if (expanded) Icons.Rounded.ExpandLess else Icons.Rounded.ExpandMore,
                                contentDescription = null,
                                tint = brand.royalPrimary,
                            )
                        }
                        AnimatedVisibility(visible = expanded) {
                            Text(
                                text = faq.answer.resolve(language),
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }

            item(key = "contact_legal_links") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    NdssSecondaryButton(
                        text = tr(language, "Privacy Policy", "गोपनीयता नीति"),
                        onClick = { onNavigate(NdssRoutes.PRIVACY_POLICY) },
                        accentColor = brand.royalPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    NdssSecondaryButton(
                        text = tr(language, "Terms & Conditions", "नियम एवं शर्तें"),
                        onClick = { onNavigate(NdssRoutes.TERMS_CONDITIONS) },
                        accentColor = brand.royalPrimary,
                        modifier = Modifier.weight(1f),
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun ContactChannelCard(
    icon: ImageVector,
    accent: Color,
    title: String,
    value: String,
    onCopy: () -> Unit,
) {
    val brand = LocalNdssBrand.current
    NdssInteractiveCard(
        onClick = onCopy,
        containerColor = MaterialTheme.colorScheme.surface,
        borderColor = brand.subtleBorder,
        hoverBorderColor = accent,
        contentPadding = PaddingValues(14.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Surface(
                color = accent.copy(alpha = 0.14f),
                shape = RoundedCornerShape(10.dp),
                modifier = Modifier.size(40.dp),
            ) {
                Box(contentAlignment = Alignment.Center) {
                    Icon(imageVector = icon, contentDescription = null, tint = accent)
                }
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.SemiBold,
                )
            }
            IconButton(
                onClick = onCopy,
                modifier = Modifier.minimumInteractiveComponentSize(),
            ) {
                Icon(
                    imageVector = Icons.Rounded.ContentCopy,
                    contentDescription = "Copy",
                    tint = accent,
                )
            }
        }
    }
}
