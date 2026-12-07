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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Send
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.data.model.BusinessDivision
import com.example.data.model.CustomerEnquiry
import com.example.data.model.ServiceItem
import com.example.ui.components.NdssGoldAccentButton
import com.example.ui.components.NdssInteractiveCard
import com.example.ui.components.NdssPrimaryButton
import com.example.ui.components.NdssSecondaryButton
import com.example.ui.components.PreviewModeNoticeBanner
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.NdssRoutes
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssPureWhite
import com.example.ui.theme.NdssRoyal600
import com.example.ui.theme.NdssSpacing
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusSuccessBg
import com.example.viewmodel.EnquiryDraft

@Composable
fun EnquiryScreen(
    language: AppLanguage,
    draft: EnquiryDraft,
    services: List<ServiceItem>,
    lastSubmitted: CustomerEnquiry?,
    onSubmitEnquiry: (
        division: BusinessDivision,
        serviceName: String,
        customerName: String,
        phone: String,
        location: String,
        budgetOrUrgency: String,
        message: String,
    ) -> Unit,
    onResetSubmitted: () -> Unit,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current

    var selectedDivision by remember { mutableStateOf(draft.division) }
    var selectedService by remember { mutableStateOf(draft.selectedServiceName) }
    var customerName by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var location by remember { mutableStateOf("Patti, Kaimur") }
    var budgetOrUrgency by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }
    var validationError by remember { mutableStateOf<String?>(null) }

    LaunchedEffect(draft) {
        selectedDivision = draft.division
        if (draft.selectedServiceName.isNotBlank()) {
            selectedService = draft.selectedServiceName
        }
    }

    val divisionServices = remember(services, selectedDivision, language) {
        services.filter { it.division == selectedDivision }.map { it.name.resolve(language) }
    }

    val urgencyOptions = if (selectedDivision == BusinessDivision.CAFE) {
        listOf(
            tr(language, "Walk-in Today", "आज केंद्र विज़िट"),
            tr(language, "Urgent (1–2 Days)", "तत्काल (1–2 दिन)"),
            tr(language, "Standard", "सामान्य"),
        )
    } else {
        listOf("₹5k – ₹15k", "₹15k – ₹35k", "₹40k+ Custom")
    }

    LaunchedEffect(selectedDivision) {
        if (selectedService.isBlank() || (draft.selectedServiceName.isBlank() && selectedService !in divisionServices)) {
            selectedService = divisionServices.firstOrNull().orEmpty()
        }
        budgetOrUrgency = urgencyOptions.first()
    }

    val isCafe = selectedDivision == BusinessDivision.CAFE
    val accent = if (isCafe) brand.cafePrimary else NdssRoyal600

    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = NdssSpacing.formMaxWidth).fillMaxSize(),
            contentPadding = PaddingValues(NdssSpacing.md),
            verticalArrangement = Arrangement.spacedBy(NdssSpacing.md),
        ) {
            item(key = "enq_header") {
                SectionHeader(
                    eyebrow = tr(language, "Unified Enquiry Desk", "एकीकृत पूछताछ प्रणाली"),
                    title = tr(language, "Customer Enquiry System", "ग्राहक पूछताछ फॉर्म"),
                    accentColor = accent,
                )
            }

            item(key = "enq_notice") {
                PreviewModeNoticeBanner(
                    title = tr(language, "Local Interactive Mode (No Live Backend Yet)", "लोकल इंटरैक्टिव मोड (डेटाबेस अभी जुड़ा नहीं है)"),
                    description = tr(
                        language,
                        "Submitted enquiries are stored locally in this session and appear immediately in the Customer Dashboard and Admin Dashboard for testing.",
                        "दर्ज की गई पूछताछ लोकल सेशन में सुरक्षित होती है और तुरंत ग्राहक डैशबोर्ड व एडमिन डैशबोर्ड में दिखाई देती है।",
                    ),
                )
            }

            if (lastSubmitted != null) {
                item(key = "enq_success") {
                    NdssInteractiveCard(
                        containerColor = StatusSuccessBg,
                        borderColor = StatusSuccess.copy(alpha = 0.5f),
                        contentPadding = PaddingValues(NdssSpacing.lg),
                        modifier = Modifier.fillMaxWidth().testTag("enquiry_success_card"),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Icon(
                                    imageVector = Icons.Rounded.CheckCircle,
                                    contentDescription = null,
                                    tint = StatusSuccess,
                                )
                                Text(
                                    text = tr(language, "Enquiry Logged (Local Preview)", "पूछताछ दर्ज हो गई (लोकल प्रिव्यू)"),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = StatusSuccess,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                            Text(
                                text = "${tr(language, "Reference ID:", "संदर्भ संख्या:")} ${lastSubmitted.id}",
                                style = MaterialTheme.typography.titleSmall,
                                color = Color(0xFF0A1931),
                            )
                            Text(
                                text = "${lastSubmitted.customerName} • ${lastSubmitted.serviceName}",
                                style = MaterialTheme.typography.bodyMedium,
                                color = Color(0xFF10254A),
                            )
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                NdssPrimaryButton(
                                    text = tr(language, "Customer UI", "ग्राहक डैशबोर्ड"),
                                    onClick = { onNavigate(NdssRoutes.CUSTOMER_DASHBOARD) },
                                    containerColor = StatusSuccess,
                                    modifier = Modifier.weight(1f),
                                )
                                NdssSecondaryButton(
                                    text = tr(language, "Admin UI", "एडमिन डैशबोर्ड"),
                                    onClick = { onNavigate(NdssRoutes.ADMIN_DASHBOARD) },
                                    accentColor = StatusSuccess,
                                    modifier = Modifier.weight(1f),
                                )
                            }
                            NdssSecondaryButton(
                                text = tr(language, "Submit Another Enquiry", "नई पूछताछ दर्ज करें"),
                                onClick = {
                                    onResetSubmitted()
                                    customerName = ""
                                    phone = ""
                                    message = ""
                                },
                                accentColor = Color(0xFF0A1931),
                                modifier = Modifier.fillMaxWidth(),
                            )
                        }
                    }
                }
            }

            item(key = "enq_form") {
                NdssInteractiveCard(
                    containerColor = MaterialTheme.colorScheme.surface,
                    borderColor = brand.subtleBorder,
                    contentPadding = PaddingValues(NdssSpacing.lg),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                        Text(
                            text = tr(language, "1. Select Business Division", "1. व्यावसायिक प्रभाग चुनें"),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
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
                                    .testTag("enquiry_division_cafe"),
                            )
                            FilterChip(
                                selected = selectedDivision == BusinessDivision.AGENCY,
                                onClick = { selectedDivision = BusinessDivision.AGENCY },
                                label = { Text(tr(language, "Digital Growth Agency", "डिजिटल ग्रोथ एजेंसी")) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = brand.navyPrimary,
                                    selectedLabelColor = NdssGold400,
                                ),
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("enquiry_division_agency"),
                            )
                        }

                        Text(
                            text = tr(language, "2. Choose Service / Package", "2. सेवा या पैकेज चुनें"),
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(divisionServices) { svcName ->
                                FilterChip(
                                    selected = selectedService == svcName,
                                    onClick = { selectedService = svcName },
                                    label = { Text(svcName) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = accent,
                                        selectedLabelColor = NdssPureWhite,
                                    ),
                                    modifier = Modifier.minimumInteractiveComponentSize(),
                                )
                            }
                        }

                        OutlinedTextField(
                            value = selectedService,
                            onValueChange = { selectedService = it },
                            label = { Text(tr(language, "Selected Service / Topic", "चयनित सेवा / विषय")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("enquiry_service_input"),
                        )

                        OutlinedTextField(
                            value = customerName,
                            onValueChange = {
                                customerName = it
                                validationError = null
                            },
                            label = { Text(tr(language, "Full Name *", "पूरा नाम *")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("enquiry_name_input"),
                        )

                        OutlinedTextField(
                            value = phone,
                            onValueChange = {
                                phone = it
                                validationError = null
                            },
                            label = { Text(tr(language, "Mobile / WhatsApp Number *", "मोबाइल / व्हाट्सएप नंबर *")) },
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("enquiry_phone_input"),
                        )

                        OutlinedTextField(
                            value = location,
                            onValueChange = { location = it },
                            label = { Text(tr(language, "Village / Town / City", "गाँव / कस्बा / शहर")) },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth().testTag("enquiry_location_input"),
                        )

                        Text(
                            text = if (isCafe) {
                                tr(language, "3. Preferred Urgency", "3. प्राथमिकता")
                            } else {
                                tr(language, "3. Estimated Budget Range", "3. अनुमानित बजट")
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            items(urgencyOptions) { opt ->
                                FilterChip(
                                    selected = budgetOrUrgency == opt,
                                    onClick = { budgetOrUrgency = opt },
                                    label = { Text(opt) },
                                    colors = FilterChipDefaults.filterChipColors(
                                        selectedContainerColor = accent,
                                        selectedLabelColor = NdssPureWhite,
                                    ),
                                    modifier = Modifier.minimumInteractiveComponentSize(),
                                )
                            }
                        }

                        OutlinedTextField(
                            value = message,
                            onValueChange = { message = it },
                            label = { Text(tr(language, "Requirement Details", "आवश्यकता का विवरण")) },
                            minLines = 3,
                            maxLines = 5,
                            modifier = Modifier.fillMaxWidth().testTag("enquiry_message_input"),
                        )

                        if (validationError != null) {
                            Text(
                                text = validationError.orEmpty(),
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.error,
                                fontWeight = FontWeight.Medium,
                            )
                        }

                        val handleSubmit = {
                            val cleanDigits = phone.filter { it.isDigit() }
                            when {
                                customerName.trim().length < 2 -> {
                                    validationError = tr(
                                        language,
                                        "Please enter your full name.",
                                        "कृपया अपना पूरा नाम दर्ज करें।",
                                    )
                                }

                                cleanDigits.length < 10 -> {
                                    validationError = tr(
                                        language,
                                        "Please enter a valid 10-digit mobile number.",
                                        "कृपया सही 10 अंकों का मोबाइल नंबर दर्ज करें।",
                                    )
                                }

                                else -> {
                                    validationError = null
                                    onSubmitEnquiry(
                                        selectedDivision,
                                        selectedService.ifBlank { tr(language, "General Enquiry", "सामान्य पूछताछ") },
                                        customerName,
                                        phone,
                                        location,
                                        budgetOrUrgency.ifBlank { urgencyOptions.first() },
                                        message.ifBlank { tr(language, "Callback requested", "कॉल-बैक अनुरोध") },
                                    )
                                }
                            }
                        }

                        if (isCafe) {
                            NdssPrimaryButton(
                                text = tr(language, "Submit NDSS CAFE Enquiry", "NDSS कैफे पूछताछ दर्ज करें"),
                                onClick = handleSubmit,
                                containerColor = brand.cafePrimary,
                                contentColor = if (brand.isDark) Color(0xFF060E1F) else NdssPureWhite,
                                leadingIcon = Icons.Rounded.Send,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("enquiry_submit_button"),
                            )
                        } else {
                            NdssGoldAccentButton(
                                text = tr(language, "Submit Agency Proposal Request", "एजेंसी प्रस्ताव अनुरोध भेजें"),
                                onClick = handleSubmit,
                                leadingIcon = Icons.Rounded.Send,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("enquiry_submit_button"),
                            )
                        }
                    }
                }
            }
        }
    }
}
