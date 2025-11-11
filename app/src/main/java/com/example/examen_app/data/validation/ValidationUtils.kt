package com.example.examen_app.data.validation

object ValidationUtils {

    fun validateEmail(email: String): ValidationResult {
        return when {
            email.isEmpty() -> ValidationResult(false, "El email es requerido")
            !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches() ->
                ValidationResult(false, "El correo electrónico no es válido")
            else -> ValidationResult(true, "")
        }
    }

    fun validatePassword(password: String): ValidationResult {
        return when {
            password.isEmpty() -> ValidationResult(false, "La contraseña es requerida")
            password.length < 6 ->
                ValidationResult(false, "La contraseña debe tener al menos 6 caracteres")
            else -> ValidationResult(true, "")
        }
    }

    fun validateName(name: String): ValidationResult {
        return when {
            name.isEmpty() -> ValidationResult(false, "El nombre es requerido")
            name.length < 2 ->
                ValidationResult(false, "El nombre debe tener al menos 2 caracteres")
            else -> ValidationResult(true, "")
        }
    }

    fun validateConfirmPassword(password: String, confirmPassword: String): ValidationResult {
        return when {
            confirmPassword.isEmpty() ->
                ValidationResult(false, "La confirmación es requerida")
            password != confirmPassword ->
                ValidationResult(false, "Las contraseñas no coinciden")
            else -> ValidationResult(true, "")
        }
    }
}

data class ValidationResult(
    val isValid: Boolean,
    val errorMessage: String
)