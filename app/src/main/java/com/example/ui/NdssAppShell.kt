package com.example.ui

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.DarkMode
import androidx.compose.material.icons.rounded.LightMode
import androidx.compose.material.icons.rounded.Menu
import androidx.compose.material.icons.rounded.Translate
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.R
import com.example.data.model.BusinessDivision
import com.example.ui.components.EmblemVariant
import com.example.ui.components.NdssBrandEmblem
import com.example.ui.components.NdssGoldDivider
import com.example.ui.i18n.AppLanguage
import com.example.ui.i18n.tr
import com.example.ui.navigation.AllDrawerDestinations
import com.example.ui.navigation.NdssRoutes
import com.example.ui.navigation.PrimaryNavDestinations
import com.example.ui.screens.AdminDashboardScreen
import com.example.ui.screens.AgencyPortalScreen
import com.example.ui.screens.AiAssistantScreen
import com.example.ui.screens.CafePortalScreen
import com.example.ui.screens.ContactSupportScreen
import com.example.ui.screens.CustomerDashboardScreen
import com.example.ui.screens.EnquiryScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.PortfolioScreen
import com.example.ui.screens.PrivacyPolicyScreen
import com.example.ui.screens.ServicesPricingScreen
import com.example.ui.screens.TermsConditionsScreen
import com.example.ui.theme.LocalNdssBrand
import com.example.ui.theme.NdssGold400
import com.example.ui.theme.NdssGradients
import com.example.ui.theme.NdssMotion
import com.example.ui.theme.NdssPureWhite
import com.example.viewmodel.NdssViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NdssAppShell(
    viewModel: NdssViewModel,
    modifier: Modifier = Modifier,
) {
    val language by viewModel.language.collectAsStateWithLifecycle()
    val isDarkTheme by viewModel.isDarkTheme.collectAsStateWithLifecycle()
    val enquiries by viewModel.enquiries.collectAsStateWithLifecycle()
    val customerOrders by viewModel.customerOrders.collectAsStateWithLifecycle()
    val enquiryDraft by viewModel.enquiryDraft.collectAsStateWithLifecycle()
    val lastSubmitted by viewModel.lastSubmittedEnquiry.collectAsStateWithLifecycle()
    val chatMessages by viewModel.chatMessages.collectAsStateWithLifecycle()

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: NdssRoutes.HOME

    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()
    val brand = LocalNdssBrand.current

    fun navigateTo(route: String) {
        if (route == currentRoute) return
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun startEnquiry(division: BusinessDivision, serviceName: String) {
        viewModel.prepareEnquiry(division, serviceName)
        navigateTo(NdssRoutes.ENQUIRY)
    }

    val currentSpec = AllDrawerDestinations.find { it.route == currentRoute }
    val activeEmblemVariant = when (currentRoute) {
        NdssRoutes.CAFE_PORTAL -> EmblemVariant.CAFE
        NdssRoutes.AGENCY_PORTAL -> EmblemVariant.AGENCY
        else -> EmblemVariant.PARENT
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet(
                drawerContainerColor = MaterialTheme.colorScheme.surface,
                modifier = Modifier.width(310.dp),
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxHeight()
                        .verticalScroll(rememberScrollState())
                        .padding(vertical = 12.dp),
                ) {
                    // Executive Navy + Gold Brand Lockup Header
                    Surface(
                        color = brand.heroDarkSurface,
                        shape = MaterialTheme.shapes.large,
                        border = BorderStroke(1.dp, NdssGold400.copy(alpha = 0.4f)),
                        modifier = Modifier.fillMaxWidth().padding(horizontal = 14.dp, vertical = 6.dp),
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(NdssGradients.navyExecutiveGradient)
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp),
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(10.dp),
                            ) {
                                NdssBrandEmblem(variant = EmblemVariant.PARENT, size = 40.dp)
                                Column {
                                    Text(
                                        text = tr(language, "NDSS DIGITAL", "NDSS डिजिटल"),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = NdssPureWhite,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Text(
                                        text = tr(language, "ECOSYSTEM", "इकोसिस्टम"),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = NdssGold400,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                            }
                            NdssGoldDivider()
                            Text(
                                text = tr(
                                    language,
                                    "Patti, Kaimur (Bhabua), Bihar",
                                    "पट्टी, कैमूर (भभुआ), बिहार",
                                ),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFFBFD4FF),
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    val groups = listOf(
                        "CORE" to tr(language, "Public Platform", "मुख्य प्लेटफॉर्म"),
                        "DIVISIONS" to tr(language, "Business Divisions", "व्यावसायिक प्रभाग"),
                        "PORTALS" to tr(language, "Portals & Dashboards", "पोर्टल एवं डैशबोर्ड"),
                        "INFO" to tr(language, "Support", "सहायता"),
                        "LEGAL" to tr(language, "Legal", "कानूनी जानकारी"),
                    )

                    groups.forEach { (groupKey, groupTitle) ->
                        val items = AllDrawerDestinations.filter { it.sectionGroup == groupKey }
                        if (items.isNotEmpty()) {
                            Text(
                                text = groupTitle.uppercase(),
                                style = MaterialTheme.typography.labelSmall,
                                color = brand.goldAccent,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(start = 24.dp, top = 12.dp, bottom = 4.dp),
                            )
                            items.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationDrawerItem(
                                    label = {
                                        Text(
                                            text = dest.label.resolve(language),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    },
                                    selected = selected,
                                    onClick = {
                                        scope.launch { drawerState.close() }
                                        navigateTo(dest.route)
                                    },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = null,
                                        )
                                    },
                                    colors = NavigationDrawerItemDefaults.colors(
                                        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
                                        selectedIconColor = brand.royalPrimary,
                                        selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                    ),
                                    modifier = Modifier
                                        .padding(NavigationDrawerItemDefaults.ItemPadding)
                                        .testTag("drawer_item_${dest.route}"),
                                )
                            }
                        }
                    }
                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp))
                    Text(
                        text = tr(
                            language,
                            "12-Module Platform • Local Preview",
                            "12-मॉड्यूल प्लेटफॉर्म • लोकल प्रिव्यू",
                        ),
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(horizontal = 20.dp, vertical = 6.dp),
                    )
                }
            }
        },
        modifier = modifier,
    ) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 720.dp

            Scaffold(
                contentWindowInsets = WindowInsets.safeDrawing,
                snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                topBar = {
                    Column {
                        TopAppBar(
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.surface,
                                titleContentColor = MaterialTheme.colorScheme.onSurface,
                            ),
                            navigationIcon = {
                                IconButton(
                                    onClick = { scope.launch { drawerState.open() } },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("open_drawer_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Menu,
                                        contentDescription = stringResource(R.string.cd_open_menu),
                                    )
                                }
                            },
                            title = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                ) {
                                    NdssBrandEmblem(variant = activeEmblemVariant, size = 32.dp)
                                    Column {
                                        Text(
                                            text = currentSpec?.label?.resolve(language) ?: "NDSS Digital",
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                        Text(
                                            text = tr(language, "NDSS DIGITAL ECOSYSTEM", "NDSS डिजिटल इकोसिस्टम"),
                                            style = MaterialTheme.typography.labelSmall,
                                            color = brand.goldAccent,
                                            fontWeight = FontWeight.SemiBold,
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis,
                                        )
                                    }
                                }
                            },
                            actions = {
                                Surface(
                                    onClick = { viewModel.toggleLanguage() },
                                    shape = RoundedCornerShape(999.dp),
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    border = BorderStroke(1.dp, brand.royalPrimary.copy(alpha = 0.35f)),
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("language_switcher_button"),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(5.dp),
                                    ) {
                                        Icon(
                                            imageVector = Icons.Rounded.Translate,
                                            contentDescription = stringResource(R.string.cd_language_switch),
                                            tint = brand.royalPrimary,
                                            modifier = Modifier.size(16.dp),
                                        )
                                        Text(
                                            text = if (language == AppLanguage.ENGLISH) "हिन्दी" else "EN",
                                            style = MaterialTheme.typography.labelMedium,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                                            fontWeight = FontWeight.Bold,
                                        )
                                    }
                                }

                                IconButton(
                                    onClick = { viewModel.toggleDarkTheme() },
                                    modifier = Modifier
                                        .minimumInteractiveComponentSize()
                                        .testTag("theme_toggle_button"),
                                ) {
                                    Icon(
                                        imageVector = if (isDarkTheme) Icons.Rounded.LightMode else Icons.Rounded.DarkMode,
                                        contentDescription = tr(language, "Toggle dark theme", "डार्क थीम बदलें"),
                                        tint = brand.goldAccent,
                                    )
                                }
                            },
                        )
                        NdssGoldDivider()
                    }
                },
                bottomBar = {
                    if (!useNavRail) {
                        Column {
                            HorizontalDivider(color = brand.subtleBorder)
                            NavigationBar(
                                containerColor = MaterialTheme.colorScheme.surface,
                                tonalElevation = 0.dp,
                            ) {
                                PrimaryNavDestinations.forEach { dest ->
                                    val selected = currentRoute == dest.route
                                    NavigationBarItem(
                                        selected = selected,
                                        onClick = { navigateTo(dest.route) },
                                        icon = {
                                            Icon(
                                                imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                                contentDescription = dest.label.resolve(language),
                                            )
                                        },
                                        label = {
                                            Text(
                                                text = dest.shortLabel.resolve(language),
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis,
                                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                            )
                                        },
                                        colors = NavigationBarItemDefaults.colors(
                                            selectedIconColor = brand.royalPrimary,
                                            selectedTextColor = brand.royalPrimary,
                                            indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                        ),
                                        modifier = Modifier.testTag("bottom_nav_${dest.route}"),
                                    )
                                }
                            }
                        }
                    }
                },
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                ) {
                    if (useNavRail) {
                        NavigationRail(containerColor = MaterialTheme.colorScheme.surface) {
                            Spacer(modifier = Modifier.height(8.dp))
                            PrimaryNavDestinations.forEach { dest ->
                                val selected = currentRoute == dest.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateTo(dest.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                            contentDescription = dest.label.resolve(language),
                                        )
                                    },
                                    label = { Text(dest.shortLabel.resolve(language)) },
                                    colors = NavigationRailItemDefaults.colors(
                                        selectedIconColor = brand.royalPrimary,
                                        selectedTextColor = brand.royalPrimary,
                                        indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                                    ),
                                    modifier = Modifier.testTag("rail_nav_${dest.route}"),
                                )
                            }
                        }
                    }

                    Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                        NavHost(
                            navController = navController,
                            startDestination = NdssRoutes.HOME,
                            enterTransition = {
                                fadeIn(
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs,
                                        easing = FastOutSlowInEasing,
                                    ),
                                ) + slideInHorizontally(
                                    initialOffsetX = { it / 16 },
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs,
                                        easing = FastOutSlowInEasing,
                                    ),
                                )
                            },
                            exitTransition = {
                                fadeOut(
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs - 60,
                                        easing = FastOutSlowInEasing,
                                    ),
                                )
                            },
                            popEnterTransition = {
                                fadeIn(
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs,
                                        easing = FastOutSlowInEasing,
                                    ),
                                ) + slideInHorizontally(
                                    initialOffsetX = { -it / 16 },
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs,
                                        easing = FastOutSlowInEasing,
                                    ),
                                )
                            },
                            popExitTransition = {
                                fadeOut(
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs - 60,
                                        easing = FastOutSlowInEasing,
                                    ),
                                ) + slideOutHorizontally(
                                    targetOffsetX = { it / 16 },
                                    animationSpec = tween(
                                        durationMillis = NdssMotion.pageTransitionMs - 60,
                                        easing = FastOutSlowInEasing,
                                    ),
                                )
                            },
                            modifier = Modifier.fillMaxSize(),
                        ) {
                            composable(NdssRoutes.HOME) {
                                HomeScreen(
                                    language = language,
                                    featuredServices = viewModel.services.filter { it.isPopular },
                                    totalEnquiries = enquiries.size,
                                    onNavigate = ::navigateTo,
                                    onStartEnquiry = ::startEnquiry,
                                )
                            }
                            composable(NdssRoutes.CAFE_PORTAL) {
                                CafePortalScreen(
                                    language = language,
                                    cafeServices = viewModel.services.filter { it.division == BusinessDivision.CAFE },
                                    onEnquireService = ::startEnquiry,
                                )
                            }
                            composable(NdssRoutes.AGENCY_PORTAL) {
                                AgencyPortalScreen(
                                    language = language,
                                    agencyServices = viewModel.services.filter { it.division == BusinessDivision.AGENCY },
                                    onRequestProposal = ::startEnquiry,
                                )
                            }
                            composable(NdssRoutes.SERVICES_PRICING) {
                                ServicesPricingScreen(
                                    language = language,
                                    packages = viewModel.pricingPackages,
                                    services = viewModel.services,
                                    onSelectPlan = ::startEnquiry,
                                )
                            }
                            composable(NdssRoutes.PORTFOLIO) {
                                PortfolioScreen(
                                    language = language,
                                    projects = viewModel.portfolioProjects,
                                    onStartSimilarProject = ::startEnquiry,
                                )
                            }
                            composable(NdssRoutes.ENQUIRY) {
                                EnquiryScreen(
                                    language = language,
                                    draft = enquiryDraft,
                                    services = viewModel.services,
                                    lastSubmitted = lastSubmitted,
                                    onSubmitEnquiry = { div, svc, name, phone, loc, budget, msg ->
                                        viewModel.submitEnquiry(div, svc, name, phone, loc, budget, msg)
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                tr(
                                                    language,
                                                    "Enquiry saved in local preview session.",
                                                    "पूछताछ लोकल प्रिव्यू सेशन में सुरक्षित हो गई।",
                                                ),
                                            )
                                        }
                                    },
                                    onResetSubmitted = viewModel::clearLastSubmittedEnquiry,
                                    onNavigate = ::navigateTo,
                                )
                            }
                            composable(NdssRoutes.CUSTOMER_DASHBOARD) {
                                CustomerDashboardScreen(
                                    language = language,
                                    orders = customerOrders,
                                    onStartEnquiry = ::startEnquiry,
                                    onNavigate = ::navigateTo,
                                )
                            }
                            composable(NdssRoutes.ADMIN_DASHBOARD) {
                                AdminDashboardScreen(
                                    language = language,
                                    enquiries = enquiries,
                                    backendModules = viewModel.backendReadiness,
                                    onUpdateStatus = { id, status ->
                                        viewModel.updateEnquiryStatus(id, status)
                                        scope.launch {
                                            snackbarHostState.showSnackbar(
                                                tr(
                                                    language,
                                                    "Updated $id to ${status.label.en}",
                                                    "$id का स्टेटस अपडेट: ${status.label.hi}",
                                                ),
                                            )
                                        }
                                    },
                                )
                            }
                            composable(NdssRoutes.AI_ASSISTANT) {
                                AiAssistantScreen(
                                    language = language,
                                    messages = chatMessages,
                                    onSendPrompt = viewModel::sendAssistantPrompt,
                                    onResetChat = viewModel::resetChat,
                                    onNavigate = ::navigateTo,
                                )
                            }
                            composable(NdssRoutes.CONTACT_SUPPORT) {
                                ContactSupportScreen(
                                    language = language,
                                    faqs = viewModel.faqs,
                                    onStartEnquiry = ::startEnquiry,
                                    onNavigate = ::navigateTo,
                                    onShowToastMessage = { msg ->
                                        scope.launch { snackbarHostState.showSnackbar(msg) }
                                    },
                                )
                            }
                            composable(NdssRoutes.PRIVACY_POLICY) {
                                PrivacyPolicyScreen(language = language)
                            }
                            composable(NdssRoutes.TERMS_CONDITIONS) {
                                TermsConditionsScreen(language = language)
                            }
                        }
                    }
                }
            }
        }
    }
}
