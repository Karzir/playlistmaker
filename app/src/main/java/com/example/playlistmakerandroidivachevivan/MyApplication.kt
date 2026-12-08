package com.example.playlistmakerandroidivachevivan

import android.app.Application
import com.example.playlistmakerandroidivachevivan.data.di.repositoryModule
import com.example.playlistmakerandroidivachevivan.ui.view_model.SearchViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(repositoryModule, viewModelModule)
        }
    }
}

private val viewModelModule = module {
    viewModel { SearchViewModel(get()) }
}