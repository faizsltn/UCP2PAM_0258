package com.example.ternakku.view

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ternakku.R
import com.example.ternakku.ui.theme.CoklatTua
import com.example.ternakku.ui.theme.GarisLembut
import com.example.ternakku.ui.theme.HijauMuda
import com.example.ternakku.ui.theme.HijauTerang
import com.example.ternakku.ui.theme.HijauTua
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.KuningHangat
import com.example.ternakku.ui.theme.LangitBiru
import com.example.ternakku.ui.theme.LangitMuda
import com.example.ternakku.ui.theme.OranyeMuda
import com.example.ternakku.ui.theme.OranyeTua
import java.text.NumberFormat
import java.util.Locale

// Warna tambahan untuk ilustrasi
private val MerahLumbung = Color(0xFFC0504D)
private val CoklatAtap = Color(0xFF7B4A2E)
private val CoklatBatang = Color(0xFF8D6E63)

/* ===================== TOP BAR ===================== */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TernakTopAppBar(
    title: String,
    canNavigateBack: Boolean,
    modifier: Modifier = Modifier,
    navigateUp: () -> Unit = {},
    actions: @Composable RowScope.() -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = { Text(text = title, fontWeight = FontWeight.SemiBold) },
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(
                    onClick = navigateUp,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .background(Color.White, CircleShape)
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = stringResource(R.string.back)
                    )
                }
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color.Transparent
        )
    )
}

/* ============ PEMANDANGAN (Login, Register, Detail) ============ */
@Composable
fun HeaderPemandangan(
    modifier: Modifier = Modifier,
    emoji: String? = null
) {
    Box(
        modifier = modifier.background(
            Brush.verticalGradient(listOf(LangitBiru, LangitMuda))
        )
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            // Matahari
            drawCircle(KuningHangat, radius = w * 0.08f, center = Offset(w * 0.82f, h * 0.22f))
            // Awan
            drawOval(Color.White, topLeft = Offset(w * 0.08f, h * 0.15f), size = Size(w * 0.22f, h * 0.08f))
            drawOval(Color.White, topLeft = Offset(w * 0.50f, h * 0.10f), size = Size(w * 0.16f, h * 0.06f))
            // Bukit belakang
            drawOval(HijauTerang, topLeft = Offset(-w * 0.2f, h * 0.55f), size = Size(w * 0.9f, h * 0.7f))
            drawOval(HijauTerang, topLeft = Offset(w * 0.35f, h * 0.50f), size = Size(w * 0.95f, h * 0.8f))
            // Bukit depan
            drawOval(HijauUtama, topLeft = Offset(-w * 0.1f, h * 0.75f), size = Size(w * 1.2f, h * 0.6f))
        }
        if (emoji != null) {
            Text(
                text = emoji,
                fontSize = 80.sp,
                modifier = Modifier
                    .align(Alignment.Center)
                    .offset(y = 8.dp)
            )
        }
    }
}
