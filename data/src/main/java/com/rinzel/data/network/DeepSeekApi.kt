package com.rinzel.data.network

import com.rinzel.core.model.Message
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

// 请求体数据类
data class DeepSeekRequest(
    val model: String,
    val message: List<Message>,
    val maxTokens: Int = 500
)

// 响应体数据类
data class DeepSeekResponse(
    val response: String
)

interface DeepSeekApi {

    @POST("chat/completions")
    suspend fun sendMessage(
        @Header("Authorization") apiKey: String,
        @Body request: DeepSeekRequest
    ): DeepSeekResponse
}