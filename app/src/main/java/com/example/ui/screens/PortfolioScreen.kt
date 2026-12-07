package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.TrendingUp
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.model.BusinessDivision
import com.example.data.model.PortfolioProject
import com.example.ui.components.CheckBulletRow
import com.example.ui.components.DivisionBadge
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssSecondaryButton
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssSpacing

@Composable
fun PortfolioScreen(
    language: AppLanguage,
    projects: List<PortfolioProject>,
    onStartSimilarProject: (BusinessDivision, String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    var divisionFilter by remember { mutableStateOf<BusinessDivision?>(null) }

    val filtered = remember(projects, divisionFilter) {
        if (divisionFilter == null) projects else projects.filter { it.division == divisionFilter }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.screenMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "portfolio_header") {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    SectionHeader(
                        eyebrow = tr(language, "Proven Local & Digital Work", "प्रमाणित स्थानीय एवं डिजिटल कार्य"),
                        title = tr(language, "Portfolio & Projects", "पोर्टफोलियो एवं प्रोजेक्ट्स"),
                        accentColor = brand.royalPrimary,
                    )
                    Text(
                        text = tr(
                            language,
                            "Selected agency digital growth case studies and NDSS CAFE citizen service milestones across Kaimur (Bhabua) & Bihar.",
                            "कैमूर (भभुआ) एवं बिहार में हमारी ग्रोथ एजेंसी के प्रोजेक्ट्स और NDSS कैफे की नागरिक सेवा उपलब्धियां।",
                        ),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(
                            selected = divisionFilter == null,
                            onClick = { divisionFilter = null },
                            label = { Text(tr(language, "All Work", "सभी कार्य")) },
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("portfolio_filter_all"),
                        )
                        FilterChip(
                            selected = divisionFilter == BusinessDivision.AGENCY,
                            onClick = { divisionFilter = BusinessDivision.AGENCY },
                            label = { Text(tr(language, "Growth Agency", "ग्रोथ एजेंसी")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = brand.navyPrimary,
                                selectedLabelColor = NdssGold400,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("portfolio_filter_agency"),
                        )
                        FilterChip(
                            selected = divisionFilter == BusinessDivision.CAFE,
                            onClick = { divisionFilter = BusinessDivision.CAFE },
                            label = { Text(tr(language, "NDSS CAFE Impact", "कैफे प्रभाव")) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = brand.cafePrimary,
                                selectedLabelColor = NdssPureWhite,
                            ),
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("portfolio_filter_cafe"),
                        )
                    }
                }
            }

            items(filtered, key = { it.id }) { project ->
                val isCafe = project.division == BusinessDivision.CAFE
                val accent = if (isCafe) brand.cafePrimary else brand.royalPrimary

                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = brand.subtleBorder,
                    hoverBorderColor = if (isCafe) brand.cafePrimary else brand.goldAccent,
                    contentPadding = PaddingValues(NdssSpacing.lg),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            DivisionBadge(division = project.division, language = language)
                            Text(
                                text = project.year,
                                style = MaterialTheme.typography.labelMedium,
                                color = brand.goldAccent,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        Text(
                            text = project.title.resolve(language),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onSurface,
                            fontWeight = FontWeight.Bold,
                        )

                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.LocationOn,
                                    contentDescription = null,
                                    tint = brand.goldAccent,
                                    modifier = Modifier.size(15.dp),
                                )
                                Text(
                                    text = project.clientLocation.resolve(language),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Surface(
                                color = accent.copy(alpha = 0.12f),
                                shape = RoundedCornerShape(8.dp),
                            ) {
                                Text(
                                    text = project.categoryTag.resolve(language),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = accent,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                )
                            }
                        }

                        // Highlighted Outcome Callout Strip
                        Surface(
                            color = if (isCafe) brand.cafeSurfaceTint else brand.agencySurfaceTint,
                            shape = MaterialTheme.shapes.small,
                            border = BorderStroke(
                                1.dp,
                                if (isCafe) brand.cafeBorderTint else NdssGold400.copy(alpha = 0.4f),
                            ),
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.TrendingUp,
                                    contentDescription = null,
                                    tint = if (isCafe) brand.cafePrimary else NdssGold400,
                                    modifier = Modifier.size(18.dp),
                                )
                                Text(
                                    text = "${tr(language, "Measured Outcome:", "परिणाम:")} ${project.impactMetric.resolve(language)}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isCafe) brand.cafePrimary else NdssPureWhite,
                                )
                            }
                        }

                        Text(
                            text = project.summary.resolve(language),
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )

                        HorizontalDivider(color = brand.subtleBorder)

                        Column(verticalArrangement = Arrangement.spacedBy(5.dp)) {
                            project.deliverables.forEach { deliv ->
                                CheckBulletRow(text = deliv.resolve(language), tint = accent)
                            }
                        }

                        NdssSecondaryButton(
                            text = tr(language, "Request Similar Solution", "ऐसा ही समाधान मांगें"),
                            onClick = {
                                onStartSimilarProject(project.division, project.title.resolve(language))
                            },
                            accentColor = accent,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("portfolio_cta_${project.id}"),
                        )
                    }
                }
            }
        }
    }
}
