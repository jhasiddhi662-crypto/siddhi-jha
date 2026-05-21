package com.example.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.*

@Database(
    entities = [
        CartItem::class,
        FavoriteRestaurant::class,
        TableBooking::class,
        OrderRecord::class
    ],
    version = 1,
    exportSchema = false
)
abstract class ZematoDatabase : RoomDatabase() {

    abstract fun zematoDao(): ZematoDao

    companion object {
        @Volatile
        private var INSTANCE: ZematoDatabase? = null

        fun getDatabase(context: Context): ZematoDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ZematoDatabase::class.java,
                    "zemato_database"
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
