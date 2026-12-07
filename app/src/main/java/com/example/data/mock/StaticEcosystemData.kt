package com.example.data.mock

import com.example.data.model.BackendReadinessModule
import com.example.data.model.BusinessDivision
import com.example.data.model.CustomerEnquiry
import com.example.data.model.CustomerOrderRecord
import com.example.data.model.FaqItem
import com.example.data.model.PortfolioProject
import com.example.data.model.PricingPackage
import com.example.data.model.RequestStatus
import com.example.data.model.ServiceCategory
import com.example.data.model.ServiceItem
import com.example.ui.i18n.bt

object StaticEcosystemData {

    val businessAddress = bt(
        en = "Main Road, Patti, Kaimur (Bhabua), Bihar – 821101, India",
        hi = "मेन रोड, पट्टी, कैमूर (भभुआ), बिहार – 821101, भारत",
    )

    val services: List<ServiceItem> = listOf(
        // === NDSS CAFE: Banking & AEPS ===
        ServiceItem(
            id = "cafe_aeps",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_BANKING,
            name = bt("AEPS Cash Withdrawal & Balance Check", "AEPS नकद निकासी एवं बैलेंस जांच"),
            shortDescription = bt(
                "Instant Aadhaar-enabled biometric cash withdrawal, mini statement, and bank balance enquiry.",
                "आधार बायोमेट्रिक द्वारा तुरंत नकद निकासी, मिनी स्टेटमेंट और बैंक बैलेंस की जांच।",
            ),
            feeLabel = bt("₹10 – ₹20 / txn", "₹10 – ₹20 / लेनदेन"),
            turnaround = bt("Instant (2 mins)", "तुरंत (2 मिनट)"),
            requiredDocuments = listOf(
                bt("Aadhaar Number linked with Bank", "बैंक से जुड़ा आधार नंबर"),
                bt("Live Biometric Fingerprint", "बायोमेट्रिक फिंगरप्रिंट सत्यापन"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "cafe_dmt",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_BANKING,
            name = bt("Domestic Money Transfer (DMT)", "डोमेस्टिक मनी ट्रांसफर (DMT)"),
            shortDescription = bt(
                "Safe instant NEFT/IMPS money transfer to any bank account across India with printed receipt.",
                "भारत के किसी भी बैंक खाते में सुरक्षित IMPS/NEFT मनी ट्रांसफर और रसीद।",
            ),
            feeLabel = bt("1% (min ₹15)", "1% (न्यूनतम ₹15)"),
            turnaround = bt("Instant", "तुरंत"),
            requiredDocuments = listOf(
                bt("Beneficiary Account No. & IFSC", "प्राप्तकर्ता खाता संख्या एवं IFSC"),
                bt("Sender Mobile Number", "भेजने वाले का मोबाइल नंबर"),
            ),
            isPopular = true,
        ),
        // === NDSS CAFE: Govt Certificates ===
        ServiceItem(
            id = "cafe_rtps",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_GOVT,
            name = bt("Bihar RTPS Certificates (Caste / Income / Residence)", "बिहार RTPS प्रमाण-पत्र (जाति / आय / निवास)"),
            shortDescription = bt(
                "Complete online filing, self-declaration formatting, status tracking, and digitally signed certificate download.",
                "ऑनलाइन आवेदन, स्व-घोषणा पत्र, स्टेटस ट्रैकिंग और डिजिटल हस्ताक्षरित प्रमाण-पत्र डाउनलोड।",
            ),
            feeLabel = bt("₹60 per certificate", "₹60 प्रति प्रमाण-पत्र"),
            turnaround = bt("7–10 working days (Govt SLA)", "7–10 कार्यदिवस (सरकारी समय)"),
            requiredDocuments = listOf(
                bt("Aadhaar Card Copy", "आधार कार्ड की प्रति"),
                bt("Passport-size Photo", "पासपोर्ट साइज फोटो"),
                bt("Signed Self-Declaration", "हस्ताक्षरित स्व-घोषणा पत्र"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "cafe_pan",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_FORMS,
            name = bt("New PAN Card & Correction (NSDL / UTI)", "नया पैन कार्ड एवं सुधार (NSDL / UTI)"),
            shortDescription = bt(
                "Fresh PAN application, name/DOB correction, e-PAN download, and physical PVC card delivery tracking.",
                "नया पैन आवेदन, नाम/जन्मतिथि सुधार, ई-पैन डाउनलोड और कार्ड डिलीवरी ट्रैकिंग।",
            ),
            feeLabel = bt("₹180 (incl. Govt fee)", "₹180 (सरकारी शुल्क सहित)"),
            turnaround = bt("e-PAN in 48 hrs • Card 10 days", "ई-पैन 48 घंटे • कार्ड 10 दिन"),
            requiredDocuments = listOf(
                bt("Aadhaar Card", "आधार कार्ड"),
                bt("2 Passport Photos", "2 पासपोर्ट फोटो"),
                bt("Active Mobile & Email", "सक्रिय मोबाइल नंबर एवं ईमेल"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "cafe_exam",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_FORMS,
            name = bt("Exam, Scholarship & Job Form Filling", "परीक्षा, छात्रवृत्ति एवं सरकारी नौकरी फॉर्म"),
            shortDescription = bt(
                "Error-free filling for Bihar Board, SSC, Railway, Banking, PMS Scholarship, and admit card printing.",
                "बिहार बोर्ड, SSC, रेलवे, बैंकिंग, छात्रवृत्ति फॉर्म की सटीक ऑनलाइन फाइलिंग और एडमिट कार्ड प्रिंट।",
            ),
            feeLabel = bt("₹50 – ₹100 + portal fee", "₹50 – ₹100 + पोर्टल शुल्क"),
            turnaround = bt("15–20 mins", "15–20 मिनट"),
            requiredDocuments = listOf(
                bt("10th/12th Marksheets", "10वीं/12वीं अंकपत्र"),
                bt("Passport Photo & Signature", "पासपोर्ट फोटो एवं हस्ताक्षर"),
                bt("Category/Income Certificate (if applicable)", "जाति/आय प्रमाण-पत्र (यदि लागू हो)"),
            ),
        ),
        ServiceItem(
            id = "cafe_utility",
            division = BusinessDivision.CAFE,
            category = ServiceCategory.CAFE_UTILITY,
            name = bt("NBPDCL Electricity, Recharge & Train Tickets", "बिजली बिल, रिचार्ज एवं रेल टिकट बुकिंग"),
            shortDescription = bt(
                "South Bihar electricity bill payment, LPG booking, FASTag, mobile/DTH recharge, and IRCTC rail tickets.",
                "बिहार बिजली बिल भुगतान, गैस बुकिंग, FASTag, मोबाइल/DTH रिचार्ज और रेल टिकट बुकिंग।",
            ),
            feeLabel = bt("₹10 – ₹40 service fee", "₹10 – ₹40 सेवा शुल्क"),
            turnaround = bt("Instant with receipt", "तुरंत रसीद के साथ"),
            requiredDocuments = listOf(
                bt("CA Number / Consumer ID", "उपभोक्ता संख्या (CA नंबर)"),
                bt("Passenger ID for tickets", "टिकट हेतु यात्री पहचान पत्र"),
            ),
        ),

        // === NDSS DIGITAL GROWTH AGENCY ===
        ServiceItem(
            id = "agency_web",
            division = BusinessDivision.AGENCY,
            category = ServiceCategory.AGENCY_WEB_APP,
            name = bt("Business Websites & Custom Web Portals", "बिजनेस वेबसाइट एवं कस्टम वेब पोर्टल"),
            shortDescription = bt(
                "Fast, mobile-first bilingual websites, coaching/school portals, and e-commerce storefronts built for conversion.",
                "तेज, मोबाइल-फर्स्ट द्विभाषी वेबसाइट, कोचिंग/स्कूल पोर्टल और ई-कॉमर्स स्टोर का निर्माण।",
            ),
            feeLabel = bt("Starts ₹9,999", "₹9,999 से शुरू"),
            turnaround = bt("7–14 days", "7–14 दिन"),
            requiredDocuments = listOf(
                bt("Business Name & Service List", "व्यवसाय का नाम एवं सेवाओं की सूची"),
                bt("Logo or Brand Preferences", "लोगो या ब्रांड पसंद"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "agency_mobile",
            division = BusinessDivision.AGENCY,
            category = ServiceCategory.AGENCY_WEB_APP,
            name = bt("Android App & Customer Portal Development", "एंड्रॉइड ऐप एवं ग्राहक पोर्टल निर्माण"),
            shortDescription = bt(
                "Modern Android apps for local commerce, coaching institutes, clinics, and multi-branch service businesses.",
                "स्थानीय व्यापार, कोचिंग संस्थान, क्लिनिक और सेवा व्यवसायों के लिए आधुनिक एंड्रॉइड ऐप।",
            ),
            feeLabel = bt("Starts ₹24,999", "₹24,999 से शुरू"),
            turnaround = bt("3–5 weeks", "3–5 सप्ताह"),
            requiredDocuments = listOf(
                bt("Feature Scope Brief", "फीचर आवश्यकताओं का विवरण"),
                bt("Play Console Account Details", "प्ले कंसोल खाता विवरण"),
            ),
        ),
        ServiceItem(
            id = "agency_seo_ads",
            division = BusinessDivision.AGENCY,
            category = ServiceCategory.AGENCY_MARKETING,
            name = bt("Local SEO, Google Maps & Meta Lead Ads", "लोकल SEO, गूगल मैप्स एवं मेटा लीड विज्ञापन"),
            shortDescription = bt(
                "Dominate Kaimur, Bhabua, Sasaram & Bihar search results with Google Business optimization and ROI-tracked ads.",
                "कैमूर, भभुआ, सासाराम और बिहार में गूगल सर्च रैंकिंग और हाई-कन्वर्जन मेटा/गूगल विज्ञापन।",
            ),
            feeLabel = bt("₹5,999 / month", "₹5,999 / माह"),
            turnaround = bt("Setup in 48 hrs", "48 घंटे में सेटअप"),
            requiredDocuments = listOf(
                bt("Shop Address & Photos", "दुकान का पता एवं फोटो"),
                bt("Monthly Ad Budget Plan", "मासिक विज्ञापन बजट योजना"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "agency_ai_bot",
            division = BusinessDivision.AGENCY,
            category = ServiceCategory.AGENCY_AI,
            name = bt("AI WhatsApp Lead Bots & Workflow Automation", "AI व्हाट्सएप लीड बॉट एवं ऑटोमेशन"),
            shortDescription = bt(
                "24/7 Hindi + English AI enquiry qualification, automated appointment booking, and CRM lead routing.",
                "24/7 हिंदी + अंग्रेजी AI पूछताछ ऑटोमेशन, अपॉइंटमेंट बुकिंग और लीड मैनेजमेंट सिस्टम।",
            ),
            feeLabel = bt("₹7,999 setup + plan", "₹7,999 सेटअप + प्लान"),
            turnaround = bt("5–7 days", "5–7 दिन"),
            requiredDocuments = listOf(
                bt("FAQ & Pricing Sheet", "अक्सर पूछे जाने वाले प्रश्न एवं रेट लिस्ट"),
                bt("WhatsApp Business Number", "व्हाट्सएप बिजनेस नंबर"),
            ),
            isPopular = true,
        ),
        ServiceItem(
            id = "agency_brand",
            division = BusinessDivision.AGENCY,
            category = ServiceCategory.AGENCY_BRANDING,
            name = bt("Brand Identity, Reels & Social Growth Kit", "ब्रांड आइडेंटिटी, रील्स एवं सोशल मीडिया किट"),
            shortDescription = bt(
                "Logo systems, festival & offer creatives, Hindi/English ad copies, and high-retention short-form video strategy.",
                "प्रोफेशनल लोगो, त्योहार व ऑफर पोस्टर, हिंदी/अंग्रेजी विज्ञापन कॉपी और रील्स ग्रोथ रणनीति।",
            ),
            feeLabel = bt("₹4,499 / month", "₹4,499 / माह"),
            turnaround = bt("3–5 days first pack", "3–5 दिन में पहला पैक"),
            requiredDocuments = listOf(
                bt("Brand Story & Target Audience", "ब्रांड परिचय एवं लक्षित ग्राहक"),
            ),
        ),
    )

    val pricingPackages: List<PricingPackage> = listOf(
        // NDSS CAFE Packages
        PricingPackage(
            id = "pkg_cafe_student",
            division = BusinessDivision.CAFE,
            tierName = bt("Student Form & Document Pack", "छात्र फॉर्म एवं डॉक्यूमेंट पैक"),
            priceDisplay = bt("₹149", "₹149"),
            billingNote = bt("Per application bundle", "प्रति आवेदन बंडल"),
            summary = bt(
                "Ideal for Bihar Board, college admission, and scholarship applicants needing error-free filing.",
                "बिहार बोर्ड, कॉलेज एडमिशन और छात्रवृत्ति आवेदकों के लिए सटीक फॉर्म और डॉक्यूमेंट पैक।",
            ),
            features = listOf(
                bt("Online form submission & verification", "ऑनलाइन फॉर्म सबमिशन एवं जांच"),
                bt("Photo/Signature resizing & PDF merge", "फोटो/हस्ताक्षर रिसाइजिंग एवं PDF"),
                bt("2 laser printouts + WhatsApp soft copy", "2 लेजर प्रिंट + व्हाट्सएप सॉफ्ट कॉपी"),
            ),
        ),
        PricingPackage(
            id = "pkg_cafe_citizen",
            division = BusinessDivision.CAFE,
            tierName = bt("Citizen Essential Combo", "नागरिक आवश्यक कॉम्बो"),
            priceDisplay = bt("₹299", "₹299"),
            billingNote = bt("3 RTPS + Print Bundle", "3 RTPS प्रमाण-पत्र बंडल"),
            summary = bt(
                "Complete Caste, Income, and Residence certificate filing with status alerts and lamination.",
                "जाति, आय और निवास प्रमाण-पत्र का संपूर्ण आवेदन, स्टेटस अपडेट और लैमिनेशन सहित।",
            ),
            features = listOf(
                bt("Caste + Income + Domicile RTPS filing", "जाति + आय + निवास RTPS आवेदन"),
                bt("Self-declaration drafting & scanning", "स्व-घोषणा पत्र एवं स्कैनिंग"),
                bt("Final laminated printouts upon approval", "स्वीकृति पर लैमिनेटेड प्रिंटआउट"),
            ),
            isRecommended = true,
        ),
        // NDSS Agency Packages
        PricingPackage(
            id = "pkg_agency_starter",
            division = BusinessDivision.AGENCY,
            tierName = bt("Local Launchpad", "लोकल लॉन्चपैड"),
            priceDisplay = bt("₹9,999", "₹9,999"),
            billingNote = bt("One-time project", "एकमुश्त प्रोजेक्ट"),
            summary = bt(
                "Get your local business online with a high-speed bilingual website and Google Maps setup.",
                "हाई-स्पीड द्विभाषी वेबसाइट और गूगल मैप्स सेटअप के साथ अपने व्यवसाय को ऑनलाइन लाएं।",
            ),
            features = listOf(
                bt("5-Page Responsive Bilingual Website", "5-पेज रिस्पॉन्सिव द्विभाषी वेबसाइट"),
                bt("Google Business Profile Optimization", "गूगल बिजनेस प्रोफाइल ऑप्टिमाइजेशन"),
                bt("WhatsApp Direct Lead Button", "व्हाट्सएप डायरेक्ट लीड बटन"),
                bt("30 Days Free Technical Support", "30 दिन मुफ्त तकनीकी सहायता"),
            ),
        ),
        PricingPackage(
            id = "pkg_agency_growth",
            division = BusinessDivision.AGENCY,
            tierName = bt("AI Growth Accelerator", "AI ग्रोथ एक्सेलरेटर"),
            priceDisplay = bt("₹14,999", "₹14,999"),
            billingNote = bt("Per month • Best Value", "प्रति माह • सर्वाधिक लोकप्रिय"),
            summary = bt(
                "Full-funnel AI lead generation, SEO, performance ads, and monthly brand creatives.",
                "संपूर्ण AI लीड जनरेशन, SEO, परफॉर्मेंस विज्ञापन और मासिक ब्रांड क्रिएटिव्स।",
            ),
            features = listOf(
                bt("Meta & Google Lead Generation Campaigns", "मेटा एवं गूगल लीड विज्ञापन कैंपेन"),
                bt("24/7 AI Hindi/English Enquiry Assistant", "24/7 AI हिंदी/अंग्रेजी पूछताछ बॉट"),
                bt("16 Branded Creatives + 4 Short Reels", "16 ब्रांड पोस्टर + 4 शॉर्ट रील्स"),
                bt("Bi-weekly ROI & Lead Analytics Report", "पाक्षिक ROI एवं लीड एनालिटिक्स रिपोर्ट"),
            ),
            isRecommended = true,
        ),
        PricingPackage(
            id = "pkg_agency_scale",
            division = BusinessDivision.AGENCY,
            tierName = bt("Enterprise Ecosystem", "एंटरप्राइज इकोसिस्टम"),
            priceDisplay = bt("₹39,999+", "₹39,999+"),
            billingNote = bt("Custom Scope", "कस्टम प्रोजेक्ट"),
            summary = bt(
                "Custom web + Android app platform, admin dashboard, CRM automation, and dedicated growth strategist.",
                "कस्टम वेब + एंड्रॉइड ऐप प्लेटफॉर्म, एडमिन डैशबोर्ड, CRM ऑटोमेशन और समर्पित ग्रोथ टीम।",
            ),
            features = listOf(
                bt("Custom Android App + Web Portal", "कस्टम एंड्रॉइड ऐप + वेब पोर्टल"),
                bt("Admin & Customer Role Dashboards", "एडमिन एवं ग्राहक डैशबोर्ड"),
                bt("AI Workflows & Payment Gateway Ready", "AI वर्कफ्लो एवं पेमेंट गेटवे तैयार"),
                bt("Priority SLA & Quarterly Scaling Audit", "प्रायोरिटी सपोर्ट एवं ग्रोथ ऑडिट"),
            ),
        ),
    )

    val portfolioProjects: List<PortfolioProject> = listOf(
        PortfolioProject(
            id = "proj_1",
            division = BusinessDivision.AGENCY,
            clientLocation = bt("Bhabua, Kaimur", "भभुआ, कैमूर"),
            title = bt("Vindhya MedCare Clinic Portal & Booking", "विंध्य मेडकेयर क्लिनिक पोर्टल एवं बुकिंग"),
            categoryTag = bt("Web App + Local SEO", "वेब ऐप + लोकल SEO"),
            summary = bt(
                "Designed a bilingual appointment portal and local Google Search campaign that doubled monthly patient bookings.",
                "द्विभाषी अपॉइंटमेंट पोर्टल और लोकल SEO कैंपेन बनाया जिससे मासिक मरीज बुकिंग दोगुनी हो गई।",
            ),
            impactMetric = bt("+215% Monthly Calls", "+215% मासिक कॉल"),
            deliverables = listOf(
                bt("Bilingual Patient Website", "द्विभाषी क्लिनिक वेबसाइट"),
                bt("WhatsApp Slot Auto-Responder", "व्हाट्सएप स्लॉट ऑटो-रिस्पॉन्डर"),
                bt("Top-3 Google Maps Ranking", "गूगल मैप्स टॉप-3 रैंकिंग"),
            ),
            year = "2026",
        ),
        PortfolioProject(
            id = "proj_2",
            division = BusinessDivision.AGENCY,
            clientLocation = bt("Sasaram & Kaimur", "सासाराम एवं कैमूर"),
            title = bt("Sankalp Academy AI Admission Funnel", "संकल्प एकेडमी AI एडमिशन फनल"),
            categoryTag = bt("AI Bot + Meta Ads", "AI बॉट + मेटा विज्ञापन"),
            summary = bt(
                "Automated Hindi/English course enquiry triage and targeted district-wide Meta lead ads for coaching admissions.",
                "कोचिंग एडमिशन के लिए हिंदी/अंग्रेजी AI बॉट और जिले-स्तरीय मेटा विज्ञापन से लीड ऑटोमेशन।",
            ),
            impactMetric = bt("480+ Qualified Leads", "480+ योग्य छात्र लीड"),
            deliverables = listOf(
                bt("AI Course Guide Bot", "AI कोर्स गाइड बॉट"),
                bt("Landing Page & Enquiry CRM", "लैंडिंग पेज एवं पूछताछ सिस्टम"),
                bt("Hindi Video Ad Creatives", "हिंदी वीडियो विज्ञापन क्रिएटिव"),
            ),
            year = "2026",
        ),
        PortfolioProject(
            id = "proj_3",
            division = BusinessDivision.CAFE,
            clientLocation = bt("Patti, Kaimur (Bhabua)", "पट्टी, कैमूर (भभुआ)"),
            title = bt("Patti Digital Banking & e-Governance Drive", "पट्टी डिजिटल बैंकिंग एवं ई-गवर्नेंस अभियान"),
            categoryTag = bt("AEPS & RTPS Impact", "AEPS एवं RTPS सेवा"),
            summary = bt(
                "Facilitated transparent local banking access, Aadhaar cash withdrawals, and timely RTPS documentation for rural households.",
                "ग्रामीण परिवारों को पारदर्शी डिजिटल बैंकिंग, आधार निकासी और समय पर सरकारी प्रमाण-पत्र सहायता।",
            ),
            impactMetric = bt("3,500+ Citizens Assisted", "3,500+ नागरिकों को सहायता"),
            deliverables = listOf(
                bt("Zero-Error RTPS Certificate Filing", "त्रुटि-रहित RTPS प्रमाण-पत्र आवेदन"),
                bt("Instant AEPS & DMT Banking Desk", "त्वरित AEPS एवं मनी ट्रांसफर काउंटर"),
                bt("Student Scholarship Camp Support", "छात्रवृत्ति एवं परीक्षा फॉर्म सहायता"),
            ),
            year = "2025–26",
        ),
        PortfolioProject(
            id = "proj_4",
            division = BusinessDivision.AGENCY,
            clientLocation = bt("Mohania, Kaimur", "मोहनिया, कैमूर"),
            title = bt("Kaimur AgroMart E-Commerce Showcase", "कैमूर एग्रोमार्ट ई-कॉमर्स कैटलॉग"),
            categoryTag = bt("E-Commerce + Branding", "ई-कॉमर्स + ब्रांडिंग"),
            summary = bt(
                "Created a modern product catalog storefront with dealer enquiry workflows and clean packaging identity.",
                "आधुनिक उत्पाद कैटलॉग वेबसाइट, डीलर पूछताछ सिस्टम और आकर्षक पैकेजिंग ब्रांडिंग तैयार की।",
            ),
            impactMetric = bt("3.2x Dealer Enquiries", "3.2 गुना डीलर पूछताछ"),
            deliverables = listOf(
                bt("Mobile Catalog Web App", "मोबाइल कैटलॉग वेब ऐप"),
                bt("Complete Visual Brand Guide", "संपूर्ण ब्रांड आइडेंटिटी गाइड"),
                bt("Dealer WhatsApp Broadcast Kit", "डीलर व्हाट्सएप मार्केटिंग किट"),
            ),
            year = "2026",
        ),
    )

    val initialEnquiries: List<CustomerEnquiry> = listOf(
        CustomerEnquiry(
            id = "NDSS-ENQ-1042",
            division = BusinessDivision.CAFE,
            serviceName = "Bihar RTPS Certificates (Caste / Income / Residence)",
            customerName = "Ravi Shankar Verma",
            phone = "+91 98XXX-XX214",
            location = "Patti, Kaimur",
            budgetOrUrgency = "Urgent (2–3 Days)",
            message = "Need Income and Residence certificate for college scholarship renewal.",
            createdAtLabel = bt("Today, 10:15 AM", "आज, सुबह 10:15"),
            status = RequestStatus.IN_PROGRESS,
        ),
        CustomerEnquiry(
            id = "NDSS-ENQ-1041",
            division = BusinessDivision.AGENCY,
            serviceName = "Business Websites & Custom Web Portals",
            customerName = "Ananya Traders Pvt.",
            phone = "+91 94XXX-XX889",
            location = "Bhabua, Kaimur",
            budgetOrUrgency = "₹10,000 – ₹25,000",
            message = "Looking for a Hindi/English showroom website with Google Maps ranking.",
            createdAtLabel = bt("Yesterday, 4:40 PM", "कल, शाम 4:40"),
            status = RequestStatus.IN_REVIEW,
        ),
        CustomerEnquiry(
            id = "NDSS-ENQ-1039",
            division = BusinessDivision.CAFE,
            serviceName = "New PAN Card & Correction (NSDL / UTI)",
            customerName = "Sunita Devi",
            phone = "+91 91XXX-XX503",
            location = "Chainpur, Kaimur",
            budgetOrUrgency = "Standard",
            message = "Father name spelling correction in PAN card based on Aadhaar.",
            createdAtLabel = bt("2 days ago", "2 दिन पहले"),
            status = RequestStatus.COMPLETED,
        ),
        CustomerEnquiry(
            id = "NDSS-ENQ-1038",
            division = BusinessDivision.AGENCY,
            serviceName = "AI WhatsApp Lead Bots & Workflow Automation",
            customerName = "Apex Coaching Center",
            phone = "+91 88XXX-XX710",
            location = "Mohania, Kaimur",
            budgetOrUrgency = "₹14,999 / mo",
            message = "Want automated Hindi fee inquiry responses and student batch lead tracking.",
            createdAtLabel = bt("3 days ago", "3 दिन पहले"),
            status = RequestStatus.PENDING,
        ),
    )

    val initialCustomerOrders: List<CustomerOrderRecord> = listOf(
        CustomerOrderRecord(
            referenceId = "CAFE-2026-884",
            division = BusinessDivision.CAFE,
            serviceTitle = bt("Bihar Income & Domicile RTPS Combo", "बिहार आय एवं निवास प्रमाण-पत्र कॉम्बो"),
            updatedLabel = bt("Updated 2 hrs ago • Patti Desk", "2 घंटे पहले अपडेट • पट्टी डेस्क"),
            feeSummary = bt("₹120 Paid (Counter Receipt)", "₹120 भुगतान (काउंटर रसीद)"),
            status = RequestStatus.IN_PROGRESS,
            nextActionNote = bt(
                "Acknowledgment generated; circle officer digital signature expected in 4 days.",
                "पावती रसीद तैयार है; अंचल अधिकारी डिजिटल हस्ताक्षर 4 दिनों में संभावित।",
            ),
        ),
        CustomerOrderRecord(
            referenceId = "AGCY-2026-312",
            division = BusinessDivision.AGENCY,
            serviceTitle = bt("Local Launchpad Bilingual Website", "लोकल लॉन्चपैड द्विभाषी वेबसाइट"),
            updatedLabel = bt("Updated yesterday • Agency Team", "कल अपडेट • एजेंसी टीम"),
            feeSummary = bt("₹9,999 Milestone Plan", "₹9,999 माइलस्टोन प्लान"),
            status = RequestStatus.IN_REVIEW,
            nextActionNote = bt(
                "Homepage & service catalog prototype ready for client review.",
                "होमपेज और सेवा कैटलॉग प्रोटोटाइप समीक्षा के लिए तैयार है।",
            ),
        ),
        CustomerOrderRecord(
            referenceId = "CAFE-2026-841",
            division = BusinessDivision.CAFE,
            serviceTitle = bt("PAN Card Name Correction (NSDL)", "पैन कार्ड नाम सुधार (NSDL)"),
            updatedLabel = bt("Completed 4 days ago", "4 दिन पहले पूर्ण"),
            feeSummary = bt("₹180 Paid", "₹180 भुगतान पूर्ण"),
            status = RequestStatus.COMPLETED,
            nextActionNote = bt(
                "e-PAN delivered via email; laminated copy ready at Patti, Kaimur counter.",
                "ई-पैन ईमेल पर प्राप्त; लैमिनेटेड कॉपी पट्टी, कैमूर केंद्र पर तैयार है।",
            ),
        ),
    )

    val faqs: List<FaqItem> = listOf(
        FaqItem(
            id = "faq_1",
            division = BusinessDivision.CAFE,
            question = bt(
                "Where is NDSS CAFE located and what are the opening hours?",
                "NDSS कैफे कहाँ स्थित है और खुलने का समय क्या है?",
            ),
            answer = bt(
                "NDSS CAFE is located at Main Road, Patti, Kaimur (Bhabua), Bihar – 821101. Open Monday to Saturday, 9:00 AM to 7:00 PM (Sunday 10:00 AM to 2:00 PM for urgent forms).",
                "NDSS कैफे मेन रोड, पट्टी, कैमूर (भभुआ), बिहार – 821101 पर स्थित है। सोमवार से शनिवार सुबह 9:00 से शाम 7:00 बजे तक खुला रहता है।",
            ),
        ),
        FaqItem(
            id = "faq_2",
            division = BusinessDivision.CAFE,
            question = bt(
                "What documents are needed for PAN Card or Bihar RTPS certificates?",
                "पैन कार्ड या बिहार RTPS प्रमाण-पत्र के लिए कौन से दस्तावेज चाहिए?",
            ),
            answer = bt(
                "Bring your original Aadhaar Card, 2 passport-size photos, and an active mobile number. For Caste/Income/Residence certificates, we also assist with the Bihar self-declaration form at the counter.",
                "अपना मूल आधार कार्ड, 2 पासपोर्ट फोटो और सक्रिय मोबाइल नंबर साथ लाएं। जाति/आय/निवास के लिए स्व-घोषणा पत्र केंद्र पर ही तैयार कर दिया जाता है।",
            ),
        ),
        FaqItem(
            id = "faq_3",
            division = BusinessDivision.AGENCY,
            question = bt(
                "Can NDSS Digital Growth Agency work with clients outside Kaimur?",
                "क्या NDSS डिजिटल ग्रोथ एजेंसी कैमूर के बाहर के व्यवसायों के साथ काम करती है?",
            ),
            answer = bt(
                "Yes! While our headquarters is in Patti, Kaimur (Bhabua), our Growth Agency serves businesses across Bihar and all of India remotely via video discovery calls, WhatsApp updates, and milestone portals.",
                "हाँ! हमारा मुख्यालय पट्टी, कैमूर में है, लेकिन हमारी ग्रोथ एजेंसी पूरे बिहार और भारत के व्यवसायों को ऑनलाइन मीटिंग व डिजिटल पोर्टल के माध्यम से सेवाएं देती है।",
            ),
        ),
        FaqItem(
            id = "faq_4",
            division = null,
            question = bt(
                "Is this app currently connected to a live database or payment gateway?",
                "क्या यह ऐप अभी लाइव डेटाबेस या पेमेंट गेटवे से जुड़ा है?",
            ),
            answer = bt(
                "No. This release is the complete frontend & interactive preview using local static and mock state only. All data contracts are modularly structured for future Firestore, Supabase, or REST API integration.",
                "नहीं। यह संस्करण अभी लोकल स्टैटिक और मॉक डेटा के साथ संपूर्ण फ्रंटएंड प्रिव्यू है। भविष्य में डेटाबेस और पेमेंट इंटीग्रेशन के लिए आर्किटेक्चर पूरी तरह तैयार है।",
            ),
        ),
    )

    val backendReadinessModules: List<BackendReadinessModule> = listOf(
        BackendReadinessModule(
            moduleName = bt("Enquiry & Lead Pipeline", "पूछताछ एवं लीड पाइपलाइन"),
            interfaceContract = "EcosystemRepository.submitEnquiry()",
            currentProvider = bt("Local In-Memory State (Demo)", "लोकल इन-मेमोरी स्टेट (डेमो)"),
            futureTarget = "Firestore / Supabase PostgreSQL + Webhook Alerts",
        ),
        BackendReadinessModule(
            moduleName = bt("Customer Order & Document Tracker", "ग्राहक ऑर्डर एवं डॉक्यूमेंट ट्रैकर"),
            interfaceContract = "EcosystemRepository.observeOrders()",
            currentProvider = bt("Static Mock Dataset", "स्टैटिक मॉक डेटासेट"),
            futureTarget = "Authenticated User Collection + Cloud Storage",
        ),
        BackendReadinessModule(
            moduleName = bt("AI Assistant Engine", "AI सहायक इंजन"),
            interfaceContract = "EcosystemRepository.generateAssistantReply()",
            currentProvider = bt("Local Bilingual Rule Engine", "लोकल द्विभाषी नियम इंजन"),
            futureTarget = "Firebase AI Logic (Gemini) / Server RAG Endpoint",
        ),
        BackendReadinessModule(
            moduleName = bt("Admin RBAC & Analytics", "एडमिन भूमिका एवं एनालिटिक्स"),
            interfaceContract = "EcosystemRepository.updateEnquiryStatus()",
            currentProvider = bt("Local Admin Preview State", "लोकल एडमिन प्रिव्यू स्टेट"),
            futureTarget = "OAuth / Role-Based Claims + Audit Trail API",
        ),
    )
}
