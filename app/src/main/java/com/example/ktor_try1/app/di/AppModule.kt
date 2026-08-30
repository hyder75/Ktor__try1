package com.example.ktor_try1.app.di

import com.example.ktor_try1.app.data.remote.UserRemoteDataSource
import com.example.ktor_try1.app.data.remote.UserRemoteDataSourceImpl
import com.example.ktor_try1.app.data.repository.UserRepositoryImpl
import com.example.ktor_try1.app.domain.repository.UserRepository
import com.example.ktor_try1.app.domain.use_case.GetUsersUseCase
import com.example.ktor_try1.app.presentation.logic.UserViewModel
import com.example.ktor_try1.core.data.network.client
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val appModule = module {

    single { client }

    singleOf(::UserRepositoryImpl)  bind UserRepository::class
    singleOf(::UserRemoteDataSourceImpl)  bind UserRemoteDataSource::class
    single<UserRemoteDataSource> { UserRemoteDataSourceImpl(get()) }

    single<UserRepository> { UserRepositoryImpl(get()) }

    factory { GetUsersUseCase(get()) }

    viewModel { UserViewModel(get()) }
}