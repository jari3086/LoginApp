package com.example.loginapp.data.dao

import androidx.room.*
import com.example.loginapp.data.entity.User

@Dao
interface UserDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(user: User)

    // Login con usuario O email
    @Query("SELECT * FROM users WHERE (username = :identifier OR email = :identifier) AND password = :password LIMIT 1")
    suspend fun login(identifier: String, password: String): User?

    // Verificar si ya existe un usuario con ese email o username
    @Query("SELECT * FROM users WHERE username = :username OR email = :email LIMIT 1")
    suspend fun findUserByUsernameOrEmail(username: String, email: String): User?

    @Query("SELECT * FROM users")
    suspend fun getAllUsers(): List<User>
}

