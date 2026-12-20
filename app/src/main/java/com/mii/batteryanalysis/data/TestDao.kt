
package com.mii.batteryanalysis.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TestDao {

    // Save a new test
    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertTest(test: TestEntity): Long

    // Get all saved tests, newest first
    @Query("SELECT * FROM tests ORDER BY createdAt DESC")
    fun getAllTests(): Flow<List<TestEntity>>

    // Get one test by ID
    @Query("SELECT * FROM tests WHERE id = :testId LIMIT 1")
    suspend fun getTestById(testId: Long): TestEntity?

    // Search tests by name or battery information
    @Query("""
        SELECT * FROM tests
        WHERE testName LIKE '%' || :searchQuery || '%'
        OR batteryName LIKE '%' || :searchQuery || '%'
        OR batteryNumber LIKE '%' || :searchQuery || '%'
        ORDER BY createdAt DESC
    """)
    fun searchTests(searchQuery: String): Flow<List<TestEntity>>

    // Update test information
    @Update
    suspend fun updateTest(test: TestEntity)

    // Delete a test and its related readings
    @Delete
    suspend fun deleteTest(test: TestEntity)
}
