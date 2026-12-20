```kotlin
package com.lifequest.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lifequest.app.data.local.dao.CharacterDao
import com.lifequest.app.data.local.dao.QuestDao
import com.lifequest.app.data.local.dao.RewardHistoryDao
import com.lifequest.app.data.local.dao.RoutineDao
import com.lifequest.app.data.local.dao.ShopInventoryDao
import com.lifequest.app.data.local.entity.CharacterEntity
import com.lifequest.app.data.local.entity.InventoryItemEntity
import com.lifequest.app.data.local.entity.ItemEntity
import com.lifequest.app.data.local.entity.QuestEntity
import com.lifequest.app.data.local.entity.RoutineEntity
import com.lifequest.app.data.local.entity.RoutineLogEntity
import com.lifequest.app.data.local.entity.TransactionLogEntity

/**
 * Offline-first Room Database for LIFE QUEST.
 * Uses singleton pattern to guarantee single DB instance across the app.
 */
@Database(
    entities = [
        CharacterEntity::class,
        QuestEntity::class,
        RoutineEntity::class,
        RoutineLogEntity::class,
        ItemEntity::class,
        InventoryItemEntity::class,
        TransactionLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class LifeQuestDatabase : RoomDatabase() {

    abstract fun characterDao(): CharacterDao
    abstract fun questDao(): QuestDao
    abstract fun routineDao(): RoutineDao
    abstract fun shopInventoryDao(): ShopInventoryDao
    abstract fun rewardHistoryDao(): RewardHistoryDao

    companion object {
        @Volatile
        private var INSTANCE: LifeQuestDatabase? = null

        fun getInstance(context: Context): LifeQuestDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LifeQuestDatabase::class.java,
                    "life_quest.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
```
