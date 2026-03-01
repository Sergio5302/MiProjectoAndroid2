package com.example.miprojectoandroid.presentation.viewmodel


import android.util.Patterns
import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

class RegisterScreenViewModel : ViewModel() {
    private val _usernameError = MutableStateFlow<String?>(null)
    val usernameError: StateFlow<String?> = _usernameError

    private val _confirmPasswordError = MutableStateFlow<String?>(null)
    val confirmPasswordError: StateFlow<String?> = _confirmPasswordError

    private val _emailError = MutableStateFlow<String?>(null)
    val emailError: StateFlow<String?> = _emailError

    private val _passwordError = MutableStateFlow<String?>(null)
    val passwordError: StateFlow<String?> = _passwordError
    private val _username = MutableStateFlow("")
    val username: StateFlow<String> = _username

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword


    private fun validateEmail(email: String) {
        _emailError.value = when {
            email.isBlank() -> "El correo es obligatorio"
            !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> "Correo no válido"
            else -> null
        }
    }

    private fun validateUsername(username: String) {
        _usernameError.value = when {
            username.isBlank() -> "El nombre es obligatorio"
            username.length < 3 -> "Mínimo 3 caracteres"
            else -> null
        }
    }

    private fun validateConfirmPassword(confirmPassword: String) {
        _confirmPasswordError.value = when {
            confirmPassword.isBlank() -> "La confirmación no puede estar vacía"
            confirmPassword != _password.value -> "Las contraseñas no coinciden"
            else -> null
        }
    }

    private fun validatePassword(password: String) {
        _passwordError.value = when {
            password.isBlank() -> "La contraseña no puede estar vacía"
            password.length < 8 -> "Mínimo 8 caracteres"
            else -> null
        }
    }

    fun setUsername(username: String) {
        _username.value = username
        validateUsername(username)
    }

    fun setEmail(email: String) {
        _email.value = email
        validateEmail(email)
    }

    fun setConfirmPassword(confirmPassword: String) {
        _confirmPassword.value = confirmPassword
        validateConfirmPassword(confirmPassword)
    }

    fun setPassword(password: String) {
        _password.value = password
        validatePassword(password)
        if (_confirmPassword.value.isNotEmpty()) {
            validateConfirmPassword(_confirmPassword.value)
        }
    }
}