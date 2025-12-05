package com.rinzel.data.storage

import com.rinzel.core.model.Message
import com.rinzel.core.model.Role
import com.rinzel.core.repository.Storage

class LocalStorage(private val dao: MessageDao) : Storage {
    override suspend fun saveMessage(message: Message) {
        dao.insert(
            MessageEntity(
                content = message.content,
                role = message.role.name,
                timestamp = System.currentTimeMillis()
            )
        )
    }

    override suspend fun getRecentMessages(limit: Int): List<Message> {
        return dao.getRecentMessages(limit).map {
            Message(
                content = it.content,
                role = Role.valueOf(it.role),
            )
        }
    }

}