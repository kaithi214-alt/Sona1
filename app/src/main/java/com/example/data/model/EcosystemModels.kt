package com.example.data.model

import androidx.compose.runtime.Immutable
import com.example.ui.i18n.BilingualText

enum class BusinessDivision(
    val id: String,
    val title: BilingualText,
    val subtitle: BilingualText,
) {
    CAFE(
        id = "cafe",
        title = BilingualText("NDSS CAFE", "NDSS कैफे"),
        subtitle = BilingualText(
            "Digital & Banking Service Center",
            "डिजिटल एवं बैंकिंग सेवा केंद्र",
        ),
    ),
    AGENCY(
        id = "agency",
        title = BilingualText("NDSS DIGITAL GROWTH AGENCY", "NDSS डिजिटल ग्रोथ एजेंसी"),
        subtitle = BilingualText(
            "AI-Powered Digital Growth Solutions",
            "AI-संचालित डिजिटल ग्रोथ समाधान",
        ),
    ),
}

enum class ServiceCategory(val division: BusinessDivision, val label: BilingualText) {
    CAFE_BANKING(BusinessDivision.CAFE, BilingualText("Banking & AEPS", "बैंकिंग एवं AEPS")),
    CAFE_GOVT(BusinessDivision.CAFE, BilingualText("Govt Certificates", "सरकारी प्रमाण-पत्र")),
    CAFE_FORMS(BusinessDivision.CAFE, BilingualText("Online Forms & IDs", "ऑनलाइन फॉर्म एवं ID")),
    CAFE_UTILITY(BusinessDivision.CAFE, BilingualText("Bills & Utility", "बिल एवं यूटिलिटी")),
    AGENCY_WEB_APP(BusinessDivision.AGENCY, BilingualText("Web & Mobile Apps", "वेब एवं मोबाइल ऐप")),
    AGENCY_MARKETING(BusinessDivision.AGENCY, BilingualText("SEO & Growth Ads", "SEO एवं ग्रोथ विज्ञापन")),
    AGENCY_AI(BusinessDivision.AGENCY, BilingualText("AI & Automation", "AI एवं ऑटोमेशन")),
    AGENCY_BRANDING(BusinessDivision.AGENCY, BilingualText("Brand & Creatives", "ब्रांडिंग एवं क्रिएटिव")),
}

@Immutable
data class ServiceItem(
    val id: String,
    val division: BusinessDivision,
    val category: ServiceCategory,
    val name: BilingualText,
    val shortDescription: BilingualText,
    val feeLabel: BilingualText,
    val turnaround: BilingualText,
    val requiredDocuments: List<BilingualText>,
    val isPopular: Boolean = false,
)

@Immutable
data class PricingPackage(
    val id: String,
    val division: BusinessDivision,
    val tierName: BilingualText,
    val priceDisplay: BilingualText,
    val billingNote: BilingualText,
    val summary: BilingualText,
    val features: List<BilingualText>,
    val isRecommended: Boolean = false,
)

@Immutable
data class PortfolioProject(
    val id: String,
    val division: BusinessDivision,
    val clientLocation: BilingualText,
    val title: BilingualText,
    val categoryTag: BilingualText,
    val summary: BilingualText,
    val impactMetric: BilingualText,
    val deliverables: List<BilingualText>,
    val year: String,
)

enum class RequestStatus(val label: BilingualText, val stepIndex: Int) {
    PENDING(BilingualText("Submitted", "दर्ज किया गया"), 0),
    IN_REVIEW(BilingualText("In Review", "समीक्षा में"), 1),
    IN_PROGRESS(BilingualText("In Progress", "प्रक्रिया में"), 2),
    COMPLETED(BilingualText("Completed", "पूर्ण"), 3),
}

@Immutable
data class CustomerEnquiry(
    val id: String,
    val division: BusinessDivision,
    val serviceName: String,
    val customerName: String,
    val phone: String,
    val location: String,
    val budgetOrUrgency: String,
    val message: String,
    val createdAtLabel: BilingualText,
    val status: RequestStatus,
    val isUserSubmittedThisSession: Boolean = false,
)

@Immutable
data class CustomerOrderRecord(
    val referenceId: String,
    val division: BusinessDivision,
    val serviceTitle: BilingualText,
    val updatedLabel: BilingualText,
    val feeSummary: BilingualText,
    val status: RequestStatus,
    val nextActionNote: BilingualText,
)

@Immutable
data class AssistantMessage(
    val id: String,
    val isFromUser: Boolean,
    val text: BilingualText,
    val suggestedRoute: String? = null,
    val suggestedActionLabel: BilingualText? = null,
)

@Immutable
data class FaqItem(
    val id: String,
    val division: BusinessDivision?,
    val question: BilingualText,
    val answer: BilingualText,
)

@Immutable
data class BackendReadinessModule(
    val moduleName: BilingualText,
    val interfaceContract: String,
    val currentProvider: BilingualText,
    val futureTarget: String,
)
