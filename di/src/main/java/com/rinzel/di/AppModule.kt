package com.rinzel.di

import android.content.Context
import androidx.room.Room
import com.rinzel.core.ai.ChatManager
import com.rinzel.core.repository.NetworkService
import com.rinzel.core.repository.Storage
import com.rinzel.data.network.DeepSeekNetworkService
import com.rinzel.data.network.HttpClient
import com.rinzel.data.network.OkHttpClientImpl
import com.rinzel.data.platform.AndroidTTS
import com.rinzel.data.storage.ChatDatabase
import com.rinzel.data.storage.LocalStorage
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class AppModule {

    private val deepseekBaseUrl = "https://api.deepseek.com/"
    private val DEEPSEEK_API_KEY = "sk-999077045a72495a9741515409a01997"


    // ------------ 数据库 -----------
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): ChatDatabase {
        return Room.databaseBuilder(
            context,
            ChatDatabase::class.java,
            "chat.db"
        ).build()
    }

    // ------------ Storage -----------
    @Provides
    @Singleton
    fun provideStorage(database: ChatDatabase): Storage {
        return LocalStorage(database.messageDao())
    }

    // ------------ NetworkService -----------
    @Provides
    @Singleton
    fun provideNetworkService(httpClient: HttpClient): NetworkService {
        return DeepSeekNetworkService(DEEPSEEK_API_KEY, httpClient)
    }

    // ------------ ChatManager -----------
    @Provides
    @Singleton
    fun provideChatManager(storage: Storage, networkService: NetworkService): ChatManager {
        return ChatManager(storage, networkService)
    }

    // ---------- TTS ----------
    @Provides
    @Singleton
    fun provideTTS(@ApplicationContext context: Context): AndroidTTS {
        return AndroidTTS(context)
    }

    // ---------- HttpClient ---------
    @Provides
    @Singleton
    fun provideHttpClient(): HttpClient = OkHttpClientImpl(deepseekBaseUrl)

}