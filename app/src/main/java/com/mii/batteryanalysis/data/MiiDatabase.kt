
package com.mii.batteryanalysis.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(
    entities = [
        TestEntity::class,
        ReadingEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MiiDatabase : RoomDatabase() {

    abstract fun testDao(): TestDao

    abstract fun readingDao(): ReadingDao

    companion object {

        @Volatile
        private var INSTANCE: MiiDatabase? = null

        fun getDatabase(context: Context): MiiDatabase {

            return INSTANCE ?: synchronized(this) {

                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MiiDatabase::class.java,
                    "mii_battery_database"
                ).build()

                INSTANCE = instance

                instance
            }
        }
    }
}
