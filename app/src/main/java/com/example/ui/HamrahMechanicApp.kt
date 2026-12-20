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
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Build
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.Search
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
import com.example.ui.screens.GarageScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.SearchScreen
import com.example.ui.screens.WizardScreen

object AppRoutes {
    const val HOME = "home"
    const val SEARCH = "search"
    const val GARAGE = "garage"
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
        route = AppRoutes.SEARCH,
        labelRes = R.string.nav_search,
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search,
        testTag = "nav_tab_search"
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
    val showTopLevelNav = currentRoute in setOf(AppRoutes.HOME, AppRoutes.SEARCH, AppRoutes.GARAGE)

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
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = { Text(text = stringResource(tab.labelRes)) },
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
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = { Text(text = stringResource(tab.labelRes)) },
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
                                onToggleTheme = { viewModel.cycleThemeMode() },
                                onOpenVehiclePicker = { viewModel.setShowVehiclePicker(true) },
                                onSelectCategory = { category ->
                                    viewModel.startWizard(category)
                                    navController.navigate(AppRoutes.wizardRoute(category))
                                },
                                onOpenSearch = { navigateToTab(AppRoutes.SEARCH) }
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
                                onObdClick = { viewModel.openObdDetail(it) }
                            )
                        }

                        composable(AppRoutes.GARAGE) {
                            GarageScreen(
                                activeVehicle = uiState.activeVehicle,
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
                                onClearHistory = { viewModel.clearHistory() }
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
