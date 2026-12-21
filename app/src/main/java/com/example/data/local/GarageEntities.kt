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

@Entity(tableName = "maintenance_reminders")
data class MaintenanceReminderEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehicleNameFa: String,
    val type: String, // OIL, FILTER, INSURANCE, INSPECTION, TIMING_BELT, CUSTOM
    val titleFa: String,
    val intervalKm: Int,
    val intervalDays: Int,
    val lastDoneKm: Int,
    val lastDoneAt: Long,
    val dueAt: Long,
    val notesFa: String = ""
)

@Entity(tableName = "car_expenses")
data class CarExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val vehicleNameFa: String,
    val category: String, // FUEL, REPAIR, SERVICE, INSURANCE, OTHER
    val titleFa: String,
    val amountToman: Long,
    val yearMonthKey: String, // Jalali YYYY-MM
    val dateMillis: Long,
    val odometerKm: Int = 0,
    val noteFa: String = ""
)

@Entity(tableName = "repair_shops")
data class RepairShopEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val nameFa: String,
    val specialty: String, // MECHANIC, ELECTRICAL, SUSPENSION, OIL_TIRE, BODY_PAINT
    val phone: String,
    val addressFa: String,
    val noteFa: String = ""
)
