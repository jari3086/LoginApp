package com.example.loginapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.loginapp.data.db.AppDatabase
import com.example.loginapp.data.entity.User
import com.example.loginapp.data.repository.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class AuthViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getDatabase(application)
    private val repository = UserRepository(db.userDao())

    private val _isLoggedIn = MutableStateFlow(false)
    val isLoggedIn: StateFlow<Boolean> = _isLoggedIn

    private val _users = MutableStateFlow<List<User>>(emptyList())
    val users: StateFlow<List<User>> = _users

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    fun login(identifier: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val user = repository.login(identifier, password)
            if (user != null) {
                _isLoggedIn.value = true
                _errorMessage.value = null  // limpiar error anterior
                loadUsers()
                onResult(true)
            } else {
                _errorMessage.value = "Usuario o contraseña incorrectos"
                onResult(false)
            }
        }
    }

    fun register(username: String, email: String, password: String, onResult: (Boolean) -> Unit) {
        viewModelScope.launch {
            val success = repository.register(username, email, password)
            if (success) {
                _isLoggedIn.value = true
                _errorMessage.value = null
                loadUsers()
            } else {
                _errorMessage.value = "El usuario o email ya está registrado"
            }
            onResult(success)
        }
    }

    fun loadUsers() {
        viewModelScope.launch {
            _users.value = repository.getAllUsers()
        }
    }

    fun clearError() {
        _errorMessage.value = null
    }

    fun logout() {
        _isLoggedIn.value = false
    }
}