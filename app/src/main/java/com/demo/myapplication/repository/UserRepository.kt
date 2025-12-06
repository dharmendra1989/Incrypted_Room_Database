package com.demo.myapplication.repository

import com.demo.myapplication.db.UserDao
import com.demo.myapplication.model.User
import jakarta.inject.Inject
import kotlinx.coroutines.flow.Flow

class UserRepository @Inject constructor(private val userDao: UserDao) {

    suspend fun insertUser(user: User) {
        userDao.insertUser(user)
    }

    fun getUsers(): Flow<List<User>> {
        return userDao.getUsers()
    }

}