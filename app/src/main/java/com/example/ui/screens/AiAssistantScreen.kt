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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.automirrored.rounded.Send
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.AssistChip
import androidx.compose.material3.FilledIconButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.model.AssistantMessage
import com.example.ui.components.NdssSecondaryButton
import com.example.ui.components.PreviewModeNoticeBanner
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing

@Composable
fun AiAssistantScreen(
    language: AppLanguage,
    messages: List<AssistantMessage>,
    onSendPrompt: (String) -> Unit,
    onResetChat: () -> Unit,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    var inputText by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    val quickPrompts = listOf(
        tr(language, "PAN & RTPS documents?", "पैन व RTPS दस्तावेज?"),
        tr(language, "AEPS banking charges?", "AEPS बैंकिंग शुल्क?"),
        tr(language, "Website & SEO pricing?", "वेबसाइट व SEO शुल्क?"),
        tr(language, "Patti center timings?", "पट्टी केंद्र का समय?"),
    )

    LaunchedEffect(messages.size) {
        if (messages.isNotEmpty()) {
            listState.animateScrollToItem(messages.lastIndex)
        }
    }

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        Column(
            modifier = Modifier
                .widthIn(max = NdssSpacing.screenMaxWidth)
                .fillMaxSize()
                .padding(horizontal = NdssSpacing.md, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    Icon(
                        imageVector = Icons.Rounded.AutoAwesome,
                        contentDescription = null,
                        tint = brand.goldAccent,
                    )
                    Column {
                        Text(
                            text = tr(language, "NDSS AI Assistant Interface", "NDSS AI सहायक इंटरफ़ेस"),
                            style = MaterialTheme.typography.titleLarge,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = tr(language, "Hindi & English Smart Guide", "हिंदी एवं अंग्रेजी स्मार्ट गाइड"),
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }
                TextButton(
                    onClick = onResetChat,
                    modifier = Modifier.minimumInteractiveComponentSize().testTag("ai_reset_button"),
                ) {
                    Icon(imageVector = Icons.Rounded.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(tr(language, "Reset", "रीसेट"))
                }
            }

            PreviewModeNoticeBanner(
                title = tr(language, "Local Rule-Based Preview (No Live LLM Connected)", "लोकल नियम-आधारित प्रिव्यू (लाइव AI बैकएंड अभी नहीं जुड़ा)"),
                description = tr(
                    language,
                    "Answers come from NDSS local bilingual knowledge rules — zero API keys needed today. Ready to swap in Gemini / server AI backend later.",
                    "उत्तर NDSS के लोकल द्विभाषी ज्ञान आधार से आते हैं — अभी कोई API कुंजी आवश्यक नहीं है। भविष्य में लाइव AI बैकएंड से जुड़ने के लिए तैयार।",
                ),
            )

            LazyColumn(
                state = listState,
                modifier = Modifier.weight(1f).fillMaxWidth(),
                contentPadding = PaddingValues(vertical = 6.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                items(messages, key = { it.id }) { msg ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = if (msg.isFromUser) Arrangement.End else Arrangement.Start,
                    ) {
                        Surface(
                            color = if (msg.isFromUser) NdssRoyal600 else MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(
                                topStart = 18.dp,
                                topEnd = 18.dp,
                                bottomStart = if (msg.isFromUser) 18.dp else 4.dp,
                                bottomEnd = if (msg.isFromUser) 4.dp else 18.dp,
                            ),
                            border = if (msg.isFromUser) null else BorderStroke(1.dp, brand.subtleBorder),
                            modifier = Modifier.widthIn(max = 560.dp),
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text(
                                    text = msg.text.resolve(language),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = if (msg.isFromUser) NdssPureWhite else MaterialTheme.colorScheme.onSurface,
                                )
                                if (!msg.isFromUser && msg.suggestedRoute != null && msg.suggestedActionLabel != null) {
                                    NdssSecondaryButton(
                                        text = msg.suggestedActionLabel.resolve(language),
                                        onClick = { onNavigate(msg.suggestedRoute) },
                                        accentColor = brand.royalPrimary,
                                        leadingIcon = Icons.AutoMirrored.Rounded.ArrowForward,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(quickPrompts) { chipText ->
                    AssistChip(
                        onClick = { onSendPrompt(chipText) },
                        label = { Text(chipText, fontWeight = FontWeight.Medium) },
                        modifier = Modifier.minimumInteractiveComponentSize(),
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                OutlinedTextField(
                    value = inputText,
                    onValueChange = { inputText = it },
                    placeholder = {
                        Text(
                            tr(
                                language,
                                "Ask about PAN, AEPS, websites, pricing...",
                                "पैन, AEPS, वेबसाइट या शुल्क के बारे में पूछें...",
                            ),
                        )
                    },
                    singleLine = true,
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier.weight(1f).testTag("ai_prompt_input"),
                )
                FilledIconButton(
                    onClick = {
                        if (inputText.isNotBlank()) {
                            onSendPrompt(inputText)
                            inputText = ""
                        }
                    },
                    colors = IconButtonDefaults.filledIconButtonColors(
                        containerColor = NdssRoyal600,
                        contentColor = NdssPureWhite,
                    ),
                    modifier = Modifier.size(52.dp).testTag("ai_send_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Send,
                        contentDescription = stringResource(R.string.cd_send_message),
                    )
                }
            }
        }
    }
}
