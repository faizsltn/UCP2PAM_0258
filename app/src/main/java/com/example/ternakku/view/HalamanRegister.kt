package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.TeksAbu
import com.example.ternakku.viewmodel.PenyediaViewModel
import com.example.ternakku.viewmodel.RegisterViewModel
import kotlinx.coroutines.launch

@Composable
fun RegisterScreen(
    navigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: RegisterViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    val uiState = viewModel.uiStateRegister

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        HeaderPemandangan(
            emoji = "🐐",
            modifier = Modifier
                .fillMaxWidth()
                .height(230.dp)
        )

        LembarPutih(modifier = Modifier.offset(y = (-28).dp)) {
            Text(
                text = "Buat akun baru",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Daftar untuk mulai mencatat hewan ternakmu",
                style = MaterialTheme.typography.bodyMedium,
                color = TeksAbu,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

            KolomInput(
                value = uiState.username,
                onValueChange = viewModel::updateUsername,
                label = "Username",
                placeholder = "minimal 3 karakter, tanpa spasi"
            )
            Spacer(Modifier.height(12.dp))
            KolomInput(
                value = uiState.email,
                onValueChange = viewModel::updateEmail,
                label = "Email",
                placeholder = "contoh@gmail.com",
                keyboardType = KeyboardType.Email
            )
            Spacer(Modifier.height(12.dp))
            KolomInput(
                value = uiState.password,
                onValueChange = viewModel::updatePassword,
                label = "Password",
                keyboardType = KeyboardType.Password,
                isPassword = true
            )
            Text(
                text = "Minimal 8 karakter",
                style = MaterialTheme.typography.bodySmall,
                color = TeksAbu,
                modifier = Modifier.padding(start = 8.dp, top = 4.dp)
            )

            if (uiState.pesanError != null) {
                Spacer(Modifier.height(12.dp))
                Text(
                    text = uiState.pesanError,
                    color = MaterialTheme.colorScheme.error,
                    style = MaterialTheme.typography.bodySmall
                )
            }

            Spacer(Modifier.height(24.dp))

            TombolUtama(
                teks = "Daftar",
                enabled = viewModel.isInputValid(),
                isLoading = uiState.isLoading,
                onClick = {
                    coroutineScope.launch {
                        if (viewModel.register()) {
                            Toast.makeText(
                                context,
                                "Registrasi berhasil, silakan login",
                                Toast.LENGTH_SHORT
                            ).show()
                            navigateToLogin()
                        }
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Sudah punya akun? ", color = TeksAbu)
                Text(
                    text = "Masuk",
                    color = HijauUtama,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { navigateToLogin() }
                )
            }
        }
    }
}