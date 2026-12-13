package com.ilham.di

import com.ilham.data.repository.NewsRepositoryImpl
import com.ilham.domain.repository.NewsRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    abstract fun bindRepository(impl: NewsRepositoryImpl): NewsRepository

}