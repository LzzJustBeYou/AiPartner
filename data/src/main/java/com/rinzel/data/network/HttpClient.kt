package com.rinzel.data.network

interface HttpClient {
    fun <T> createService(serviceClass: Class<T>): T
}