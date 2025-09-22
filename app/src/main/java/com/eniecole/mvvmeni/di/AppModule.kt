package com.eniecole.mvvmeni.di

import com.eniecole.mvvmeni.model.BooksRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    @Provides
    @Singleton
    fun provideBooksRepository(): BooksRepository {
        return BooksRepository()
    }
}