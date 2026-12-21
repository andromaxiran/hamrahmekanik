package com.example.ui

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.DirectionsCar
import androidx.compose.material.icons.filled.EventRepeat
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.EventRepeat
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.domain.model.SymptomCategory
import com.example.ui.components.CauseDetailSheet
import com.example.ui.components.ObdDetailSheet
import com.example.ui.components.VehiclePickerSheet
import com.example.ui.screens.DirectoryScreen
import com.example.ui.screens.GarageScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MaintenanceScreen
import com.example.ui.screens.ProScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.WizardScreen

object AppRoutes {
    const val HOME = "home"
    const val MAINTENANCE = "maintenance"
    const val DIRECTORY = "directory"
    const val GARAGE = "garage"
    const val SEARCH = "search"
    const val PRO = "pro"
    const val WIZARD = "wizard/{categoryId}"

    fun wizardRoute(category: SymptomCategory): String = "wizard/${category.id}"
}

private data class NavTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopTabs = listOf(
    NavTab(
        route = AppRoutes.HOME,
        labelRes = R.string.nav_home,
        selectedIcon = Icons.Filled.Build,
        unselectedIcon = Icons.Outlined.Build,
        testTag = "nav_tab_home"
    ),
    NavTab(
        route = AppRoutes.MAINTENANCE,
        labelRes = R.string.nav_maintenance,
        selectedIcon = Icons.Filled.EventRepeat,
        unselectedIcon = Icons.Outlined.EventRepeat,
        testTag = "nav_tab_maintenance"
    ),
    NavTab(
        route = AppRoutes.DIRECTORY,
        labelRes = R.string.nav_directory,
        selectedIcon = Icons.Filled.MenuBook,
        unselectedIcon = Icons.Outlined.MenuBook,
        testTag = "nav_tab_directory"
    ),
    NavTab(
        route = AppRoutes.GARAGE,
        labelRes = R.string.nav_garage,
        selectedIcon = Icons.Filled.DirectionsCar,
        unselectedIcon = Icons.Outlined.DirectionsCar,
        testTag = "nav_tab_garage"
    )
)

@Composable
fun HamrahMechanicApp(
    viewModel: DiagnosticViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val showTopLevelNav = currentRoute in setOf(
        AppRoutes.HOME,
        AppRoutes.MAINTENANCE,
        AppRoutes.DIRECTORY,
        AppRoutes.GARAGE
    )

    val navigateToTab: (String) -> Unit = { route ->
        navController.navigate(route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useNavRail = maxWidth >= 600.dp

            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    if (showTopLevelNav && !useNavRail) {
                        NavigationBar(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            TopTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTab(tab.route) },
                                    icon = {
                                        TabIconWithBadge(
                                            tab = tab,
                                            selected = selected,
                                            dueCount = if (tab.route == AppRoutes.MAINTENANCE) uiState.dueReminderCount else 0
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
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
                    if (showTopLevelNav && useNavRail) {
                        NavigationRail(
                            containerColor = MaterialTheme.colorScheme.surface
                        ) {
                            TopTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToTab(tab.route) },
                                    icon = {
                                        TabIconWithBadge(
                                            tab = tab,
                                            selected = selected,
                                            dueCount = if (tab.route == AppRoutes.MAINTENANCE) uiState.dueReminderCount else 0
                                        )
                                    },
                                    label = {
                                        Text(
                                            text = stringResource(tab.labelRes),
                                            maxLines = 1,
                                            overflow = TextOverflow.Ellipsis
                                        )
                                    },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = AppRoutes.HOME,
                        modifier = Modifier.fillMaxSize()
                    ) {
                        composable(AppRoutes.HOME) {
                            HomeScreen(
                                activeVehicle = uiState.activeVehicle,
                                themeMode = uiState.themeMode,
                                dueReminderCount = uiState.dueReminderCount,
                                onToggleTheme = { viewModel.cycleThemeMode() },
                                onOpenVehiclePicker = { viewModel.setShowVehiclePicker(true) },
                                onSelectCategory = { category ->
                                    viewModel.startWizard(category)
                                    navController.navigate(AppRoutes.wizardRoute(category))
                                },
                                onOpenSearch = { navController.navigate(AppRoutes.SEARCH) },
                                onOpenMaintenance = { navigateToTab(AppRoutes.MAINTENANCE) }
                            )
                        }

                        composable(AppRoutes.MAINTENANCE) {
                            MaintenanceScreen(
                                currentOdometerKm = uiState.currentOdometerKm,
                                reminders = uiState.reminders,
                                expenses = uiState.expenses,
                                expenseSummary = uiState.expenseSummary,
                                onUpdateOdometer = { viewModel.updateCurrentOdometer(it) },
                                onAddReminder = { type, title, km, days, lastKm, note ->
                                    viewModel.addReminder(type, title, km, days, lastKm, note)
                                },
                                onMarkReminderDone = { viewModel.markReminderDone(it) },
                                onDeleteReminder = { viewModel.deleteReminder(it) },
                                onAddExpense = { cat, title, amt, km, note ->
                                    viewModel.addExpense(cat, title, amt, km, note)
                                },
                                onDeleteExpense = { viewModel.deleteExpense(it) },
                                buildExpenseShareText = { viewModel.buildMonthlyExpenseReportText() }
                            )
                        }

                        composable(AppRoutes.DIRECTORY) {
                            DirectoryScreen(
                                specQuery = uiState.specSearchQuery,
                                specs = uiState.filteredSpecs,
                                repairShops = uiState.repairShops,
                                onSpecQueryChange = { viewModel.updateSpecSearchQuery(it) },
                                onAddRepairShop = { name, spec, phone, addr, note ->
                                    viewModel.addRepairShop(name, spec, phone, addr, note)
                                },
                                onDeleteRepairShop = { viewModel.deleteRepairShop(it) }
                            )
                        }

                        composable(
                            route = AppRoutes.WIZARD,
                            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
                        ) {
                            WizardScreen(
                                wizardState = uiState.wizard,
                                activeVehicle = uiState.activeVehicle,
                                onSelectOption = { viewModel.answerWizardOption(it) },
                                onStepBack = { viewModel.goBackWizardStep() },
                                onExitToHome = { navController.popBackStack() },
                                onRestartWizard = {
                                    viewModel.startWizard(uiState.wizard.category)
                                },
                                onSaveToHistory = { viewModel.saveCurrentResultToHistory() },
                                onObdClick = { code -> viewModel.openObdByCode(code) }
                            )
                        }

                        composable(AppRoutes.SEARCH) {
                            SearchScreen(
                                query = uiState.searchQuery,
                                selectedCategory = uiState.searchCategoryFilter,
                                showObdOnly = uiState.showObdOnlyInSearch,
                                causes = uiState.searchCauses,
                                obdCodes = uiState.searchObdCodes,
                                onQueryChange = { viewModel.updateSearchQuery(it) },
                                onFilterChange = { cat, obdOnly ->
                                    viewModel.selectSearchFilter(cat, obdOnly)
                                },
                                onCauseClick = { viewModel.openCauseDetail(it) },
                                onObdClick = { viewModel.openObdDetail(it) },
                                onBack = { navController.popBackStack() }
                            )
                        }

                        composable(AppRoutes.GARAGE) {
                            GarageScreen(
                                activeVehicle = uiState.activeVehicle,
                                isProUnlocked = uiState.isProUnlocked,
                                savedVehicles = uiState.savedVehicles,
                                history = uiState.history,
                                showAddVehicleDialog = uiState.showAddVehicleDialog,
                                onSelectActiveProfile = { viewModel.selectActiveVehicle(it) },
                                onShowAddVehicle = { viewModel.setShowAddVehicleDialog(it) },
                                onAddVehicle = { pId, nick, yr, km ->
                                    viewModel.addGarageVehicle(pId, nick, yr, km)
                                },
                                onDeleteVehicle = { viewModel.deleteGarageVehicle(it) },
                                onHistoryClick = { causeId -> viewModel.openCauseById(causeId) },
                                onDeleteHistory = { viewModel.deleteHistoryRecord(it) },
                                onClearHistory = { viewModel.clearHistory() },
                                onOpenPro = { navController.navigate(AppRoutes.PRO) }
                            )
                        }

                        composable(AppRoutes.PRO) {
                            ProScreen(
                                isProUnlocked = uiState.isProUnlocked,
                                onToggleProPreview = { viewModel.setProUnlocked(it) },
                                buildFullReportText = { viewModel.buildFullVehicleReportText() },
                                onBack = { navController.popBackStack() }
                            )
                        }
                    }
                }
            }

            if (uiState.showVehiclePickerSheet) {
                VehiclePickerSheet(
                    activeVehicle = uiState.activeVehicle,
                    onSelect = { viewModel.selectActiveVehicle(it.id) },
                    onDismiss = { viewModel.setShowVehiclePicker(false) }
                )
            }

            uiState.selectedCauseDetail?.let { cause ->
                CauseDetailSheet(
                    cause = cause,
                    onObdClick = { code -> viewModel.openObdByCode(code) },
                    onDismiss = { viewModel.dismissCauseDetail() }
                )
            }

            uiState.selectedObdDetail?.let { obd ->
                ObdDetailSheet(
                    obd = obd,
                    onDismiss = { viewModel.dismissObdDetail() }
                )
            }
        }
    }
}

@Composable
private fun TabIconWithBadge(
    tab: NavTab,
    selected: Boolean,
    dueCount: Int
) {
    val icon = if (selected) tab.selectedIcon else tab.unselectedIcon
    if (dueCount > 0) {
        BadgedBox(
            badge = { Badge { Text(dueCount.toString()) } }
        ) {
            Icon(imageVector = icon, contentDescription = stringResource(tab.labelRes))
        }
    } else {
        Icon(imageVector = icon, contentDescription = stringResource(tab.labelRes))
    }
}
