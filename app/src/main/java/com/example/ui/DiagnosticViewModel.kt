package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.knowledge.DecisionTreeCatalog
import com.example.data.knowledge.DiagnosticCausesCatalog
import com.example.data.knowledge.ObdCatalog
import com.example.data.knowledge.VehicleCatalog
import com.example.data.knowledge.VehicleSpecsCatalog
import com.example.data.knowledge.VehicleTechSpec
import com.example.data.local.AppDatabase
import com.example.data.local.CarExpenseEntity
import com.example.data.local.DiagnosticHistoryEntity
import com.example.data.local.MaintenanceReminderEntity
import com.example.data.local.RepairShopEntity
import com.example.data.local.SavedVehicleEntity
import com.example.data.repository.GarageRepository
import com.example.domain.engine.DiagnosticEngine
import com.example.domain.model.DiagnosisCause
import com.example.domain.model.DiagnosticResultSummary
import com.example.domain.model.ObdCodeInfo
import com.example.domain.model.QuestionOption
import com.example.domain.model.SafetyUrgency
import com.example.domain.model.SymptomCategory
import com.example.domain.model.ThemeMode
import com.example.domain.model.VehicleProfile
import com.example.domain.model.WizardStepRecord
import com.example.domain.util.JalaliDate
import com.example.domain.util.formatKm
import com.example.domain.util.formatToman
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.concurrent.TimeUnit

enum class ReminderType(
    val id: String,
    val titleFa: String,
    val defaultIntervalKm: Int,
    val defaultIntervalDays: Int
) {
    OIL("OIL", "تعویض روغن موتور", 5000, 180),
    FILTER("FILTER", "تعویض فیلتر روغن و هوا", 5000, 180),
    INSURANCE("INSURANCE", "تمدید بیمه شخص ثالث", 0, 365),
    INSPECTION("INSPECTION", "معاینه فنی خودرو", 0, 365),
    TIMING_BELT("TIMING_BELT", "تعویض تسمه تایم", 55000, 1095),
    CUSTOM("CUSTOM", "سرویس سفارشی", 10000, 180);

    companion object {
        fun fromId(id: String): ReminderType = entries.firstOrNull { it.id == id } ?: CUSTOM
    }
}

enum class ExpenseCategory(val id: String, val titleFa: String) {
    FUEL("FUEL", "سوخت و بنزین"),
    SERVICE("SERVICE", "سرویس دوره‌ای (روغن و فیلتر)"),
    REPAIR("REPAIR", "تعمیرات و لوازم یدکی"),
    INSURANCE("INSURANCE", "بیمه و معاینه فنی"),
    OTHER("OTHER", "کارواش، عوارض و سایر");

    companion object {
        fun fromId(id: String): ExpenseCategory = entries.firstOrNull { it.id == id } ?: OTHER
    }
}

data class ReminderDisplayItem(
    val entity: MaintenanceReminderEntity,
    val type: ReminderType,
    val remainingKm: Int?,
    val remainingDays: Int?,
    val urgency: SafetyUrgency,
    val statusTextFa: String
)

data class MonthlyExpenseSummary(
    val currentMonthKey: String,
    val currentMonthLabelFa: String,
    val currentMonthTotalToman: Long,
    val previousMonthTotalToman: Long,
    val monthlyAverageToman: Long,
    val categoryTotals: List<Pair<ExpenseCategory, Long>>,
    val recentMonths: List<Pair<String, Long>>
)

data class WizardUiState(
    val category: SymptomCategory = SymptomCategory.STARTING,
    val steps: List<WizardStepRecord> = emptyList(),
    val result: DiagnosticResultSummary? = null,
    val isSavedToHistory: Boolean = false
)

data class DiagnosticUiState(
    val themeMode: ThemeMode = ThemeMode.SYSTEM,
    val activeVehicle: VehicleProfile = VehicleCatalog.profiles.first(),
    val currentOdometerKm: Int = 65000,
    val isProUnlocked: Boolean = false,
    val savedVehicles: List<SavedVehicleEntity> = emptyList(),
    val history: List<DiagnosticHistoryEntity> = emptyList(),
    val reminders: List<ReminderDisplayItem> = emptyList(),
    val dueReminderCount: Int = 0,
    val expenses: List<CarExpenseEntity> = emptyList(),
    val expenseSummary: MonthlyExpenseSummary = MonthlyExpenseSummary(
        currentMonthKey = "",
        currentMonthLabelFa = "",
        currentMonthTotalToman = 0L,
        previousMonthTotalToman = 0L,
        monthlyAverageToman = 0L,
        categoryTotals = emptyList(),
        recentMonths = emptyList()
    ),
    val repairShops: List<RepairShopEntity> = emptyList(),
    val specSearchQuery: String = "",
    val filteredSpecs: List<VehicleTechSpec> = VehicleSpecsCatalog.specs,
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
    private val localSpecQueryState = MutableStateFlow("")
    private val localOverlayState = MutableStateFlow(OverlayState())

    private data class OverlayState(
        val selectedCause: DiagnosisCause? = null,
        val selectedObd: ObdCodeInfo? = null,
        val showVehiclePicker: Boolean = false,
        val showAddVehicle: Boolean = false
    )

    private data class PrefsBundle(
        val themeMode: ThemeMode,
        val activeProfileId: String,
        val currentOdometerKm: Int,
        val isProUnlocked: Boolean
    )

    private data class RoomBundle(
        val vehicles: List<SavedVehicleEntity>,
        val history: List<DiagnosticHistoryEntity>,
        val reminders: List<MaintenanceReminderEntity>,
        val expenses: List<CarExpenseEntity>,
        val shops: List<RepairShopEntity>
    )

    private val prefsFlow = combine(
        repository.themeMode,
        repository.activeProfileId,
        repository.currentOdometerKm,
        repository.isProUnlocked
    ) { theme, profileId, odometer, pro ->
        PrefsBundle(theme, profileId, odometer, pro)
    }

    private val roomFlow = combine(
        repository.savedVehicles,
        repository.diagnosticHistory,
        repository.reminders,
        repository.expenses,
        repository.repairShops
    ) { vehicles, history, reminders, expenses, shops ->
        RoomBundle(vehicles, history, reminders, expenses, shops)
    }

    val uiState: StateFlow<DiagnosticUiState> = combine(
        prefsFlow,
        roomFlow,
        localWizardState,
        localSearchState,
        combine(localSpecQueryState, localOverlayState) { specQ, overlay -> specQ to overlay }
    ) { prefs, room, wizard, search, (specQuery, overlay) ->
        val activeVehicle = VehicleCatalog.findById(prefs.activeProfileId)
        val (query, catFilter, obdOnly) = search
        val results = DiagnosticEngine.search(query, if (obdOnly) null else catFilter)

        val now = System.currentTimeMillis()
        val reminderDisplay = room.reminders.map { entity ->
            computeReminderDisplay(entity, prefs.currentOdometerKm, now)
        }.sortedByDescending { it.urgency.ordinal }

        val dueCount = reminderDisplay.count { it.urgency != SafetyUrgency.SAFE }
        val expenseSummary = computeExpenseSummary(room.expenses, now)

        val normalizedSpecQ = DiagnosticEngine.normalizeText(specQuery)
        val filteredSpecs = if (normalizedSpecQ.isBlank()) {
            VehicleSpecsCatalog.specs
        } else {
            VehicleSpecsCatalog.specs.filter { spec ->
                DiagnosticEngine.normalizeText(spec.nameFa).contains(normalizedSpecQ) ||
                    DiagnosticEngine.normalizeText(spec.engineCodeFa).contains(normalizedSpecQ) ||
                    DiagnosticEngine.normalizeText(spec.brandFa).contains(normalizedSpecQ)
            }
        }

        DiagnosticUiState(
            themeMode = prefs.themeMode,
            activeVehicle = activeVehicle,
            currentOdometerKm = prefs.currentOdometerKm,
            isProUnlocked = prefs.isProUnlocked,
            savedVehicles = room.vehicles,
            history = room.history,
            reminders = reminderDisplay,
            dueReminderCount = dueCount,
            expenses = room.expenses,
            expenseSummary = expenseSummary,
            repairShops = room.shops,
            specSearchQuery = specQuery,
            filteredSpecs = filteredSpecs,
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

    private fun computeReminderDisplay(
        entity: MaintenanceReminderEntity,
        currentKm: Int,
        nowMillis: Long
    ): ReminderDisplayItem {
        val type = ReminderType.fromId(entity.type)
        val remKm = if (entity.intervalKm > 0) {
            (entity.lastDoneKm + entity.intervalKm) - currentKm
        } else {
            null
        }
        val remDays = if (entity.dueAt > 0L) {
            val diffMillis = entity.dueAt - nowMillis
            TimeUnit.MILLISECONDS.toDays(diffMillis).toInt()
        } else {
            null
        }

        val kmUrgency = when {
            remKm == null -> SafetyUrgency.SAFE
            remKm <= 0 -> SafetyUrgency.CRITICAL
            remKm <= 600 -> SafetyUrgency.CAUTION
            else -> SafetyUrgency.SAFE
        }
        val dayUrgency = when {
            remDays == null -> SafetyUrgency.SAFE
            remDays <= 0 -> SafetyUrgency.CRITICAL
            remDays <= 14 -> SafetyUrgency.CAUTION
            else -> SafetyUrgency.SAFE
        }
        val urgency = maxOf(kmUrgency, dayUrgency)

        val parts = mutableListOf<String>()
        if (remKm != null) {
            if (remKm <= 0) {
                parts.add("${formatKm(-remKm)} از موعد گذشته")
            } else {
                parts.add("${formatKm(remKm)} مانده")
            }
        }
        if (remDays != null) {
            if (remDays <= 0) {
                parts.add("${-remDays} روز گذشته")
            } else {
                parts.add("$remDays روز مانده")
            }
        }
        val statusText = parts.joinToString(" • ").ifEmpty { "تنظیم‌شده" }

        return ReminderDisplayItem(
            entity = entity,
            type = type,
            remainingKm = remKm,
            remainingDays = remDays,
            urgency = urgency,
            statusTextFa = statusText
        )
    }

    private fun computeExpenseSummary(
        expenses: List<CarExpenseEntity>,
        nowMillis: Long
    ): MonthlyExpenseSummary {
        val today = JalaliDate.fromMillis(nowMillis)
        val currentKey = today.yearMonthKey
        val prevYear = if (today.month == 1) today.year - 1 else today.year
        val prevMonth = if (today.month == 1) 12 else today.month - 1
        val prevKey = JalaliDate(prevYear, prevMonth, 1).yearMonthKey

        val currentExpenses = expenses.filter { it.yearMonthKey == currentKey }
        val currentTotal = currentExpenses.sumOf { it.amountToman }
        val prevTotal = expenses.filter { it.yearMonthKey == prevKey }.sumOf { it.amountToman }

        val byMonth = expenses.groupBy { it.yearMonthKey }
        val monthlyAverage = if (byMonth.isNotEmpty()) {
            expenses.sumOf { it.amountToman } / byMonth.size
        } else {
            0L
        }

        val categoryTotals = ExpenseCategory.entries.mapNotNull { cat ->
            val sum = currentExpenses.filter { it.category == cat.id }.sumOf { it.amountToman }
            if (sum > 0L) cat to sum else null
        }.sortedByDescending { it.second }

        val recentMonths = byMonth.entries
            .sortedByDescending { it.key }
            .take(4)
            .map { (key, list) ->
                val parts = key.split("-")
                val label = if (parts.size == 2) {
                    val m = parts[1].toIntOrNull() ?: 1
                    JalaliDate.MONTH_NAMES.getOrElse(m - 1) { key }
                } else {
                    key
                }
                label to list.sumOf { it.amountToman }
            }
            .reversed()

        return MonthlyExpenseSummary(
            currentMonthKey = currentKey,
            currentMonthLabelFa = today.formatMonthYearFa(),
            currentMonthTotalToman = currentTotal,
            previousMonthTotalToman = prevTotal,
            monthlyAverageToman = monthlyAverage,
            categoryTotals = categoryTotals,
            recentMonths = recentMonths
        )
    }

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

    fun updateCurrentOdometer(km: Int) {
        viewModelScope.launch { repository.setCurrentOdometerKm(km) }
    }

    fun setProUnlocked(unlocked: Boolean) {
        viewModelScope.launch { repository.setProUnlocked(unlocked) }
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

    fun goBackWizardStep(): Boolean {
        val current = localWizardState.value
        if (current.result != null) {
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

    fun updateSpecSearchQuery(query: String) {
        localSpecQueryState.value = query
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
                year = year.trim().ifEmpty { "1401" },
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

    // Reminders
    fun addReminder(
        type: ReminderType,
        titleFa: String,
        intervalKm: Int,
        intervalDays: Int,
        lastDoneKm: Int,
        notesFa: String
    ) {
        val now = System.currentTimeMillis()
        val dueAt = if (intervalDays > 0) now + TimeUnit.DAYS.toMillis(intervalDays.toLong()) else 0L
        viewModelScope.launch {
            repository.insertReminder(
                MaintenanceReminderEntity(
                    vehicleNameFa = uiState.value.activeVehicle.nameFa,
                    type = type.id,
                    titleFa = titleFa.trim().ifEmpty { type.titleFa },
                    intervalKm = intervalKm,
                    intervalDays = intervalDays,
                    lastDoneKm = lastDoneKm,
                    lastDoneAt = now,
                    dueAt = dueAt,
                    notesFa = notesFa.trim()
                )
            )
        }
    }

    fun markReminderDone(entity: MaintenanceReminderEntity) {
        val now = System.currentTimeMillis()
        val currentKm = uiState.value.currentOdometerKm
        val nextDue = if (entity.intervalDays > 0) {
            now + TimeUnit.DAYS.toMillis(entity.intervalDays.toLong())
        } else {
            0L
        }
        viewModelScope.launch {
            repository.updateReminder(
                entity.copy(
                    lastDoneKm = currentKm,
                    lastDoneAt = now,
                    dueAt = nextDue
                )
            )
        }
    }

    fun deleteReminder(id: Int) {
        viewModelScope.launch { repository.deleteReminder(id) }
    }

    // Expenses
    fun addExpense(
        category: ExpenseCategory,
        titleFa: String,
        amountToman: Long,
        odometerKm: Int,
        noteFa: String
    ) {
        if (amountToman <= 0L) return
        val now = System.currentTimeMillis()
        val jalali = JalaliDate.fromMillis(now)
        viewModelScope.launch {
            repository.insertExpense(
                CarExpenseEntity(
                    vehicleNameFa = uiState.value.activeVehicle.nameFa,
                    category = category.id,
                    titleFa = titleFa.trim().ifEmpty { category.titleFa },
                    amountToman = amountToman,
                    yearMonthKey = jalali.yearMonthKey,
                    dateMillis = now,
                    odometerKm = odometerKm,
                    noteFa = noteFa.trim()
                )
            )
        }
    }

    fun deleteExpense(id: Int) {
        viewModelScope.launch { repository.deleteExpense(id) }
    }

    // Repair Shops
    fun addRepairShop(
        nameFa: String,
        specialtyId: String,
        phone: String,
        addressFa: String,
        noteFa: String
    ) {
        if (nameFa.isBlank()) return
        viewModelScope.launch {
            repository.insertRepairShop(
                RepairShopEntity(
                    nameFa = nameFa.trim(),
                    specialty = specialtyId,
                    phone = phone.trim(),
                    addressFa = addressFa.trim(),
                    noteFa = noteFa.trim()
                )
            )
        }
    }

    fun deleteRepairShop(id: Int) {
        viewModelScope.launch { repository.deleteRepairShop(id) }
    }

    fun buildMonthlyExpenseReportText(): String {
        val state = uiState.value
        val sum = state.expenseSummary
        return buildString {
            appendLine("گزارش هزینه‌های خودرو - نبض خودرو")
            appendLine("خودرو: ${state.activeVehicle.nameFa}")
            appendLine("ماه: ${sum.currentMonthLabelFa}")
            appendLine("جمع کل این ماه: ${formatToman(sum.currentMonthTotalToman)}")
            appendLine("میانگین ماهانه: ${formatToman(sum.monthlyAverageToman)}")
            if (sum.categoryTotals.isNotEmpty()) {
                appendLine("--- تفکیک هزینه‌ها ---")
                sum.categoryTotals.forEach { (cat, total) ->
                    appendLine("• ${cat.titleFa}: ${formatToman(total)}")
                }
            }
        }
    }

    fun buildFullVehicleReportText(): String {
        val state = uiState.value
        return buildString {
            appendLine("پرونده جامع نگهداری خودرو - نبض خودرو")
            appendLine("خودروی فعال: ${state.activeVehicle.nameFa}")
            appendLine("کارکرد فعلی: ${formatKm(state.currentOdometerKm)}")
            appendLine()
            appendLine("یادآورهای فعال (${state.reminders.size}):")
            if (state.reminders.isEmpty()) {
                appendLine("• موردی ثبت نشده")
            } else {
                state.reminders.forEach { rem ->
                    appendLine("• ${rem.entity.titleFa}: ${rem.statusTextFa}")
                }
            }
            appendLine()
            appendLine("جمع هزینه ماه ${state.expenseSummary.currentMonthLabelFa}: ${formatToman(state.expenseSummary.currentMonthTotalToman)}")
            appendLine()
            appendLine("سوابق عیب‌یابی اخیر (${state.history.take(5).size}):")
            if (state.history.isEmpty()) {
                appendLine("• سابقه‌ای ثبت نشده")
            } else {
                state.history.take(5).forEach { hist ->
                    appendLine("• ${hist.topCauseTitleFa} (${hist.confidencePercent}٪)")
                }
            }
        }
    }
}
