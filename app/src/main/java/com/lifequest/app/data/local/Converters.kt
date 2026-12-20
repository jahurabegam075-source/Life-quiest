```kotlin
package com.lifequest.app.data.local

import androidx.room.TypeConverter
import com.lifequest.app.domain.model.EquipmentSlot
import com.lifequest.app.domain.model.ItemRarity
import com.lifequest.app.domain.model.QuestDifficulty
import com.lifequest.app.domain.model.QuestType
import com.lifequest.app.domain.model.StatType
import com.lifequest.app.domain.model.TransactionType

/**
 * Type converters allowing Room to persist enums cleanly as strings.
 */
class Converters {

    @TypeConverter
    fun fromStatType(value: StatType): String = value.name

    @TypeConverter
    fun toStatType(value: String): StatType = runCatching { StatType.valueOf(value) }.getOrDefault(StatType.FOC)

    @TypeConverter
    fun fromQuestDifficulty(value: QuestDifficulty): String = value.name

    @TypeConverter
    fun toQuestDifficulty(value: String): QuestDifficulty = runCatching { QuestDifficulty.valueOf(value) }.getOrDefault(QuestDifficulty.EASY)

    @TypeConverter
    fun fromQuestType(value: QuestType): String = value.name

    @TypeConverter
    fun toQuestType(value: String): QuestType = runCatching { QuestType.valueOf(value) }.getOrDefault(QuestType.DAILY)

    @TypeConverter
    fun fromEquipmentSlot(value: EquipmentSlot): String = value.name

    @TypeConverter
    fun toEquipmentSlot(value: String): EquipmentSlot = runCatching { EquipmentSlot.valueOf(value) }.getOrDefault(EquipmentSlot.RELIC)

    @TypeConverter
    fun fromItemRarity(value: ItemRarity): String = value.name

    @TypeConverter
    fun toItemRarity(value: String): ItemRarity = runCatching { ItemRarity.valueOf(value) }.getOrDefault(ItemRarity.COMMON)

    @TypeConverter
    fun fromTransactionType(value: TransactionType): String = value.name

    @TypeConverter
    fun toTransactionType(value: String): TransactionType = runCatching { TransactionType.valueOf(value) }.getOrDefault(TransactionType.QUEST_REWARD)
}
```
