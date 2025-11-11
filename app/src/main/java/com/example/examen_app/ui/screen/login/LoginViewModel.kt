package com.example.examen_app.ui.screen.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_app.data.validation.ValidationUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val emailError: String = "",
    val passwordError: String = "",
    val isLoading: Boolean = false
)

class LoginViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState: StateFlow<LoginUiState> = _uiState.asStateFlow()

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, emailError = "") }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, passwordError = "") }
    }

    fun onLoginClick(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val emailValidation = ValidationUtils.validateEmail(_uiState.value.email)
            val passwordValidation = ValidationUtils.validatePassword(_uiState.value.password)

            if (!emailValidation.isValid || !passwordValidation.isValid) {
                _uiState.update {
                    it.copy(
                        emailError = emailValidation.errorMessage,
                        passwordError = passwordValidation.errorMessage
                    )
                }
                return@launch
            }

            // Aquí iría la lógica de autenticación real
            _uiState.update { it.copy(isLoading = true) }

            // Simulación de login exitoso
            kotlinx.coroutines.delay(1000)
            _uiState.update { it.copy(isLoading = false) }
            onSuccess()
        }
    }

    fun onFacebookLogin() {
        // Implementar login con Facebook
    }

    fun onGoogleLogin() {
        // Implementar login con Google
    }
}