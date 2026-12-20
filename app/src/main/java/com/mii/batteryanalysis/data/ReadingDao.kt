
package com.mii.batteryanalysis.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface ReadingDao {

    // Add a new reading
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertReading(reading: ReadingEntity): Long

    // Get all readings for one test
    @Query("""
        SELECT * FROM readings
        WHERE testId = :testId
        ORDER BY readingNumber ASC
    """)
    fun getReadingsForTest(testId: Long): Flow<List<ReadingEntity>>

    // Get one reading by ID
    @Query("""
        SELECT * FROM readings
        WHERE id = :readingId
        LIMIT 1
    """)
    suspend fun getReadingById(readingId: Long): ReadingEntity?

    // Get the next reading number
    @Query("""
        SELECT COALESCE(MAX(readingNumber), 0) + 1
        FROM readings
        WHERE testId = :testId
    """)
    suspend fun getNextReadingNumber(testId: Long): Int

    // Count readings in one test
    @Query("""
        SELECT COUNT(*) FROM readings
        WHERE testId = :testId
    """)
    suspend fun getReadingCount(testId: Long): Int

    // Update an existing reading
    @Update
    suspend fun updateReading(reading: ReadingEntity)

    // Delete one reading
    @Delete
    suspend fun deleteReading(reading: ReadingEntity)

    // Delete all readings for one test
    @Query("DELETE FROM readings WHERE testId = :testId")
    suspend fun deleteAllReadingsForTest(testId: Long)
}
