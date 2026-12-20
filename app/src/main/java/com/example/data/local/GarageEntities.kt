package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_vehicles")
data class SavedVehicleEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val profileId: String,
    val nicknameFa: String,
    val year: String,
    val mileageKm: Int,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "diagnostic_history")
data class DiagnosticHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehicleNameFa: String,
    val categoryTitleFa: String,
    val topCauseTitleFa: String,
    val confidencePercent: Int,
    val urgencyName: String,
    val answeredSummaryFa: String,
    val causeId: String,
    val timestamp: Long = System.currentTimeMillis()
)
