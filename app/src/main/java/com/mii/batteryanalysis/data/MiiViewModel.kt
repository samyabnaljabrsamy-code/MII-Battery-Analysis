
package com.mii.batteryanalysis.data

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.mii.batteryanalysis.core.MiiCalculator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MiiViewModel(application: Application) :
    AndroidViewModel(application) {

    private val database =
        MiiDatabase.getDatabase(application)

    private val repository = MiiRepository(
        database.testDao(),
        database.readingDao()
    )

    // All saved tests
    val allTests: StateFlow<List<TestEntity>> =
        repository.allTests.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )

    // Readings of the selected test
    private val _readings =
        MutableStateFlow<List<ReadingEntity>>(emptyList())

    val readings: StateFlow<List<ReadingEntity>> =
        _readings.asStateFlow()

    // Load readings for a selected test
    fun loadReadings(testId: Long) {
        viewModelScope.launch {
            repository.getReadings(testId).collect {
                _readings.value = it
            }
        }
    }

    // Create and save a new test
    fun saveTest(
        test: TestEntity,
        onSaved: (Long) -> Unit = {}
    ) {
        viewModelScope.launch {
            val id = repository.saveTest(test)
            onSaved(id)
        }
    }

    // Update test information
    fun updateTest(test: TestEntity) {
        viewModelScope.launch {
            repository.updateTest(test)
        }
    }

    // Delete a test and its readings
    fun deleteTest(test: TestEntity) {
        viewModelScope.launch {
            repository.deleteTest(test)
        }
    }

    // Calculate and save an MII reading
    fun calculateAndSaveReading(
        testId: Long,
        v0: Double,
        r0: Double,
        current: Double,
        iref: Double,
        baseB: Double,
        temperatureCelsius: Double,
        measuredVoltage: Double? = null,
        onSaved: (Long) -> Unit = {}
    ) {
        viewModelScope.launch {

            val result = MiiCalculator.calculate(
                v0 = v0,
                r0 = r0,
                current = current,
                iref = iref,
                baseB = baseB,
                temperatureCelsius = temperatureCelsius,
                measuredVoltage = measuredVoltage
            )

            val readingNumber =
                repository.getNextReadingNumber(testId)

            val reading = ReadingEntity(
                testId = testId,
                readingNumber = readingNumber,
                v0 = v0,
                r0 = r0,
                current = current,
                iref = iref,
                baseB = baseB,
                correctedB = result.correctedB,
                temperatureCelsius = temperatureCelsius,
                effectiveResistance = result.effectiveResistance,
                predictedVoltage = result.predictedVoltage,
                measuredVoltage = measuredVoltage,
                absoluteError = result.absoluteError
            )

            val id = repository.saveReading(reading)
            onSaved(id)
        }
    }

    // Update a saved reading
    fun updateReading(reading: ReadingEntity) {
        viewModelScope.launch {
            repository.updateReading(reading)
        }
    }

    // Delete a saved reading
    fun deleteReading(reading: ReadingEntity) {
        viewModelScope.launch {
            repository.deleteReading(reading)
        }
    }

    // Get the number of readings in a test
    fun getReadingCount(
        testId: Long,
        onResult: (Int) -> Unit
    ) {
        viewModelScope.launch {
            onResult(repository.getReadingCount(testId))
        }
    }
}
