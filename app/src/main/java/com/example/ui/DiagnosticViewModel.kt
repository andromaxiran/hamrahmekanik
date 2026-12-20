package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.knowledge.DecisionTreeCatalog
import com.example.data.knowledge.DiagnosticCausesCatalog
import com.example.data.knowledge.ObdCatalog
import com.example.data.knowledge.VehicleCatalog
import com.example.data.local.AppDatabase
import com.example.data.local.DiagnosticHistoryEntity
import com.example.data.local.SavedVehicleEntity
import com.example.data.repository.GarageRepository
import com.example.domain.engine.DiagnosticEngine
import com.example.domain.model.DiagnosisCause
import com.example.domain.model.DiagnosticResultSummary
import com.example.domain.model.ObdCodeInfo
import com.example.domain.model.QuestionOption
import com.example.domain.model.SymptomCategory
import com.example.domain.model.ThemeMode
import com.example.domain.model.VehicleProfile
import com.example.domain.model.WizardStepRecord
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class WizardUiState(
    val category: SymptomCategory = SymptomCategory.STARTING,
    val steps: List<WizardStepRecord> = emptyList(),
    val result: DiagnosticResultSummary? = null,
    val isSavedToHistory: Boolean = false
)

data class DiagnosticUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val activeVehicle: VehicleProfile = VehicleCatalog.profiles.first(),
    val savedVehicles: List<SavedVehicleEntity> = emptyList(),
    val history: List<DiagnosticHistoryEntity> = emptyList(),
    val wizard: WizardUiState = WizardUiState(),
    val searchQuery: String = "",
    val searchCategoryFilter: SymptomCategory? = null,
    val showObdOnlyInSearch: Boolean = false,
    val searchCauses: List<DiagnosisCause> = DiagnosticCausesCatalog.causes,
    val searchObdCodes: List<ObdCodeInfo> = ObdCatalog.codes,
    val selectedCauseDetail: DiagnosisCause? = null,
    val selectedObdDetail: ObdCodeInfo? = null,
    val showVehiclePickerSheet: Boolean = false,
    val showAddVehicleDialog: Boolean = false
)

class DiagnosticViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: GarageRepository by lazy {
        val db = AppDatabase.getInstance(application)
        GarageRepository(application, db.garageDao())
    }

    private val localWizardState = MutableStateFlow(WizardUiState())
    private val localSearchState = MutableStateFlow(Triple("", null as SymptomCategory?, false))
    private val localOverlayState = MutableStateFlow(OverlayState())

    private data class OverlayState(
        val selectedCause: DiagnosisCause? = null,
        val selectedObd: ObdCodeInfo? = null,
        val showVehiclePicker: Boolean = false,
        val showAddVehicle: Boolean = false
    )

    val uiState: StateFlow<DiagnosticUiState> = combine(
        repository.themeMode,
        repository.activeProfileId,
        repository.savedVehicles,
        repository.diagnosticHistory,
        combine(localWizardState, localSearchState, localOverlayState) { wizard, search, overlay ->
            Triple(wizard, search, overlay)
        }
    ) { themeMode, activeProfileId, savedVehicles, history, (wizard, search, overlay) ->
        val activeVehicle = VehicleCatalog.findById(activeProfileId)
        val (query, catFilter, obdOnly) = search
        val results = DiagnosticEngine.search(query, if (obdOnly) null else catFilter)

        DiagnosticUiState(
            themeMode = themeMode,
            activeVehicle = activeVehicle,
            savedVehicles = savedVehicles,
            history = history,
            wizard = wizard,
            searchQuery = query,
            searchCategoryFilter = catFilter,
            showObdOnlyInSearch = obdOnly,
            searchCauses = if (obdOnly) emptyList() else results.causes,
            searchObdCodes = results.obdCodes,
            selectedCauseDetail = overlay.selectedCause,
            selectedObdDetail = overlay.selectedObd,
            showVehiclePickerSheet = overlay.showVehiclePicker,
            showAddVehicleDialog = overlay.showAddVehicle
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DiagnosticUiState()
    )

    fun cycleThemeMode() {
        val next = when (uiState.value.themeMode) {
            ThemeMode.SYSTEM -> ThemeMode.DARK
            ThemeMode.DARK -> ThemeMode.LIGHT
            ThemeMode.LIGHT -> ThemeMode.SYSTEM
        }
        viewModelScope.launch { repository.setThemeMode(next) }
    }

    fun selectActiveVehicle(profileId: String) {
        viewModelScope.launch {
            repository.setActiveProfileId(profileId)
            localOverlayState.update { it.copy(showVehiclePicker = false) }
            // Re-evaluate wizard result if user is currently on results screen
            val currentWizard = localWizardState.value
            if (currentWizard.result != null) {
                val updatedResult = DiagnosticEngine.evaluate(
                    vehicle = VehicleCatalog.findById(profileId),
                    category = currentWizard.category,
                    steps = currentWizard.steps
                )
                localWizardState.update { it.copy(result = updatedResult, isSavedToHistory = false) }
            }
        }
    }

    fun setShowVehiclePicker(show: Boolean) {
        localOverlayState.update { it.copy(showVehiclePicker = show) }
    }

    fun setShowAddVehicleDialog(show: Boolean) {
        localOverlayState.update { it.copy(showAddVehicle = show) }
    }

    fun startWizard(category: SymptomCategory) {
        val firstQuestion = DecisionTreeCatalog.getFirstQuestion(category)
        localWizardState.value = WizardUiState(
            category = category,
            steps = listOf(WizardStepRecord(question = firstQuestion)),
            result = null,
            isSavedToHistory = false
        )
    }

    fun answerWizardOption(option: QuestionOption) {
        val current = localWizardState.value
        if (current.steps.isEmpty()) return

        val updatedSteps = current.steps.dropLast(1) + current.steps.last().copy(selectedOption = option)
        val nextId = option.nextQuestionId
        val nextQuestion = nextId?.let { DecisionTreeCatalog.getQuestionById(it) }

        if (nextQuestion != null && updatedSteps.size < 4) {
            localWizardState.value = current.copy(
                steps = updatedSteps + WizardStepRecord(question = nextQuestion),
                result = null,
                isSavedToHistory = false
            )
        } else {
            val result = DiagnosticEngine.evaluate(
                vehicle = uiState.value.activeVehicle,
                category = current.category,
                steps = updatedSteps
            )
            localWizardState.value = current.copy(
                steps = updatedSteps,
                result = result,
                isSavedToHistory = false
            )
        }
    }

    /**
     * Returns true if an internal wizard step was popped; false if already on step 1.
     */
    fun goBackWizardStep(): Boolean {
        val current = localWizardState.value
        if (current.result != null) {
            // Return from result to the last answered question
            val lastCleared = current.steps.dropLast(1) + current.steps.last().copy(selectedOption = null)
            localWizardState.value = current.copy(steps = lastCleared, result = null, isSavedToHistory = false)
            return true
        }
        if (current.steps.size > 1) {
            val previousSteps = current.steps.dropLast(1)
            val reopened = previousSteps.dropLast(1) + previousSteps.last().copy(selectedOption = null)
            localWizardState.value = current.copy(steps = reopened, result = null)
            return true
        }
        return false
    }

    fun saveCurrentResultToHistory() {
        val result = localWizardState.value.result ?: return
        val topCause = result.diagnoses.firstOrNull() ?: return
        if (localWizardState.value.isSavedToHistory) return

        viewModelScope.launch {
            repository.saveDiagnosisRecord(
                DiagnosticHistoryEntity(
                    vehicleNameFa = result.vehicle.nameFa,
                    categoryTitleFa = result.category.titleFa,
                    topCauseTitleFa = topCause.cause.titleFa,
                    confidencePercent = topCause.confidencePercent,
                    urgencyName = result.topUrgency.name,
                    answeredSummaryFa = result.answeredStepsSummary,
                    causeId = topCause.cause.id
                )
            )
            localWizardState.update { it.copy(isSavedToHistory = true) }
        }
    }

    fun updateSearchQuery(query: String) {
        localSearchState.update { it.copy(first = query) }
    }

    fun selectSearchFilter(category: SymptomCategory?, obdOnly: Boolean) {
        localSearchState.update { it.copy(second = category, third = obdOnly) }
    }

    fun openCauseDetail(cause: DiagnosisCause) {
        localOverlayState.update { it.copy(selectedCause = cause) }
    }

    fun openCauseById(causeId: String) {
        val cause = DiagnosticCausesCatalog.findById(causeId) ?: return
        localOverlayState.update { it.copy(selectedCause = cause) }
    }

    fun dismissCauseDetail() {
        localOverlayState.update { it.copy(selectedCause = null) }
    }

    fun openObdByCode(code: String) {
        val obd = ObdCatalog.codes.firstOrNull { it.code.equals(code, ignoreCase = true) } ?: return
        localOverlayState.update { it.copy(selectedObd = obd) }
    }

    fun openObdDetail(obd: ObdCodeInfo) {
        localOverlayState.update { it.copy(selectedObd = obd) }
    }

    fun dismissObdDetail() {
        localOverlayState.update { it.copy(selectedObd = null) }
    }

    fun addGarageVehicle(profileId: String, nicknameFa: String, year: String, mileageKm: Int) {
        viewModelScope.launch {
            val profile = VehicleCatalog.findById(profileId)
            val finalNickname = nicknameFa.trim().ifEmpty { profile.nameFa }
            repository.addVehicle(
                profileId = profileId,
                nicknameFa = finalNickname,
                year = year.trim().ifEmpty { "۱۴۰۰" },
                mileageKm = mileageKm
            )
            localOverlayState.update { it.copy(showAddVehicle = false) }
        }
    }

    fun deleteGarageVehicle(id: Int) {
        viewModelScope.launch { repository.deleteVehicle(id) }
    }

    fun deleteHistoryRecord(id: Int) {
        viewModelScope.launch { repository.deleteHistoryRecord(id) }
    }

    fun clearHistory() {
        viewModelScope.launch { repository.clearHistory() }
    }
}
