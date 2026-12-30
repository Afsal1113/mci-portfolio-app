package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.DesignServices
import androidx.compose.material.icons.outlined.GridView
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MailOutline
import androidx.compose.material.icons.rounded.Description
import androidx.compose.material.icons.rounded.DesignServices
import androidx.compose.material.icons.rounded.GridView
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Mail
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppDestination
import com.example.data.PortfolioCategory
import com.example.ui.components.MciHeaderBar
import com.example.ui.components.QuickNavMenuSheet
import com.example.ui.screens.ContactFormScreen
import com.example.ui.screens.ContactScreen
import com.example.ui.screens.CvScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.ProjectDetailDialog
import com.example.ui.screens.ServicesScreen
import com.example.ui.screens.WorkScreen
import com.example.ui.theme.BorderSubtle
import com.example.ui.theme.ChalkWhite
import com.example.ui.theme.ElectricViolet
import com.example.ui.theme.MutedLabel
import com.example.ui.theme.ObsidianBg
import com.example.ui.theme.SurfaceCard
import com.example.ui.theme.VioletTintContainer
import com.example.util.ContactIntents
import com.example.util.ResumePdfExporter
import kotlinx.coroutines.launch

@Composable
fun MciPortfolioApp(
    viewModel: PortfolioViewModel = viewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val context = LocalContext.current
    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    val filledIcons = remember {
        mapOf(
            AppDestination.HOME to Icons.Rounded.Home,
            AppDestination.WORK to Icons.Rounded.GridView,
            AppDestination.SERVICES to Icons.Rounded.DesignServices,
            AppDestination.CV to Icons.Rounded.Description,
            AppDestination.CONTACT to Icons.Rounded.Mail
        )
    }
    val outlinedIcons = remember {
        mapOf(
            AppDestination.HOME to Icons.Outlined.Home,
            AppDestination.WORK to Icons.Outlined.GridView,
            AppDestination.SERVICES to Icons.Outlined.DesignServices,
            AppDestination.CV to Icons.Outlined.Description,
            AppDestination.CONTACT to Icons.Outlined.MailOutline
        )
    }

    val featuredHighlights = remember(state.projects) {
        listOf(
            PortfolioCategory.FESTIVE,
            PortfolioCategory.CONCEPT,
            PortfolioCategory.PRODUCT,
            PortfolioCategory.AUTOMOTIVE,
            PortfolioCategory.TYPOGRAPHY
        ).mapNotNull { cat -> state.projects.firstOrNull { it.category == cat } }
    }

    // Back handling for secondary tabs
    BackHandler(enabled = state.currentTab != AppDestination.HOME && state.selectedProject == null && !state.isContactFormOpen) {
        viewModel.navigateTo(AppDestination.HOME)
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        Scaffold(
            containerColor = ObsidianBg,
            contentColor = ChalkWhite,
            contentWindowInsets = WindowInsets(0, 0, 0, 0),
            snackbarHost = {
                SnackbarHost(
                    hostState = snackbarHostState,
                    modifier = Modifier.windowInsetsPadding(WindowInsets.navigationBars)
                )
            },
            topBar = {
                MciHeaderBar(
                    onLogoClick = { viewModel.navigateTo(AppDestination.HOME) },
                    onMenuClick = { viewModel.setMenuOpen(true) }
                )
            },
            bottomBar = {
                if (!useRail) {
                    androidx.compose.foundation.layout.Column {
                        HorizontalDivider(color = BorderSubtle.copy(alpha = 0.7f), thickness = 1.dp)
                        NavigationBar(
                            containerColor = SurfaceCard,
                            tonalElevation = 0.dp,
                            windowInsets = WindowInsets.navigationBars
                        ) {
                            AppDestination.entries.forEach { dest ->
                                val selected = dest == state.currentTab
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { viewModel.navigateTo(dest) },
                                    icon = {
                                        Icon(
                                            imageVector = (if (selected) filledIcons[dest] else outlinedIcons[dest])
                                                ?: Icons.Rounded.Home,
                                            contentDescription = dest.label,
                                            modifier = Modifier.size(22.dp)
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = dest.label,
                                            style = MaterialTheme.typography.labelSmall
                                        )
                                    },
                                    colors = NavigationBarItemDefaults.colors(
                                        selectedIconColor = ElectricViolet,
                                        selectedTextColor = ChalkWhite,
                                        indicatorColor = VioletTintContainer,
                                        unselectedIconColor = MutedLabel,
                                        unselectedTextColor = MutedLabel
                                    ),
                                    modifier = Modifier.testTag("nav_tab_${dest.route}")
                                )
                            }
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = SurfaceCard,
                        modifier = Modifier
                            .fillMaxHeight()
                            .windowInsetsPadding(WindowInsets.navigationBars)
                    ) {
                        AppDestination.entries.forEach { dest ->
                            val selected = dest == state.currentTab
                            NavigationRailItem(
                                selected = selected,
                                onClick = { viewModel.navigateTo(dest) },
                                icon = {
                                    Icon(
                                        imageVector = (if (selected) filledIcons[dest] else outlinedIcons[dest])
                                            ?: Icons.Rounded.Home,
                                        contentDescription = dest.label
                                    )
                                },
                                label = {
                                    Text(
                                        text = dest.label,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = ElectricViolet,
                                    selectedTextColor = ChalkWhite,
                                    indicatorColor = VioletTintContainer,
                                    unselectedIconColor = MutedLabel,
                                    unselectedTextColor = MutedLabel
                                ),
                                modifier = Modifier.testTag("nav_rail_${dest.route}")
                            )
                        }
                    }
                    VerticalDivider(color = BorderSubtle.copy(alpha = 0.7f))
                }

                Box(modifier = Modifier.weight(1f).fillMaxHeight()) {
                    AnimatedContent(
                        targetState = state.currentTab,
                        transitionSpec = { fadeIn() togetherWith fadeOut() },
                        label = "mci_screen_switch"
                    ) { tab ->
                        when (tab) {
                            AppDestination.HOME -> HomeScreen(
                                featuredHighlights = featuredHighlights,
                                onViewPortfolio = { viewModel.navigateTo(AppDestination.WORK) },
                                onOpenCv = { viewModel.navigateTo(AppDestination.CV) },
                                onOpenProject = { viewModel.openProject(it) },
                                onSelectCategory = { viewModel.openPortfolioWithCategory(it) }
                            )

                            AppDestination.WORK -> WorkScreen(
                                projects = state.filteredProjects,
                                selectedCategory = state.selectedCategory,
                                searchQuery = state.searchQuery,
                                favoritesOnly = state.favoritesOnly,
                                favoriteIds = state.favoriteIds,
                                onSelectCategory = viewModel::selectCategory,
                                onSearchChange = viewModel::updateSearchQuery,
                                onToggleFavoritesOnly = viewModel::toggleFavoritesOnly,
                                onToggleFavorite = viewModel::toggleFavorite,
                                onOpenProject = viewModel::openProject
                            )

                            AppDestination.SERVICES -> ServicesScreen(
                                onInquireService = { service ->
                                    viewModel.openContactForm(preselectedService = service.title)
                                }
                            )

                            AppDestination.CV -> CvScreen(
                                onPrintSavePdf = {
                                    ResumePdfExporter.printOrSavePdf(context)
                                },
                                onSharePdf = {
                                    val shared = ResumePdfExporter.sharePdf(context)
                                    if (!shared) {
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("Could not prepare PDF for sharing")
                                        }
                                    }
                                }
                            )

                            AppDestination.CONTACT -> ContactScreen(
                                onOpenContactForm = { viewModel.openContactForm() },
                                onWhatsAppClick = { ContactIntents.openWhatsApp(context) },
                                onEmailClick = { ContactIntents.openEmail(context) },
                                onPhoneClick = { ContactIntents.openDialer(context) },
                                onLocationClick = { ContactIntents.openLocation(context) },
                                onInstagramClick = { ContactIntents.openInstagram(context) },
                                onCopyField = { label, value ->
                                    val copied = ContactIntents.copyToClipboard(context, label, value)
                                    if (copied) {
                                        coroutineScope.launch {
                                            snackbarHostState.showSnackbar("$label copied to clipboard")
                                        }
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }

    if (state.isMenuOpen) {
        QuickNavMenuSheet(
            currentTab = state.currentTab,
            navIcons = filledIcons,
            onSelect = viewModel::navigateTo,
            onDismiss = { viewModel.setMenuOpen(false) },
            onOpenContactForm = { viewModel.openContactForm() },
            onWhatsAppClick = { ContactIntents.openWhatsApp(context) }
        )
    }

    if (state.isContactFormOpen) {
        ContactFormScreen(
            form = state.inquiryForm,
            onNameChange = viewModel::updateInquiryName,
            onContactChange = viewModel::updateInquiryContact,
            onServiceSelect = viewModel::updateInquiryService,
            onTimelineSelect = viewModel::updateInquiryTimeline,
            onMessageChange = viewModel::updateInquiryMessage,
            onSendViaWhatsApp = {
                val formatted = viewModel.validateAndPrepareInquiry("WhatsApp")
                if (formatted != null) {
                    ContactIntents.openWhatsApp(context, formatted)
                }
            },
            onSendViaEmail = {
                val formatted = viewModel.validateAndPrepareInquiry("Email")
                if (formatted != null) {
                    ContactIntents.openEmail(
                        context = context,
                        subject = "MCI Inquiry — ${state.inquiryForm.selectedService} (${state.inquiryForm.clientName.trim()})",
                        body = formatted
                    )
                }
            },
            onCopyMessage = { summary ->
                if (ContactIntents.copyToClipboard(context, "Project Inquiry", summary)) {
                    coroutineScope.launch {
                        snackbarHostState.showSnackbar("Inquiry message copied to clipboard")
                    }
                }
            },
            onResetForm = viewModel::resetInquiryForm,
            onBack = viewModel::closeContactForm
        )
    }

    state.selectedProject?.let { project ->
        ProjectDetailDialog(
            project = project,
            isFavorite = state.favoriteIds.contains(project.id),
            onToggleFavorite = { viewModel.toggleFavorite(project.id) },
            onRequestSimilar = { item ->
                ContactIntents.openWhatsApp(
                    context,
                    "Hi Afsal, I liked '${item.title}' (${item.category.label}) in your MCI portfolio and would love a similar design!"
                )
            },
            onDismiss = { viewModel.closeProject() }
        )
    }
}
