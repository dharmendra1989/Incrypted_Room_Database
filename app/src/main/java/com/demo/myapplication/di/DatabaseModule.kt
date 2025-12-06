package com.demo.myapplication.di

import android.content.Context
import androidx.room.Room
import com.demo.myapplication.db.AppDatabase
import com.demo.myapplication.db.UserDao
import com.demo.myapplication.utils.SecureDBKeyManager
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import net.sqlcipher.database.SupportFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): AppDatabase {

        val passphrase = SecureDBKeyManager.getPassphrase(context)
        val factory = SupportFactory(passphrase)

        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "secure_room.db"
        ).openHelperFactory(factory) // this applies SQLCipher encryption
         .fallbackToDestructiveMigration()
         .build()
    }

    @Provides
    @Singleton
    fun provideUserDao(db: AppDatabase): UserDao = db.userDao()
}
