package com.example.examen_app.ui.screen.login

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.examen_app.ui.components.CustomButton
import com.example.examen_app.ui.components.CustomTextField
import com.example.examen_app.ui.components.SocialLoginButton
import com.example.examen_app.ui.theme.TextSecondary
import com.example.examen_app.ui.theme.PrimaryBlue
@Composable
fun LoginScreen(
    onNavigateToSignup: () -> Unit,
    onLoginSuccess: () -> Unit,
    viewModel: LoginViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .align(Alignment.Center),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título
            Text(
                text = "Login",
                style = MaterialTheme.typography.headlineLarge,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )

            Text(
                text = "Welcome back!",
                style = MaterialTheme.typography.titleLarge,
                color = MaterialTheme.colorScheme.onBackground,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Campo de Email
            CustomTextField(
                value = uiState.email,
                onValueChange = { viewModel.onEmailChange(it) },
                label = "Email",
                keyboardType = KeyboardType.Email,
                isError = uiState.emailError.isNotEmpty(),
                errorMessage = uiState.emailError,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Campo de Password
            CustomTextField(
                value = uiState.password,
                onValueChange = { viewModel.onPasswordChange(it) },
                label = "Password",
                isPassword = true,
                isError = uiState.passwordError.isNotEmpty(),
                errorMessage = uiState.passwordError,
                modifier = Modifier.padding(bottom = 8.dp)
            )

            // Forgot Password
            Text(
                text = "Forgot Password?",
                color = PrimaryBlue,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier
                    .align(Alignment.End)
                    .padding(bottom = 24.dp)
                    .clickable { /* Navegar a recuperación de contraseña */ }
            )

            // Botón Login
            CustomButton(
                text = "Login",
                onClick = { viewModel.onLoginClick(onLoginSuccess) },
                enabled = !uiState.isLoading,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            // Don't have an account?
            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.padding(bottom = 24.dp)
            ) {
                Text(
                    text = "Don't have an account? ",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Text(
                    text = "Signup",
                    style = MaterialTheme.typography.bodyMedium,
                    color = PrimaryBlue,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { onNavigateToSignup() }
                )
            }

            // Divider
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Divider(modifier = Modifier.weight(1f))
                Text(
                    text = "Or",
                    modifier = Modifier.padding(horizontal = 16.dp),
                    style = MaterialTheme.typography.bodyMedium,
                    color = TextSecondary
                )
                Divider(modifier = Modifier.weight(1f))
            }

            // Botones de Social Login
            // Nota: Necesitarás agregar los iconos en res/drawable
            // SocialLoginButton(
            //     text = "Login with Facebook",
            //     onClick = { viewModel.onFacebookLogin() },
            //     icon = R.drawable.ic_facebook,
            //     modifier = Modifier.padding(bottom = 12.dp)
            // )

            // SocialLoginButton(
            //     text = "Login with Google",
            //     onClick = { viewModel.onGoogleLogin() },
            //     icon = R.drawable.ic_google
            // )
        }

        // Loading indicator
        if (uiState.isLoading) {
            CircularProgressIndicator(
                modifier = Modifier.align(Alignment.Center)
            )
        }
    }
}
