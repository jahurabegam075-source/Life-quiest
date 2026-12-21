```kotlin
package com.lifequest.app.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.lifequest.app.data.local.entity.CharacterEntity
import com.lifequest.app.data.local.entity.InventoryItemEntity
import com.lifequest.app.data.local.entity.ItemEntity
import com.lifequest.app.data.local.entity.QuestEntity
import com.lifequest.app.data.local.entity.RoutineEntity
import com.lifequest.app.data.local.entity.RoutineLogEntity
import com.lifequest.app.data.local.entity.TransactionLogEntity
import com.lifequest.app.domain.model.EquipmentSlot
import com.lifequest.app.domain.model.QuestType
import kotlinx.coroutines.flow.Flow

@Dao
interface CharacterDao {
    @Query("SELECT * FROM characters WHERE id = 1 LIMIT 1")
    fun observeCharacter(): Flow<CharacterEntity?>

    @Query("SELECT * FROM characters WHERE id = 1 LIMIT 1")
    suspend fun getCharacter(): CharacterEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertCharacter(character: CharacterEntity)
}

@Dao
interface QuestDao {
    @Query("SELECT * FROM quests ORDER BY isCompleted ASC, isRewardClaimed ASC, id DESC")
    fun observeAllQuests(): Flow<List<QuestEntity>>

    @Query("SELECT * FROM quests WHERE type = :type ORDER BY isCompleted ASC, id DESC")
    fun observeQuestsByType(type: QuestType): Flow<List<QuestEntity>>

    @Query("SELECT * FROM quests WHERE id = :questId LIMIT 1")
    suspend fun getQuestById(questId: Long): QuestEntity?

    @Query("SELECT COUNT(*) FROM quests")
    suspend fun getQuestCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuest(quest: QuestEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuests(quests: List<QuestEntity>)

    @Update
    suspend fun updateQuest(quest: QuestEntity)

    @Delete
    suspend fun deleteQuest(quest: QuestEntity)

    @Query("UPDATE quests SET isCompleted = 0, isRewardClaimed = 0, completedAt = NULL, claimedAt = NULL, dueEpochDay = :today WHERE type = :dailyType AND dueEpochDay < :today")
    suspend fun resetDailyQuests(dailyType: QuestType = QuestType.DAILY, today: Long)
}

@Dao
interface RoutineDao {
    @Query("SELECT * FROM routines WHERE isActive = 1 ORDER BY scheduledTime ASC")
    fun observeActiveRoutines(): Flow<List<RoutineEntity>>

    @Query("SELECT * FROM routines WHERE id = :id LIMIT 1")
    suspend fun getRoutineById(id: Long): RoutineEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutine(routine: RoutineEntity): Long

    @Update
    suspend fun updateRoutine(routine: RoutineEntity)

    @Delete
    suspend fun deleteRoutine(routine: RoutineEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRoutineLog(log: RoutineLogEntity)

    @Query("SELECT * FROM routine_logs ORDER BY timestamp DESC LIMIT 50")
    fun observeRecentRoutineLogs(): Flow<List<RoutineLogEntity>>

    @Query("UPDATE routines SET isCompletedToday = 0 WHERE lastCompletedEpochDay < :today")
    suspend fun resetDailyRoutines(today: Long)
}

@Dao
interface ShopInventoryDao {
    @Query("SELECT * FROM shop_items ORDER BY price ASC")
    fun observeShopItems(): Flow<List<ItemEntity>>

    @Query("SELECT * FROM shop_items WHERE id = :itemId LIMIT 1")
    suspend fun getItemById(itemId: String): ItemEntity?

    @Query("SELECT COUNT(*) FROM shop_items")
    suspend fun getShopItemCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertShopItems(items: List<ItemEntity>)

    @Query("SELECT * FROM inventory_items ORDER BY acquiredAt DESC")
    fun observeInventory(): Flow<List<InventoryItemEntity>>

    @Query("SELECT * FROM inventory_items WHERE itemId = :itemId LIMIT 1")
    suspend fun getInventoryItem(itemId: String): InventoryItemEntity?

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertInventoryItem(item: InventoryItemEntity)

    @Update
    suspend fun updateInventoryItem(item: InventoryItemEntity)

    @Query("""
        UPDATE inventory_items 
        SET isEquipped = 0 
        WHERE itemId IN (SELECT id FROM shop_items WHERE slot = :slot)
    """)
    suspend fun unequipSlot(slot: EquipmentSlot)

    @Query("""
        SELECT s.* FROM shop_items s 
        INNER JOIN inventory_items i ON s.id = i.itemId 
        WHERE i.isEquipped = 1
    """)
    fun observeEquippedItems(): Flow<List<ItemEntity>>

    @Query("""
        SELECT s.* FROM shop_items s 
        INNER JOIN inventory_items i ON s.id = i.itemId 
        WHERE i.isEquipped = 1
    """)
    suspend fun getEquippedItems(): List<ItemEntity>
}

@Dao
interface RewardHistoryDao {
    @Query("SELECT * FROM transaction_logs ORDER BY timestamp DESC LIMIT 100")
    fun observeRecentTransactions(): Flow<List<TransactionLogEntity>>

    @Query("SELECT * FROM transaction_logs WHERE epochDay >= :sinceEpochDay ORDER BY epochDay ASC")
    fun observeTransactionsSince(sinceEpochDay: Long): Flow<List<TransactionLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTransaction(log: TransactionLogEntity)

    @Query("SELECT COUNT(*) FROM transaction_logs")
    suspend fun getTransactionCount(): Int
}
```
