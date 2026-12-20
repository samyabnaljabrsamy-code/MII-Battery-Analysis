
package com.mii.batteryanalysis.data

import kotlinx.coroutines.flow.Flow

class MiiRepository(
    private val testDao: TestDao,
    private val readingDao: ReadingDao
) {

    // Saved tests
    val allTests: Flow<List<TestEntity>> =
        testDao.getAllTests()

    fun searchTests(query: String): Flow<List<TestEntity>> =
        testDao.searchTests(query)

    suspend fun getTest(testId: Long): TestEntity? =
        testDao.getTestById(testId)

    suspend fun saveTest(test: TestEntity): Long =
        testDao.insertTest(test)

    suspend fun updateTest(test: TestEntity) {
        testDao.updateTest(test)
    }

    suspend fun deleteTest(test: TestEntity) {
        testDao.deleteTest(test)
    }

    // Readings
    fun getReadings(testId: Long): Flow<List<ReadingEntity>> =
        readingDao.getReadingsForTest(testId)

    suspend fun getReading(readingId: Long): ReadingEntity? =
        readingDao.getReadingById(readingId)

    suspend fun saveReading(reading: ReadingEntity): Long =
        readingDao.insertReading(reading)

    suspend fun updateReading(reading: ReadingEntity) {
        readingDao.updateReading(reading)
    }

    suspend fun deleteReading(reading: ReadingEntity) {
        readingDao.deleteReading(reading)
    }

    suspend fun getNextReadingNumber(testId: Long): Int =
        readingDao.getNextReadingNumber(testId)

    suspend fun getReadingCount(testId: Long): Int =
        readingDao.getReadingCount(testId)
}
