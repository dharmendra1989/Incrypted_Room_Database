package com.demo.myapplication.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.demo.myapplication.model.User

@Database(entities = [User::class], version = 1)
abstract class AppDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
}