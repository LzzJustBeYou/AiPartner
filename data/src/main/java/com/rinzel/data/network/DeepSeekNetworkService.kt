package com.rinzel.data.network

import com.rinzel.core.model.Message
import com.rinzel.core.repository.NetworkService

class DeepSeekNetworkService(private val API_KEY: String, private val httpClient: HttpClient) :
    NetworkService {

    private val service by lazy {
        httpClient.createService(DeepSeekApi::class.java)
    }

    override suspend fun sendMessage(context: List<Message>): String {
        return service.sendMessage(apiKey = "Bearer $API_KEY", request = DeepSeekRequest(
            model = "deepseek-chat",
            message = context,
            maxTokens = 500
        )).response
    }
}