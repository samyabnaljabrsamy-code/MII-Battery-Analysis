
package com.mii.batteryanalysis.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tests")
data class TestEntity(

    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    // Test identification
    val testName: String,

    // Test date stored as timestamp
    val testDate: Long,

    // Battery identification
    val batteryNumber: String,
    val batteryName: String,
    val batteryType: String,

    // Stage number
    val stageNumber: Int,

    // Record creation and update times
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
