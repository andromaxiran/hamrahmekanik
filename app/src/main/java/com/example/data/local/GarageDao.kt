package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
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
}
