package com.example.loginapp.data.repository

import com.example.loginapp.data.dao.UserDao
import com.example.loginapp.data.entity.User

class UserRepository(private val userDao: UserDao) {
    suspend fun register(username: String, email: String, password: String): Boolean {
        // Verificar si el usuario o email ya existen
        val existing = userDao.findUserByUsernameOrEmail(username, email)
        if (existing != null) return false
        userDao.insert(User(username = username, email = email, password = password))
        return true
    }

    suspend fun login(identifier: String, password: String): User? {
        return userDao.login(identifier, password)
    }

    suspend fun getAllUsers(): List<User> {
        return userDao.getAllUsers()
    }
}