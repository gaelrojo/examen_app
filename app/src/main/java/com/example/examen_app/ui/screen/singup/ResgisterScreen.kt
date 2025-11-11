package com.example.examen_app.ui.screen.singup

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

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignupScreen(
    onNavigateBack: () -> Unit,
    onSignupSuccess: () -> Unit,
    viewModel: SignupViewModel = viewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {},
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(top = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Título
                Text(
                    text = "Create your account",
                    style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                )

                Text(
                    text = "Signup",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(bottom = 32.dp)
                )

                // Campo de Name
                CustomTextField(
                    value = uiState.name,
                    onValueChange = { viewModel.onNameChange(it) },
                    label = "Name",
                    isError = uiState.nameError.isNotEmpty(),
                    errorMessage = uiState.nameError,
                    modifier = Modifier.padding(bottom = 16.dp)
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
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Campo de Confirm Password
                CustomTextField(
                    value = uiState.confirmPassword,
                    onValueChange = { viewModel.onConfirmPasswordChange(it) },
                    label = "Confirm Password",
                    isPassword = true,
                    isError = uiState.confirmPasswordError.isNotEmpty(),
                    errorMessage = uiState.confirmPasswordError,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

                // Botón Signup
                CustomButton(
                    text = "Signup",
                    onClick = { viewModel.onSignupClick(onSignupSuccess) },
                    enabled = !uiState.isLoading,
                    modifier = Modifier.padding(bottom = 24.dp)
                )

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

                // Botones de Social Signup
                // Nota: Necesitarás agregar los iconos en res/drawable
                // SocialLoginButton(
                //     text = "Login with Facebook",
                //     onClick = { viewModel.onFacebookSignup() },
                //     icon = R.drawable.ic_facebook,
                //     modifier = Modifier.padding(bottom = 12.dp)
                // )

                // SocialLoginButton(
                //     text = "Login with Google",
                //     onClick = { viewModel.onGoogleSignup() },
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
}
