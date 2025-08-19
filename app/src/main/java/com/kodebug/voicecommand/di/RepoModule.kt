package com.kodebug.voicecommand.di

import com.kodebug.voicecommand.data.repositoryImpl.SystemControlRepositoryImpl
import com.kodebug.voicecommand.domain.repository.SystemControlRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton


@Module
@InstallIn(SingletonComponent::class)
abstract class RepoModule {

    @Binds
    @Singleton
    abstract fun bindSystemRepo(impl: SystemControlRepositoryImpl): SystemControlRepository
}