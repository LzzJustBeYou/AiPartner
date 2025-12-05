package com.rinzel.core.ai

import com.rinzel.core.model.Message
import com.rinzel.core.model.Role
import com.rinzel.core.repository.NetworkService
import com.rinzel.core.repository.Storage

class ChatManager(
    private val storage: Storage,
    private val networkService: NetworkService,
    private val maxContent: Int = 10
) {

    // 获取聊天上下文
    private suspend fun getContext(): List<Message> {
        val messages = storage.getRecentMessages(maxContent)
        return messages.takeLast(maxContent)
    }

    // 用户发送消息
    suspend fun sendMessage(userText: String): Message {
        storage.saveMessage(Message(
            content = userText,
            role = Role.USER
        ))
        val aiText = networkService.sendMessage(getContext())
        val aiMessage = Message(
            content = aiText,
            role = Role.SYSTEM
        )

        storage.saveMessage(aiMessage)
        return aiMessage
    }

    // 获取最近聊天记录
    suspend fun getRecentMessages(limit: Int = 50): List<Message> {
        return storage.getRecentMessages(limit)
    }
}