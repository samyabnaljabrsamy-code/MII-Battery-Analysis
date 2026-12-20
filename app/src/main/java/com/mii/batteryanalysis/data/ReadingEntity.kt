
package com.mii.batteryanalysis.data

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "readings",
    foreignKeys = [
        ForeignKey(
            entity = TestEntity::class,
            parentColumns = ["id"],
            childColumns = ["testId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["testId"])]
)
data class ReadingEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // Link to parent test
    val testId: Long,

    // Reading sequence number inside the test
    val readingNumber: Int,

    // MII input values
    val v0: Double,
    val r0: Double,
    val current: Double,
    val iref: Double,

    // Calibration and temperature
    val baseB: Double,
    val correctedB: Double,
    val temperatureCelsius: Double,

    // Calculated MII results
    val effectiveResistance: Double,
    val predictedVoltage: Double,

    // Measured voltage and absolute error
    val measuredVoltage: Double?,
    val absoluteError: Double?,

    // Reading timestamp
    val recordedAt: Long = System.currentTimeMillis()
)
