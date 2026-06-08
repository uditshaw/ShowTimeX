package com.showtimex.core.database.di

import android.content.Context
import androidx.room.Room
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    private const val DATABASE_NAME = "showtimex_database"

    // Database and DAOs will be provided here in future phases
    // Example:
    // @Provides
    // @Singleton
    // fun provideDatabase(@ApplicationContext context: Context): ShowTimeXDatabase {
    //     return Room.databaseBuilder(
    //         context,
    //         ShowTimeXDatabase::class.java,
    //         DATABASE_NAME
    //     ).build()
    // }
}
