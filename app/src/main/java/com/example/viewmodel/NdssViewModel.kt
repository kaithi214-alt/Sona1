package com.example.viewmodel

import androidx.lifecycle.ViewModel
import com.example.data.model.AssistantMessage
import com.example.data.model.BackendReadinessModule
import com.example.data.model.BusinessDivision
import com.example.data.model.CustomerEnquiry
import com.example.data.model.CustomerOrderRecord
import com.example.data.model.FaqItem
import com.example.data.model.PortfolioProject
import com.example.data.model.PricingPackage
import com.example.data.model.RequestStatus
import com.example.data.model.ServiceItem
import com.example.data.repository.EcosystemRepository
import com.example.data.repository.LocalStaticEcosystemRepository
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.bt
import com.example.ui.navigation.NdssRoutes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

data class EnquiryDraft(
    val division: BusinessDivision = BusinessDivision.CAFE,
    val selectedServiceName: String = "",
)

class NdssViewModel(
    private val repository: EcosystemRepository = LocalStaticEcosystemRepository(),
) : ViewModel() {

    private val _language = MutableStateFlow(AppLanguage.ENGLISH)
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _isDarkTheme = MutableStateFlow(false)
    val isDarkTheme: StateFlow<Boolean> = _isDarkTheme.asStateFlow()

    private val _enquiryDraft = MutableStateFlow(EnquiryDraft())
    val enquiryDraft: StateFlow<EnquiryDraft> = _enquiryDraft.asStateFlow()

    private val _lastSubmittedEnquiry = MutableStateFlow<CustomerEnquiry?>(null)
    val lastSubmittedEnquiry: StateFlow<CustomerEnquiry?> = _lastSubmittedEnquiry.asStateFlow()

    private val _chatMessages = MutableStateFlow(
        listOf(
            AssistantMessage(
                id = "welcome_1",
                isFromUser = false,
                text = bt(
                    en = "Namaste! Welcome to NDSS Digital Ecosystem (Patti, Kaimur). I am a local preview assistant ready to guide you across NDSS CAFE banking/govt services and NDSS Digital Growth Agency solutions. How can I help?",
                    hi = "नमस्ते! NDSS डिजिटल इकोसिस्टम (पट्टी, कैमूर) में आपका स्वागत है। मैं लोकल प्रिव्यू सहायक हूँ जो आपको NDSS कैफे बैंकिंग/सरकारी सेवाओं और NDSS डिजिटल ग्रोथ एजेंसी के बारे में जानकारी दे सकता हूँ। मैं कैसे मदद करूँ?",
                ),
                suggestedRoute = NdssRoutes.SERVICES_PRICING,
                suggestedActionLabel = bt("Browse Services & Pricing", "सेवाएं एवं शुल्क देखें"),
            ),
        ),
    )
    val chatMessages: StateFlow<List<AssistantMessage>> = _chatMessages.asStateFlow()

    val enquiries: StateFlow<List<CustomerEnquiry>> = repository.enquiries
    val customerOrders: StateFlow<List<CustomerOrderRecord>> = repository.customerOrders

    val services: List<ServiceItem> = repository.getServices()
    val pricingPackages: List<PricingPackage> = repository.getPricingPackages()
    val portfolioProjects: List<PortfolioProject> = repository.getPortfolioProjects()
    val faqs: List<FaqItem> = repository.getFaqs()
    val backendReadiness: List<BackendReadinessModule> = repository.getBackendReadiness()

    fun toggleLanguage() {
        _language.update { it.toggle() }
    }

    fun setLanguage(language: AppLanguage) {
        _language.value = language
    }

    fun toggleDarkTheme() {
        _isDarkTheme.update { !it }
    }

    fun prepareEnquiry(division: BusinessDivision, serviceName: String = "") {
        _enquiryDraft.value = EnquiryDraft(
            division = division,
            selectedServiceName = serviceName,
        )
        _lastSubmittedEnquiry.value = null
    }

    fun submitEnquiry(
        division: BusinessDivision,
        serviceName: String,
        customerName: String,
        phone: String,
        location: String,
        budgetOrUrgency: String,
        message: String,
    ): CustomerEnquiry {
        val created = repository.submitEnquiry(
            division = division,
            serviceName = serviceName,
            customerName = customerName,
            phone = phone,
            location = location,
            budgetOrUrgency = budgetOrUrgency,
            message = message,
        )
        _lastSubmittedEnquiry.value = created
        return created
    }

    fun clearLastSubmittedEnquiry() {
        _lastSubmittedEnquiry.value = null
    }

    fun updateEnquiryStatus(enquiryId: String, status: RequestStatus) {
        repository.updateEnquiryStatus(enquiryId, status)
    }

    fun sendAssistantPrompt(text: String) {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return

        val userMsg = AssistantMessage(
            id = "user_${System.currentTimeMillis()}",
            isFromUser = true,
            text = bt(trimmed, trimmed),
        )
        val botReply = repository.generateLocalAssistantReply(trimmed)
        _chatMessages.update { it + userMsg + botReply }
    }

    fun resetChat() {
        _chatMessages.update { it.take(1) }
    }
}
