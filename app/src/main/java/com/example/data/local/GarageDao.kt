package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface GarageDao {
    @Query("SELECT * FROM saved_vehicles ORDER BY createdAt DESC")
    fun getAllVehicles(): Flow<List<SavedVehicleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertVehicle(vehicle: SavedVehicleEntity): Long

    @Query("DELETE FROM saved_vehicles WHERE id = :id")
    suspend fun deleteVehicleById(id: Int)

    @Query("SELECT * FROM diagnostic_history ORDER BY timestamp DESC")
    fun getAllHistory(): Flow<List<DiagnosticHistoryEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHistory(record: DiagnosticHistoryEntity): Long

    @Query("DELETE FROM diagnostic_history WHERE id = :id")
    suspend fun deleteHistoryById(id: Int)

    @Query("DELETE FROM diagnostic_history")
    suspend fun clearAllHistory()

    // Maintenance Reminders
    @Query("SELECT * FROM maintenance_reminders ORDER BY dueAt ASC, id DESC")
    fun getAllReminders(): Flow<List<MaintenanceReminderEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReminder(reminder: MaintenanceReminderEntity): Long

    @Update
    suspend fun updateReminder(reminder: MaintenanceReminderEntity)

    @Query("DELETE FROM maintenance_reminders WHERE id = :id")
    suspend fun deleteReminderById(id: Int)

    // Car Expenses
    @Query("SELECT * FROM car_expenses ORDER BY dateMillis DESC")
    fun getAllExpenses(): Flow<List<CarExpenseEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: CarExpenseEntity): Long

    @Query("DELETE FROM car_expenses WHERE id = :id")
    suspend fun deleteExpenseById(id: Int)

    // Repair Shops
    @Query("SELECT * FROM repair_shops ORDER BY id DESC")
    fun getAllRepairShops(): Flow<List<RepairShopEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRepairShop(shop: RepairShopEntity): Long

    @Query("DELETE FROM repair_shops WHERE id = :id")
    suspend fun deleteRepairShopById(id: Int)
}
