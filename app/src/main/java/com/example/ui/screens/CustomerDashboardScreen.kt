package com.example.ui.screens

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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AssignmentTurnedIn
import androidx.compose.material.icons.rounded.HourglassTop
import androidx.compose.material.icons.rounded.ReceiptLong
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BusinessDivision
import com.example.data.model.CustomerOrderRecord
import com.example.data.model.RequestStatus
import com.example.ui.components.DivisionBadge
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.NdssSecondaryButton
import com.example.ui.components.PreviewModeNoticeBanner
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMetricCard
import com.example.ui.components.StatusPill
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.NdssRoutes
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun CustomerDashboardScreen(
    language: AppLanguage,
    orders: List<CustomerOrderRecord>,
    onStartEnquiry: (BusinessDivision, String) -> Unit,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    var divisionFilter by remember { mutableStateOf<BusinessDivision?>(null) }

    val visibleOrders = remember(orders, divisionFilter) {
        if (divisionFilter == null) orders else orders.filter { it.division == divisionFilter }
    }
    val activeCount = orders.count { it.status != RequestStatus.COMPLETED }
    val completedCount = orders.count { it.status == RequestStatus.COMPLETED }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "cust_header") {
                SectionHeader(
                    eyebrow = tr(language, "Customer Portal UI", "ग्राहक पोर्टल UI"),
                    title = tr(language, "My Requests & Tracking", "मेरे आवेदन एवं ट्रैकिंग"),
                    accentColor = brand.royalPrimary,
                )
            }

            item(key = "cust_preview_banner") {
                PreviewModeNoticeBanner(
                    title = tr(language, "Customer UI Preview (Local Sample + Session State)", "ग्राहक डैशबोर्ड प्रिव्यू (लोकल डेटा)"),
                    description = tr(
                        language,
                        "No login or live database is connected yet. Enquiries you submit in the Enquiry System automatically appear below, and status edits in Admin Dashboard reflect here instantly.",
                        "अभी लॉगिन या लाइव डेटाबेस जुड़ा नहीं है। पूछताछ फॉर्म में दर्ज नए आवेदन नीचे तुरंत दिखते हैं और एडमिन डैशबोर्ड से स्टेटस बदलने पर यहां अपडेट होते हैं।",
                    ),
                )
            }

            item(key = "cust_stats") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    StatMetricCard(
                        value = "${orders.size}",
                        label = tr(language, "Total Records", "कुल रिकॉर्ड"),
                        icon = Icons.Rounded.ReceiptLong,
                        accentColor = brand.royalPrimary,
                        modifier = Modifier.weight(1f),
                    )
                    StatMetricCard(
                        value = "$activeCount",
                        label = tr(language, "In Progress", "प्रक्रिया में"),
                        icon = Icons.Rounded.HourglassTop,
                        accentColor = brand.goldAccent,
                        modifier = Modifier.weight(1f),
                    )
                    StatMetricCard(
                        value = "$completedCount",
                        label = tr(language, "Completed", "पूर्ण"),
                        icon = Icons.Rounded.AssignmentTurnedIn,
                        accentColor = brand.cafePrimary,
                        modifier = Modifier.weight(1f),
                    )
                }
            }

            item(key = "cust_filters") {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = divisionFilter == null,
                        onClick = { divisionFilter = null },
                        label = { Text(tr(language, "All", "सभी")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                    FilterChip(
                        selected = divisionFilter == BusinessDivision.CAFE,
                        onClick = { divisionFilter = BusinessDivision.CAFE },
                        label = { Text(tr(language, "NDSS CAFE", "NDSS कैफे")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                    FilterChip(
                        selected = divisionFilter == BusinessDivision.AGENCY,
                        onClick = { divisionFilter = BusinessDivision.AGENCY },
                        label = { Text(tr(language, "Growth Agency", "ग्रोथ एजेंसी")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                }
            }

            items(visibleOrders, key = { it.referenceId }) { order ->
                val isCafe = order.division == BusinessDivision.CAFE
                val accent = if (isCafe) brand.cafePrimary else brand.royalPrimary
                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = brand.subtleBorder,
                    hoverBorderColor = accent,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DivisionBadge(division = order.division, language = language)
                            StatusPill(status = order.status, language = language)
                        }

                        Text(
                            text = order.serviceTitle.resolve(language),
                            style = MaterialTheme.typography.titleMedium,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "ID: ${order.referenceId}",
                                style = MaterialTheme.typography.labelMedium,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = order.feeSummary.resolve(language),
                                style = MaterialTheme.typography.labelMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }

                        OrderProgressStepper(
                            currentStep = order.status.stepIndex,
                            accentColor = accent,
                            language = language,
                        )

                        HorizontalDivider(color = brand.subtleBorder)

                        Text(
                            text = order.nextActionNote.resolve(language),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = order.updatedLabel.resolve(language),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
            }

            item(key = "cust_actions") {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    NdssPrimaryButton(
                        text = tr(language, "New Request", "नया अनुरोध"),
                        onClick = { onStartEnquiry(BusinessDivision.CAFE, "") },
                        containerColor = NdssRoyal600,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("customer_new_request_button"),
                    )
                    NdssSecondaryButton(
                        text = tr(language, "Need Help?", "सहायता चाहिए?"),
                        onClick = { onNavigate(NdssRoutes.CONTACT_SUPPORT) },
                        accentColor = brand.royalPrimary,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("customer_support_button"),
                    )
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}

@Composable
private fun OrderProgressStepper(
    currentStep: Int,
    accentColor: Color,
    language: AppLanguage,
) {
    val steps = listOf(
        tr(language, "Submitted", "दर्ज"),
        tr(language, "Review", "समीक्षा"),
        tr(language, "Active", "सक्रिय"),
        tr(language, "Done", "पूर्ण"),
    )
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            steps.indices.forEach { idx ->
                val done = idx <= currentStep
                Box(
                    modifier = Modifier
                        .size(12.dp)
                        .clip(CircleShape)
                        .background(if (done) accentColor else MaterialTheme.colorScheme.outline),
                )
                if (idx < steps.lastIndex) {
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .height(3.dp)
                            .background(
                                if (idx < currentStep) accentColor else MaterialTheme.colorScheme.outlineVariant,
                            ),
                    )
                }
            }
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            steps.forEachIndexed { idx, label ->
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (idx <= currentStep) accentColor else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (idx == currentStep) FontWeight.Bold else FontWeight.Normal,
                )
            }
        }
    }
}
