package com.example.ui.screens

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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Inbox
import androidx.compose.material.icons.rounded.RocketLaunch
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BackendReadinessModule
import com.example.data.model.BusinessDivision
import com.example.data.model.CustomerEnquiry
import com.example.data.model.RequestStatus
import com.example.ui.components.DivisionBadge
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.PreviewModeNoticeBanner
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMetricCard
import com.example.ui.components.StatusPill
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssBorder
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun AdminDashboardScreen(
    language: AppLanguage,
    enquiries: List<CustomerEnquiry>,
    backendModules: List<BackendReadinessModule>,
    onUpdateStatus: (String, RequestStatus) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    var divisionFilter by remember { mutableStateOf<BusinessDivision?>(null) }

    val filtered = remember(enquiries, divisionFilter) {
        if (divisionFilter == null) enquiries else enquiries.filter { it.division == divisionFilter }
    }

    val cafeLeads = enquiries.count { it.division == BusinessDivision.CAFE }
    val agencyLeads = enquiries.count { it.division == BusinessDivision.AGENCY }
    val openCount = enquiries.count { it.status != RequestStatus.COMPLETED }
    val doneCount = enquiries.count { it.status == RequestStatus.COMPLETED }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "admin_header") {
                SectionHeader(
                    eyebrow = tr(language, "Operations Console UI", "संचालन कंसोल UI"),
                    title = tr(language, "Admin Dashboard", "एडमिन डैशबोर्ड"),
                    accentColor = brand.royalPrimary,
                )
            }

            item(key = "admin_notice") {
                PreviewModeNoticeBanner(
                    title = tr(language, "Admin UI Preview — Local Mock State Only", "एडमिन प्रिव्यू — केवल लोकल मॉक स्टेट"),
                    description = tr(
                        language,
                        "No live admin auth or cloud database is wired yet. Changing any enquiry status below updates local state immediately and reflects in Customer Dashboard.",
                        "अभी लाइव एडमिन लॉगिन या डेटाबेस जुड़ा नहीं है। नीचे किसी भी पूछताछ का स्टेटस बदलने पर ग्राहक डैशबोर्ड में तुरंत अपडेट दिखता है।",
                    ),
                )
            }

            item(key = "admin_kpis") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        StatMetricCard(
                            value = "$cafeLeads",
                            label = tr(language, "NDSS CAFE Queue", "NDSS कैफे कतार"),
                            icon = Icons.Rounded.AccountBalance,
                            accentColor = brand.cafePrimary,
                            modifier = Modifier.weight(1f),
                        )
                        StatMetricCard(
                            value = "$agencyLeads",
                            label = tr(language, "Agency Leads", "एजेंसी लीड्स"),
                            icon = Icons.Rounded.RocketLaunch,
                            accentColor = brand.royalPrimary,
                            modifier = Modifier.weight(1f),
                        )
                    }
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        StatMetricCard(
                            value = "$openCount",
                            label = tr(language, "Open Requests", "सक्रिय अनुरोध"),
                            icon = Icons.Rounded.Inbox,
                            accentColor = brand.goldAccent,
                            modifier = Modifier.weight(1f),
                        )
                        StatMetricCard(
                            value = "$doneCount",
                            label = tr(language, "Resolved", "निस्तारित"),
                            icon = Icons.Rounded.CheckCircle,
                            accentColor = brand.cafePrimary,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            item(key = "admin_queue_header") {
                SectionHeader(
                    eyebrow = tr(language, "Lead & Service Queue", "लीड एवं सेवा कतार"),
                    title = tr(language, "Manage Incoming Enquiries", "आने वाली पूछताछ का प्रबंधन"),
                    accentColor = brand.royalPrimary,
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    FilterChip(
                        selected = divisionFilter == null,
                        onClick = { divisionFilter = null },
                        label = { Text(tr(language, "All (${enquiries.size})", "सभी (${enquiries.size})")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                    FilterChip(
                        selected = divisionFilter == BusinessDivision.CAFE,
                        onClick = { divisionFilter = BusinessDivision.CAFE },
                        label = { Text(tr(language, "CAFE", "कैफे")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                    FilterChip(
                        selected = divisionFilter == BusinessDivision.AGENCY,
                        onClick = { divisionFilter = BusinessDivision.AGENCY },
                        label = { Text(tr(language, "Agency", "एजेंसी")) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                }
            }

            items(filtered, key = { it.id }) { enquiry ->
                val isCafe = enquiry.division == BusinessDivision.CAFE
                val accent = if (isCafe) brand.cafePrimary else NdssRoyal600
                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = if (enquiry.isUserSubmittedThisSession) brand.goldAccent else brand.subtleBorder,
                    borderWidth = if (enquiry.isUserSubmittedThisSession) NdssBorder.emphasis else NdssBorder.hairline,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DivisionBadge(division = enquiry.division, language = language)
                            StatusPill(status = enquiry.status, language = language)
                        }

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Text(
                                text = "${enquiry.customerName} (${enquiry.location})",
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontWeight = FontWeight.Bold,
                            )
                            Text(
                                text = enquiry.id,
                                style = MaterialTheme.typography.labelSmall,
                                color = accent,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        Text(
                            text = "${enquiry.serviceName} • ${enquiry.budgetOrUrgency}",
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = "${enquiry.phone}  |  ${enquiry.createdAtLabel.resolve(language)}",
                            style = MaterialTheme.typography.labelMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Text(
                            text = enquiry.message,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )

                        HorizontalDivider(color = brand.subtleBorder)

                        Text(
                            text = tr(language, "Update Local Status:", "लोकल स्टेटस अपडेट करें:"),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(RequestStatus.entries) { statusOption ->
                                val selected = enquiry.status == statusOption
                                FilterChip(
                                    selected = selected,
                                    onClick = { onUpdateStatus(enquiry.id, statusOption) },
                                    label = { Text(statusOption.label.resolve(language)) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = accent,
                                        selectedLabelColor = NdssPureWhite,
                                    ),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("admin_status_${enquiry.id}_${statusOption.name}"),
                                )
                            }
                        }
                    }
                }
            }

            item(key = "backend_readiness") {
                Spacer(modifier = Modifier.height(4.dp))
                SectionHeader(
                    eyebrow = tr(language, "Architecture Readiness", "आर्किटेक्चर तैयारी"),
                    title = tr(language, "Future Backend Integration Map", "भविष्य बैकएंड इंटीग्रेशन योजना"),
                    accentColor = brand.goldAccent,
                )
                Spacer(modifier = Modifier.height(10.dp))
                NdssInteractiveCard(
                    containerColor = brand.agencySurfaceTint,
                    borderColor = NdssGold400.copy(alpha = 0.45f),
                    contentPadding = PaddingValues(NdssSpacing.md),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        backendModules.forEachIndexed { idx, mod ->
                            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                Text(
                                    text = mod.moduleName.resolve(language),
                                    style = MaterialTheme.typography.titleSmall,
                                    color = NdssPureWhite,
                                    fontWeight = FontWeight.Bold,
                                )
                                Surface(
                                    color = NdssRoyal600.copy(alpha = 0.25f),
                                    shape = RoundedCornerShape(6.dp),
                                ) {
                                    Text(
                                        text = mod.interfaceContract,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NdssGold400,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                    )
                                }
                                Text(
                                    text = "${tr(language, "Now:", "वर्तमान:")} ${mod.currentProvider.resolve(language)}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = brand.agencyMutedOnDark,
                                )
                                Text(
                                    text = "${tr(language, "Target:", "लक्ष्य:")} ${mod.futureTarget}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = NdssPureWhite,
                                    fontWeight = FontWeight.Medium,
                                )
                            }
                            if (idx < backendModules.lastIndex) {
                                HorizontalDivider(color = NdssGold400.copy(alpha = 0.2f))
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
            }
        }
    }
}
