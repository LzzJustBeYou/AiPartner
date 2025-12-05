package com.rinzel.core.model

import java.util.UUID

data class Message(
    val content: String,
    val role: Role,
)

enum class Role{
    USER,
    SYSTEM
}