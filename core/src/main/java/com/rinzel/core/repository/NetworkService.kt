package com.rinzel.core.repository

import com.rinzel.core.model.Message

interface NetworkService {
    suspend fun sendMessage(context: List<Message>): String
}