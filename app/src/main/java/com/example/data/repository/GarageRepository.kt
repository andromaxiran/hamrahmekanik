package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.local.CarExpenseEntity
import com.example.data.local.DiagnosticHistoryEntity
import com.example.data.local.GarageDao
import com.example.data.local.MaintenanceReminderEntity
import com.example.data.local.RepairShopEntity
import com.example.data.local.SavedVehicleEntity
import com.example.domain.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore: DataStore<Preferences> by preferencesDataStore(
    name = "hamrah_mechanic_prefs"
)

class GarageRepository(
    private val context: Context,
    private val garageDao: GarageDao
) {
    private object Keys {
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val ACTIVE_PROFILE_ID = stringPreferencesKey("active_profile_id")
        val CURRENT_ODOMETER_KM = intPreferencesKey("current_odometer_km")
        val PRO_UNLOCKED = booleanPreferencesKey("pro_unlocked")
    }

    val savedVehicles: Flow<List<SavedVehicleEntity>> = garageDao.getAllVehicles()
    val diagnosticHistory: Flow<List<DiagnosticHistoryEntity>> = garageDao.getAllHistory()
    val reminders: Flow<List<MaintenanceReminderEntity>> = garageDao.getAllReminders()
    val expenses: Flow<List<CarExpenseEntity>> = garageDao.getAllExpenses()
    val repairShops: Flow<List<RepairShopEntity>> = garageDao.getAllRepairShops()

    val themeMode: Flow<ThemeMode> = context.settingsDataStore.data.map { prefs ->
        when (prefs[Keys.THEME_MODE]) {
            ThemeMode.LIGHT.name -> ThemeMode.LIGHT
            ThemeMode.DARK.name -> ThemeMode.DARK
            else -> ThemeMode.SYSTEM
        }
    }

    val activeProfileId: Flow<String> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.ACTIVE_PROFILE_ID] ?: "peugeot_tu5"
    }

    val currentOdometerKm: Flow<Int> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.CURRENT_ODOMETER_KM] ?: 65000
    }

    val isProUnlocked: Flow<Boolean> = context.settingsDataStore.data.map { prefs ->
        prefs[Keys.PRO_UNLOCKED] ?: false
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.settingsDataStore.edit { prefs ->
            prefs[Keys.THEME_MODE] = mode.name
        }
    }

    suspend fun setActiveProfileId(profileId: String) {
        context.settingsDataStore.edit { prefs ->
            prefs[Keys.ACTIVE_PROFILE_ID] = profileId
        }
    }

    suspend fun setCurrentOdometerKm(km: Int) {
        context.settingsDataStore.edit { prefs ->
            prefs[Keys.CURRENT_ODOMETER_KM] = km.coerceAtLeast(0)
        }
    }

    suspend fun setProUnlocked(unlocked: Boolean) {
        context.settingsDataStore.edit { prefs ->
            prefs[Keys.PRO_UNLOCKED] = unlocked
        }
    }

    suspend fun addVehicle(
        profileId: String,
        nicknameFa: String,
        year: String,
        mileageKm: Int
    ) {
        garageDao.insertVehicle(
            SavedVehicleEntity(
                profileId = profileId,
                nicknameFa = nicknameFa,
                year = year,
                mileageKm = mileageKm
            )
        )
        setActiveProfileId(profileId)
        if (mileageKm > 0) setCurrentOdometerKm(mileageKm)
    }

    suspend fun deleteVehicle(id: Int) = garageDao.deleteVehicleById(id)

    suspend fun saveDiagnosisRecord(record: DiagnosticHistoryEntity) {
        garageDao.insertHistory(record)
    }

    suspend fun deleteHistoryRecord(id: Int) = garageDao.deleteHistoryById(id)

    suspend fun clearHistory() = garageDao.clearAllHistory()

    suspend fun insertReminder(reminder: MaintenanceReminderEntity) {
        garageDao.insertReminder(reminder)
    }

    suspend fun updateReminder(reminder: MaintenanceReminderEntity) {
        garageDao.updateReminder(reminder)
    }

    suspend fun deleteReminder(id: Int) = garageDao.deleteReminderById(id)

    suspend fun insertExpense(expense: CarExpenseEntity) {
        garageDao.insertExpense(expense)
    }

    suspend fun deleteExpense(id: Int) = garageDao.deleteExpenseById(id)

    suspend fun insertRepairShop(shop: RepairShopEntity) {
        garageDao.insertRepairShop(shop)
    }

    suspend fun deleteRepairShop(id: Int) = garageDao.deleteRepairShopById(id)
}
