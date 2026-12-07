package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.ui.components.SectionHeader
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.theme.LocalNdssBrand

@Composable
fun PrivacyPolicyScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val sections = listOf(
        tr(language, "1. Local Frontend Preview Status", "1. लोकल फ्रंटएंड प्रिव्यू स्थिति") to tr(
            language,
            "This current release of NDSS Digital Ecosystem operates strictly in frontend preview mode using local static and in-memory session data. No personal information entered into demo forms is transmitted to an external server or stored in a cloud database.",
            "NDSS डिजिटल इकोसिस्टम का यह वर्तमान संस्करण केवल लोकल स्टैटिक और सेशन डेटा पर आधारित फ्रंटएंड प्रिव्यू है। डेमो फॉर्म में दर्ज कोई भी जानकारी किसी बाहरी सर्वर या क्लाउड डेटाबेस पर नहीं भेजी जाती।",
        ),
        tr(language, "2. Future Information Collection", "2. भविष्य में डेटा संग्रहण नीति") to tr(
            language,
            "When backend services are enabled in future releases, NDSS Digital Ecosystem (Patti, Kaimur, Bihar) will collect only the minimum information required to process NDSS CAFE citizen service enquiries or NDSS Digital Growth Agency project proposals (such as name, contact number, service choice, and voluntary project brief).",
            "भविष्य में बैकएंड सेवाएं जुड़ने पर NDSS डिजिटल इकोसिस्टम (पट्टी, कैमूर, बिहार) केवल आवश्यक विवरण (नाम, संपर्क नंबर, सेवा चयन) ही एकत्र करेगा ताकि आपकी पूछताछ और सेवा आवेदन पूर्ण किए जा सकें।",
        ),
        tr(language, "3. Citizen Document Safety (NDSS CAFE)", "3. नागरिक दस्तावेज सुरक्षा (NDSS कैफे)") to tr(
            language,
            "Biometric AEPS verification and government RTPS/PAN submissions are performed strictly in the citizen's presence at our Patti, Kaimur desk via authorized portals. NDSS CAFE never stores Aadhaar biometric data or customer bank PINs.",
            "बायोमेट्रिक AEPS सत्यापन और सरकारी RTPS/पैन आवेदन पट्टी, कैमूर केंद्र पर नागरिक की उपस्थिति में अधिकृत पोर्टल द्वारा ही किए जाते हैं। NDSS कैफे कभी भी आधार बायोमेट्रिक या बैंक पिन सेव नहीं करता।",
        ),
        tr(language, "4. Contact for Privacy Requests", "4. गोपनीयता संबंधी संपर्क") to tr(
            language,
            "For any privacy or data deletion queries once live backend services launch, reach us at Main Road, Patti, Kaimur (Bhabua), Bihar – 821101 or via our Contact & Support portal.",
            "किसी भी गोपनीयता या डेटा हटाने के अनुरोध के लिए मेन रोड, पट्टी, कैमूर (भभुआ), बिहार – 821101 अथवा संपर्क एवं सहायता पोर्टल पर संपर्क करें।",
        ),
    )

    LegalDocumentScaffold(
        eyebrow = tr(language, "Legal & Compliance", "कानूनी एवं अनुपालन"),
        title = tr(language, "Privacy Policy", "गोपनीयता नीति"),
        effectiveLine = tr(
            language,
            "Effective Date: 2026 • Applies to NDSS CAFE & NDSS Digital Growth Agency",
            "प्रभावी तिथि: 2026 • NDSS कैफे एवं NDSS डिजिटल ग्रोथ एजेंसी दोनों पर लागू",
        ),
        accentColor = brand.cafePrimary,
        sections = sections,
        modifier = modifier,
    )
}

@Composable
fun TermsConditionsScreen(
    language: AppLanguage,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    val sections = listOf(
        tr(language, "1. Unified Platform & Separate Divisions", "1. एकीकृत प्लेटफॉर्म एवं पृथक प्रभाग") to tr(
            language,
            "NDSS Digital Ecosystem operates two distinct service divisions from Patti, Kaimur (Bhabua), Bihar: (a) NDSS CAFE for local digital, banking facilitation, and online government form assistance; and (b) NDSS Digital Growth Agency for websites, mobile apps, SEO, ads, and AI automation.",
            "NDSS डिजिटल इकोसिस्टम पट्टी, कैमूर (भभुआ), बिहार से दो पृथक प्रभाग संचालित करता है: (क) NDSS कैफे — डिजिटल बैंकिंग व सरकारी फॉर्म सहायता; तथा (ख) NDSS डिजिटल ग्रोथ एजेंसी — वेबसाइट, ऐप, SEO, विज्ञापन एवं AI ऑटोमेशन।",
        ),
        tr(language, "2. NDSS CAFE Facilitation Terms", "2. NDSS कैफे सेवा शर्तें") to tr(
            language,
            "NDSS CAFE acts as an authorized local assistance center for online form submission and banking facilitation. Final approval timelines for Bihar RTPS certificates, PAN cards, or examination portals are governed solely by the respective government authority or bank.",
            "NDSS कैफे ऑनलाइन फॉर्म व बैंकिंग सहायता केंद्र के रूप में कार्य करता है। बिहार RTPS प्रमाण-पत्र, पैन कार्ड या परीक्षा पोर्टल की अंतिम स्वीकृति एवं समय-सीमा संबंधित सरकारी विभाग या बैंक के अधीन होती है।",
        ),
        tr(language, "3. Digital Growth Agency Project Terms", "3. डिजिटल ग्रोथ एजेंसी प्रोजेक्ट शर्तें") to tr(
            language,
            "Agency packages shown in this app provide transparent indicative pricing. Final project deliverables, milestone schedules, third-party ad budgets, and intellectual property ownership are formalized in a written client proposal prior to project kickoff.",
            "ऐप में प्रदर्शित एजेंसी पैकेज पारदर्शी अनुमानित मूल्य हैं। अंतिम कार्यक्षेत्र, समय-सीमा, विज्ञापन बजट और स्वामित्व शर्तें प्रोजेक्ट शुरू होने से पहले लिखित प्रस्ताव में तय की जाती हैं।",
        ),
        tr(language, "4. Jurisdiction", "4. न्यायक्षेत्र") to tr(
            language,
            "These terms are governed by the laws of India, with primary business operations registered in Kaimur (Bhabua), Bihar.",
            "ये शर्तें भारत के कानूनों द्वारा शासित हैं और मुख्य व्यावसायिक संचालन कैमूर (भभुआ), बिहार से संबंधित है।",
        ),
    )

    LegalDocumentScaffold(
        eyebrow = tr(language, "Service Agreement", "सेवा अनुबंध"),
        title = tr(language, "Terms & Conditions", "नियम एवं शर्तें"),
        effectiveLine = tr(
            language,
            "Last Updated: 2026 • NDSS Digital Ecosystem, Patti, Kaimur (Bhabua), Bihar",
            "अंतिम अपडेट: 2026 • NDSS डिजिटल इकोसिस्टम, पट्टी, कैमूर (भभुआ), बिहार",
        ),
        accentColor = brand.agencyPrimary,
        sections = sections,
        modifier = modifier,
    )
}

@Composable
private fun LegalDocumentScaffold(
    eyebrow: String,
    title: String,
    effectiveLine: String,
    accentColor: androidx.compose.ui.graphics.Color,
    sections: List<Pair<String, String>>,
    modifier: Modifier = Modifier,
) {
    val brand = LocalNdssBrand.current
    Box(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        LazyColumn(
            modifier = Modifier.widthIn(max = 860.dp).fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item(key = "legal_head") {
                SectionHeader(eyebrow = eyebrow, title = title, accentColor = accentColor)
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = effectiveLine,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }

            sections.forEachIndexed { idx, (heading, body) ->
                item(key = "legal_sec_$idx") {
                    Card(
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, brand.subtleBorder),
                        modifier = Modifier.fillMaxWidth(),
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp),
                        ) {
                            Text(
                                text = heading,
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                            )
                            Text(
                                text = body,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}
