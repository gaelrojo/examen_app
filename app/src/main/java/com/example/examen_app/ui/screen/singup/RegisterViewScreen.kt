package com.example.examen_app.ui.screen.singup

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.examen_app.data.validation.ValidationUtils
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SignupUiState(
    val name: String = "",
    val email: String = "",
    val password: String = "",
    val confirmPassword: String = "",
    val nameError: String = "",
    val emailError: String = "",
    val passwordError: String = "",
    val confirmPasswordError: String = "",
    val isLoading: Boolean = false
)

class SignupViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(SignupUiState())
    val uiState: StateFlow<SignupUiState> = _uiState.asStateFlow()

    fun onNameChange(name: String) {
        _uiState.update { it.copy(name = name, nameError = "") }
    }

    fun onEmailChange(email: String) {
        _uiState.update { it.copy(email = email, emailError = "") }
    }

    fun onPasswordChange(password: String) {
        _uiState.update { it.copy(password = password, passwordError = "") }
    }

    fun onConfirmPasswordChange(confirmPassword: String) {
        _uiState.update { it.copy(confirmPassword = confirmPassword, confirmPasswordError = "") }
    }

    fun onSignupClick(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val nameValidation = ValidationUtils.validateName(_uiState.value.name)
            val emailValidation = ValidationUtils.validateEmail(_uiState.value.email)
            val passwordValidation = ValidationUtils.validatePassword(_uiState.value.password)
            val confirmPasswordValidation = ValidationUtils.validateConfirmPassword(
                _uiState.value.password,
                _uiState.value.confirmPassword
            )

            if (!nameValidation.isValid ||
                !emailValidation.isValid ||
                !passwordValidation.isValid ||
                !confirmPasswordValidation.isValid) {

                _uiState.update {
                    it.copy(
                        nameError = nameValidation.errorMessage,
                        emailError = emailValidation.errorMessage,
                        passwordError = passwordValidation.errorMessage,
                        confirmPasswordError = confirmPasswordValidation.errorMessage
                    )
                }
                return@launch
            }

            // Aquí iría la lógica de registro real
            _uiState.update { it.copy(isLoading = true) }

            // Simulación de registro exitoso
            kotlinx.coroutines.delay(1000)
            _uiState.update { it.copy(isLoading = false) }
            onSuccess()
        }
    }

    fun onFacebookSignup() {
        // Implementar registro con Facebook
    }

    fun onGoogleSignup() {
        // Implementar registro con Google
    }
}
