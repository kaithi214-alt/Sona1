package com.example.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AccountBalance
import androidx.compose.material.icons.outlined.AdminPanelSettings
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.ContactSupport
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Gavel
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.LocalOffer
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.outlined.Policy
import androidx.compose.material.icons.outlined.RocketLaunch
import androidx.compose.material.icons.outlined.WorkOutline
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AdminPanelSettings
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.ContactSupport
import androidx.compose.material.icons.rounded.Dashboard
import androidx.compose.material.icons.rounded.Gavel
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.LocalOffer
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material.icons.rounded.Policy
import androidx.compose.material.icons.rounded.RocketLaunch
import androidx.compose.material.icons.rounded.Work
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.i18n.BilingualText
import com.example.ui.i18n.bt

object NdssRoutes {
    const val HOME = "home"
    const val CAFE_PORTAL = "cafe_portal"
    const val AGENCY_PORTAL = "agency_portal"
    const val SERVICES_PRICING = "services_pricing"
    const val PORTFOLIO = "portfolio"
    const val ENQUIRY = "enquiry"
    const val CUSTOMER_DASHBOARD = "customer_dashboard"
    const val ADMIN_DASHBOARD = "admin_dashboard"
    const val AI_ASSISTANT = "ai_assistant"
    const val CONTACT_SUPPORT = "contact_support"
    const val PRIVACY_POLICY = "privacy_policy"
    const val TERMS_CONDITIONS = "terms_conditions"
}

data class NavItemSpec(
    val route: String,
    val label: BilingualText,
    val shortLabel: BilingualText,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val sectionGroup: String,
)

val PrimaryNavDestinations = listOf(
    NavItemSpec(
        route = NdssRoutes.HOME,
        label = bt("Public Website", "मुख्य पोर्टल"),
        shortLabel = bt("Home", "होम"),
        selectedIcon = Icons.Rounded.Home,
        unselectedIcon = Icons.Outlined.Home,
        sectionGroup = "CORE",
    ),
    NavItemSpec(
        route = NdssRoutes.CAFE_PORTAL,
        label = bt("NDSS CAFE Portal", "NDSS कैफे पोर्टल"),
        shortLabel = bt("CAFE", "कैफे"),
        selectedIcon = Icons.Rounded.AccountBalance,
        unselectedIcon = Icons.Outlined.AccountBalance,
        sectionGroup = "DIVISIONS",
    ),
    NavItemSpec(
        route = NdssRoutes.AGENCY_PORTAL,
        label = bt("Growth Agency", "ग्रोथ एजेंसी"),
        shortLabel = bt("Agency", "एजेंसी"),
        selectedIcon = Icons.Rounded.RocketLaunch,
        unselectedIcon = Icons.Outlined.RocketLaunch,
        sectionGroup = "DIVISIONS",
    ),
    NavItemSpec(
        route = NdssRoutes.SERVICES_PRICING,
        label = bt("Services & Pricing", "सेवाएं एवं शुल्क"),
        shortLabel = bt("Pricing", "शुल्क"),
        selectedIcon = Icons.Rounded.LocalOffer,
        unselectedIcon = Icons.Outlined.LocalOffer,
        sectionGroup = "CORE",
    ),
    NavItemSpec(
        route = NdssRoutes.AI_ASSISTANT,
        label = bt("AI Assistant", "AI सहायक"),
        shortLabel = bt("AI Guide", "सहायक"),
        selectedIcon = Icons.Rounded.AutoAwesome,
        unselectedIcon = Icons.Outlined.AutoAwesome,
        sectionGroup = "PORTALS",
    ),
)

val AllDrawerDestinations = listOf(
    PrimaryNavDestinations[0],
    PrimaryNavDestinations[1],
    PrimaryNavDestinations[2],
    PrimaryNavDestinations[3],
    NavItemSpec(
        route = NdssRoutes.PORTFOLIO,
        label = bt("Portfolio & Projects", "पोर्टफोलियो एवं प्रोजेक्ट्स"),
        shortLabel = bt("Portfolio", "प्रोजेक्ट्स"),
        selectedIcon = Icons.Rounded.Work,
        unselectedIcon = Icons.Outlined.WorkOutline,
        sectionGroup = "CORE",
    ),
    NavItemSpec(
        route = NdssRoutes.ENQUIRY,
        label = bt("Customer Enquiry", "ग्राहक पूछताछ"),
        shortLabel = bt("Enquiry", "पूछताछ"),
        selectedIcon = Icons.Rounded.Mail,
        unselectedIcon = Icons.Outlined.MailOutline,
        sectionGroup = "PORTALS",
    ),
    NavItemSpec(
        route = NdssRoutes.CUSTOMER_DASHBOARD,
        label = bt("Customer Dashboard", "ग्राहक डैशबोर्ड"),
        shortLabel = bt("Customer", "ग्राहक"),
        selectedIcon = Icons.Rounded.Dashboard,
        unselectedIcon = Icons.Outlined.Dashboard,
        sectionGroup = "PORTALS",
    ),
    NavItemSpec(
        route = NdssRoutes.ADMIN_DASHBOARD,
        label = bt("Admin Dashboard", "एडमिन डैशबोर्ड"),
        shortLabel = bt("Admin", "एडमिन"),
        selectedIcon = Icons.Rounded.AdminPanelSettings,
        unselectedIcon = Icons.Outlined.AdminPanelSettings,
        sectionGroup = "PORTALS",
    ),
    PrimaryNavDestinations[4],
    NavItemSpec(
        route = NdssRoutes.CONTACT_SUPPORT,
        label = bt("Contact & Support", "संपर्क एवं सहायता"),
        shortLabel = bt("Contact", "संपर्क"),
        selectedIcon = Icons.Rounded.ContactSupport,
        unselectedIcon = Icons.Outlined.ContactSupport,
        sectionGroup = "INFO",
    ),
    NavItemSpec(
        route = NdssRoutes.PRIVACY_POLICY,
        label = bt("Privacy Policy", "गोपनीयता नीति"),
        shortLabel = bt("Privacy", "गोपनीयता"),
        selectedIcon = Icons.Rounded.Policy,
        unselectedIcon = Icons.Outlined.Policy,
        sectionGroup = "LEGAL",
    ),
    NavItemSpec(
        route = NdssRoutes.TERMS_CONDITIONS,
        label = bt("Terms & Conditions", "नियम एवं शर्तें"),
        shortLabel = bt("Terms", "शर्तें"),
        selectedIcon = Icons.Rounded.Gavel,
        unselectedIcon = Icons.Outlined.Gavel,
        sectionGroup = "LEGAL",
    ),
)
