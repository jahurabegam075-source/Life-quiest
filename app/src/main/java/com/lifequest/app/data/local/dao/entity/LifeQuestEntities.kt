```kotlin
package com.lifequest.app.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import com.lifequest.app.domain.model.EquipmentSlot
import com.lifequest.app.domain.model.ItemRarity
import com.lifequest.app.domain.model.QuestDifficulty
import com.lifequest.app.domain.model.QuestType
import com.lifequest.app.domain.model.StatType
import com.lifequest.app.domain.model.TransactionType

/**
 * Stores the single local player profile, character attributes, level, XP, and coins.
 */
@Entity(tableName = "characters")
data class CharacterEntity(
    @PrimaryKey val id: Int = 1,
    val username: String,
    val title: String = "Novice Adventurer",
    val avatarKey: String = "shadow_knight",
    val level: Int = 1,
    val currentXp: Long = 0L,
    val totalXpEarned: Long = 0L,
    val coins: Long = 50L,
    val totalCoinsEarned: Long = 50L,
    val strength: Int = 5,
    val intelligence: Int = 5,
    val vitality: Int = 5,
    val focus: Int = 5,
    val currentStreak: Int = 0,
    val totalQuestsCompleted: Int = 0,
    val lastActiveEpochDay: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Stores Daily, Weekly, and Custom RPG quests with anti-duplicate reward flags.
 */
@Entity(tableName = "quests")
data class QuestEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val description: String,
    val type: QuestType,
    val difficulty: QuestDifficulty,
    val statType: StatType,
    val xpReward: Int,
    val coinReward: Int,
    val isCompleted: Boolean = false,
    val isRewardClaimed: Boolean = false,
    val completedAt: Long? = null,
    val claimedAt: Long? = null,
    val dueEpochDay: Long = 0L,
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Stores recurring daily routines configured by the user.
 */
@Entity(tableName = "routines")
data class RoutineEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val description: String,
    val statType: StatType,
    val scheduledTime: String, // e.g., "07:00 AM"
    val xpReward: Int = 20,
    val coinReward: Int = 10,
    val isCompletedToday: Boolean = false,
    val lastCompletedEpochDay: Long = 0L,
    val streakCount: Int = 0,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
)

/**
 * Immutable history log for routine completions.
 */
@Entity(
    tableName = "routine_logs",
    foreignKeys = [
        ForeignKey(
            entity = RoutineEntity::class,
            parentColumns = ["id"],
            childColumns = ["routineId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("routineId")]
)
data class RoutineLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val routineId: Long,
    val routineTitle: String,
    val completedEpochDay: Long,
    val xpEarned: Int,
    val coinsEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)

/**
 * Catalog of virtual shop items & equipment.
 */
@Entity(tableName = "shop_items")
data class ItemEntity(
    @PrimaryKey val id: String,
    val name: String,
    val description: String,
    val slot: EquipmentSlot,
    val rarity: ItemRarity,
    val price: Long,
    val strBonus: Int = 0,
    val intBonus: Int = 0,
    val vitBonus: Int = 0,
    val focBonus: Int = 0,
    val xpMultiplierBonus: Float = 0f,
    val coinMultiplierBonus: Float = 0f,
    val iconKey: String
)

/**
 * Player-owned items and equipped state.
 */
@Entity(
    tableName = "inventory_items",
    foreignKeys = [
        ForeignKey(
            entity = ItemEntity::class,
            parentColumns = ["id"],
            childColumns = ["itemId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("itemId", unique = true)]
)
data class InventoryItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val itemId: String,
    val isEquipped: Boolean = false,
    val acquiredAt: Long = System.currentTimeMillis()
)

/**
 * Immutable ledger of every XP and Coin transaction for statistics and auditing.
 */
@Entity(tableName = "transaction_logs")
data class TransactionLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val type: TransactionType,
    val title: String,
    val xpDelta: Int,
    val coinDelta: Long,
    val epochDay: Long,
    val timestamp: Long = System.currentTimeMillis()
)
```
