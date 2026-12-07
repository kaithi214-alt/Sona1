package com.example.data.repository

import com.example.data.mock.StaticEcosystemData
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
import com.example.ui.i18n.bt
import com.example.ui.navigation.NdssRoutes
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.util.concurrent.atomic.AtomicInteger

/**
 * Clean backend-agnostic repository contract.
 * Currently backed by [LocalStaticEcosystemRepository].
 * Swap in Firestore / Supabase / Retrofit implementations later without changing ViewModels or UI.
 */
interface EcosystemRepository {
    val enquiries: StateFlow<List<CustomerEnquiry>>
    val customerOrders: StateFlow<List<CustomerOrderRecord>>

    fun getServices(): List<ServiceItem>
    fun getPricingPackages(): List<PricingPackage>
    fun getPortfolioProjects(): List<PortfolioProject>
    fun getFaqs(): List<FaqItem>
    fun getBackendReadiness(): List<BackendReadinessModule>

    fun submitEnquiry(
        division: BusinessDivision,
        serviceName: String,
        customerName: String,
        phone: String,
        location: String,
        budgetOrUrgency: String,
        message: String,
    ): CustomerEnquiry

    fun updateEnquiryStatus(enquiryId: String, newStatus: RequestStatus)

    fun generateLocalAssistantReply(prompt: String): AssistantMessage
}

class LocalStaticEcosystemRepository : EcosystemRepository {

    private val sequence = AtomicInteger(1043)

    private val _enquiries = MutableStateFlow(StaticEcosystemData.initialEnquiries)
    override val enquiries: StateFlow<List<CustomerEnquiry>> = _enquiries.asStateFlow()

    private val _customerOrders = MutableStateFlow(StaticEcosystemData.initialCustomerOrders)
    override val customerOrders: StateFlow<List<CustomerOrderRecord>> = _customerOrders.asStateFlow()

    override fun getServices(): List<ServiceItem> = StaticEcosystemData.services

    override fun getPricingPackages(): List<PricingPackage> = StaticEcosystemData.pricingPackages

    override fun getPortfolioProjects(): List<PortfolioProject> = StaticEcosystemData.portfolioProjects

    override fun getFaqs(): List<FaqItem> = StaticEcosystemData.faqs

    override fun getBackendReadiness(): List<BackendReadinessModule> =
        StaticEcosystemData.backendReadinessModules

    override fun submitEnquiry(
        division: BusinessDivision,
        serviceName: String,
        customerName: String,
        phone: String,
        location: String,
        budgetOrUrgency: String,
        message: String,
    ): CustomerEnquiry {
        val refId = "NDSS-ENQ-${sequence.getAndIncrement()}"
        val enquiry = CustomerEnquiry(
            id = refId,
            division = division,
            serviceName = serviceName,
            customerName = customerName.trim(),
            phone = phone.trim(),
            location = location.trim().ifBlank { "Patti, Kaimur" },
            budgetOrUrgency = budgetOrUrgency,
            message = message.trim(),
            createdAtLabel = bt("Just now (Local Preview)", "अभी (लोकल प्रिव्यू)"),
            status = RequestStatus.PENDING,
            isUserSubmittedThisSession = true,
        )
        _enquiries.update { current -> listOf(enquiry) + current }

        val linkedOrder = CustomerOrderRecord(
            referenceId = refId,
            division = division,
            serviceTitle = bt(serviceName, serviceName),
            updatedLabel = bt("Submitted just now • Local Demo", "अभी दर्ज • लोकल डेमो"),
            feeSummary = bt("Enquiry Estimate: $budgetOrUrgency", "अनुमानित विवरण: $budgetOrUrgency"),
            status = RequestStatus.PENDING,
            nextActionNote = bt(
                "Stored in local session state. You can update its live status inside Admin Dashboard.",
                "लोकल सेशन में सुरक्षित। आप एडमिन डैशबोर्ड से इसका स्टेटस बदलकर देख सकते हैं।",
            ),
        )
        _customerOrders.update { current -> listOf(linkedOrder) + current }
        return enquiry
    }

    override fun updateEnquiryStatus(enquiryId: String, newStatus: RequestStatus) {
        _enquiries.update { list ->
            list.map { item -> if (item.id == enquiryId) item.copy(status = newStatus) else item }
        }
        _customerOrders.update { list ->
            list.map { order ->
                if (order.referenceId == enquiryId) {
                    order.copy(
                        status = newStatus,
                        updatedLabel = bt("Updated in Admin Preview", "एडमिन प्रिव्यू में अपडेटेड"),
                    )
                } else {
                    order
                }
            }
        }
    }

    override fun generateLocalAssistantReply(prompt: String): AssistantMessage {
        val q = prompt.lowercase()
        val id = "bot_${System.currentTimeMillis()}"

        return when {
            listOf("pan", "पैन", "aadhaar", "आधार", "rtps", "caste", "income", "जाति", "आय", "निवास").any { q.contains(it) } -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "For PAN Card (₹180) or Bihar RTPS Certificates (₹60 each) at NDSS CAFE, Patti, please carry your original Aadhaar Card, 2 passport photos, and an active mobile number. e-PAN arrives in ~48 hours and RTPS certificates take 7–10 working days.",
                        hi = "NDSS कैफे, पट्टी में पैन कार्ड (₹180) या बिहार RTPS प्रमाण-पत्र (₹60 प्रति) के लिए कृपया अपना मूल आधार कार्ड, 2 पासपोर्ट फोटो और सक्रिय मोबाइल नंबर साथ लाएं। ई-पैन लगभग 48 घंटे और RTPS 7–10 कार्यदिवसों में तैयार होता है।",
                    ),
                    suggestedRoute = NdssRoutes.CAFE_PORTAL,
                    suggestedActionLabel = bt("Open NDSS CAFE Portal", "NDSS कैफे पोर्टल खोलें"),
                )
            }

            listOf("aeps", "bank", "cash", "money", "withdraw", "बैंक", "निकासी", "पैसे", "ट्रांसफर").any { q.contains(it) } -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "NDSS CAFE offers instant AEPS biometric cash withdrawal, bank balance enquiry, and Domestic Money Transfer (IMPS/NEFT) with printed receipts. Visit Main Road, Patti, Kaimur between 9:00 AM – 7:00 PM.",
                        hi = "NDSS कैफे पर आधार बायोमेट्रिक से तुरंत नकद निकासी (AEPS), बैलेंस जांच और पूरे भारत में मनी ट्रांसफर (IMPS/NEFT) की सुविधा रसीद सहित उपलब्ध है। समय: सुबह 9:00 से शाम 7:00 बजे।",
                    ),
                    suggestedRoute = NdssRoutes.CAFE_PORTAL,
                    suggestedActionLabel = bt("View Banking Services", "बैंकिंग सेवाएं देखें"),
                )
            }

            listOf("website", "app", "seo", "ads", "marketing", "agency", "वेबसाइट", "ऐप", "विज्ञापन", "एजेंसी", "ग्रोथ", "bot").any { q.contains(it) } -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "NDSS Digital Growth Agency builds bilingual websites (from ₹9,999), Android apps (from ₹24,999), Local SEO/Meta Lead Ads (₹5,999/mo), and 24/7 AI WhatsApp bots. Would you like to compare packages or request a custom proposal?",
                        hi = "NDSS डिजिटल ग्रोथ एजेंसी द्विभाषी वेबसाइट (₹9,999 से), एंड्रॉइड ऐप (₹24,999 से), लोकल SEO/विज्ञापन (₹5,999/माह) और 24/7 AI व्हाट्सएप बॉट बनाती है। क्या आप पैकेज देखना या प्रस्ताव मांगना चाहेंगे?",
                    ),
                    suggestedRoute = NdssRoutes.AGENCY_PORTAL,
                    suggestedActionLabel = bt("Explore Growth Agency", "ग्रोथ एजेंसी देखें"),
                )
            }

            listOf("price", "pricing", "cost", "fee", "rate", "शुल्क", "रेट", "कीमत", "पैकेज").any { q.contains(it) } -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "NDSS CAFE citizen services start from ₹10–₹180 (Student Pack ₹149, Citizen Combo ₹299). NDSS Digital Growth Agency packages start at ₹9,999 for Local Launchpad and ₹14,999/month for the AI Growth Accelerator.",
                        hi = "NDSS कैफे की सेवाएं ₹10–₹180 (छात्र पैक ₹149, नागरिक कॉम्बो ₹299) से शुरू होती हैं। NDSS ग्रोथ एजेंसी पैकेज ₹9,999 (लोकल लॉन्चपैड) और ₹14,999/माह (AI ग्रोथ एक्सेलरेटर) से उपलब्ध हैं।",
                    ),
                    suggestedRoute = NdssRoutes.SERVICES_PRICING,
                    suggestedActionLabel = bt("View Full Pricing", "संपूर्ण शुल्क सूची देखें"),
                )
            }

            listOf("location", "address", "patti", "kaimur", "bhabua", "time", "timing", "कहाँ", "पता", "समय", "पट्टी", "कैमूर", "contact").any { q.contains(it) } -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "Our center is located at Main Road, Patti, Kaimur (Bhabua), Bihar – 821101. Walk-in hours: Mon–Sat, 9:00 AM – 7:00 PM. Agency consultations are also available online across Bihar & India.",
                        hi = "हमारा केंद्र मेन रोड, पट्टी, कैमूर (भभुआ), बिहार – 821101 पर स्थित है। समय: सोमवार–शनिवार सुबह 9:00 से शाम 7:00 बजे तक। एजेंसी परामर्श ऑनलाइन भी उपलब्ध है।",
                    ),
                    suggestedRoute = NdssRoutes.CONTACT_SUPPORT,
                    suggestedActionLabel = bt("Open Contact & Support", "संपर्क एवं सहायता खोलें"),
                )
            }

            else -> {
                AssistantMessage(
                    id = id,
                    isFromUser = false,
                    text = bt(
                        en = "I'm the NDSS Local Preview Guide. Ask me about PAN/RTPS documents, AEPS banking charges, website & AI marketing pricing, or our Patti, Kaimur center timings — or submit a direct enquiry for a personalized callback.",
                        hi = "मैं NDSS लोकल प्रिव्यू गाइड हूँ। आप मुझसे पैन/RTPS दस्तावेज, AEPS बैंकिंग शुल्क, वेबसाइट व AI मार्केटिंग पैकेज, या पट्टी, कैमूर केंद्र के समय के बारे में पूछ सकते हैं — या सीधे पूछताछ दर्ज कर सकते हैं।",
                    ),
                    suggestedRoute = NdssRoutes.ENQUIRY,
                    suggestedActionLabel = bt("Submit Customer Enquiry", "ग्राहक पूछताछ दर्ज करें"),
                )
            }
        }
    }
}
