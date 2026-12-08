package com.example.ternakku.view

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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.TeksAbu
import com.example.ternakku.viewmodel.LoginViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navigateToHome: () -> Unit,
    navigateToRegister: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: LoginViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val uiState = viewModel.uiStateLogin

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
            .verticalScroll(rememberScrollState())
    ) {
        // Pemandangan di bagian atas
        HeaderPemandangan(
            emoji = "🐄",
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp)
        )

        // Lembar putih membulat, sedikit menimpa pemandangan
        LembarPutih(modifier = Modifier.offset(y = (-28).dp)) {
            Text(
                text = "Kelola ternak\njadi lebih mudah",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "Masuk untuk mengelola katalog hewan ternakmu",
                style = MaterialTheme.typography.bodyMedium,
                color = TeksAbu,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(Modifier.height(24.dp))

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

            // Pesan error dari backend, misalnya "Password salah"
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
                teks = "Masuk",
                enabled = viewModel.isInputValid(),
                isLoading = uiState.isLoading,
                onClick = {
                    coroutineScope.launch {
                        if (viewModel.login()) navigateToHome()
                    }
                }
            )

            Spacer(Modifier.height(16.dp))

            Row(
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(text = "Belum punya akun? ", color = TeksAbu)
                Text(
                    text = "Daftar",
                    color = HijauUtama,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { navigateToRegister() }
                )
            }
        }
    }
}