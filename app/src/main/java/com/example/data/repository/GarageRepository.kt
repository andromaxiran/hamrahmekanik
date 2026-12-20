package com.example.data.repository

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.local.DiagnosticHistoryEntity
import com.example.data.local.GarageDao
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
    }

    val savedVehicles: Flow<List<SavedVehicleEntity>> = garageDao.getAllVehicles()

    val diagnosticHistory: Flow<List<DiagnosticHistoryEntity>> = garageDao.getAllHistory()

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
    }

    suspend fun deleteVehicle(id: Int) = garageDao.deleteVehicleById(id)

    suspend fun saveDiagnosisRecord(record: DiagnosticHistoryEntity) {
        garageDao.insertHistory(record)
    }

    suspend fun deleteHistoryRecord(id: Int) = garageDao.deleteHistoryById(id)

    suspend fun clearHistory() = garageDao.clearAllHistory()
}
