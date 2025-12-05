package com.rinzel.data.storage

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "messages")
data class MessageEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0, // 自增主键
    val content: String,
    val role: String,
    val timestamp: Long
)