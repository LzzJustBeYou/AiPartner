package com.rinzel.core.repository

import com.rinzel.core.model.Message

interface Storage {
    suspend fun saveMessage(message: Message)
    suspend fun getRecentMessages(limit: Int = 10): List<Message>
}