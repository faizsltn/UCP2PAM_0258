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

/* ============ ILUSTRASI PETERNAKAN (kartu ringkasan Home) ============ */
@Composable
fun IlustrasiPeternakan(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.clip(RoundedCornerShape(20.dp))) {
        val w = size.width
        val h = size.height
        // Ukuran benda mengikuti sisi terpendek, supaya tidak gepeng / melar
        val u = minOf(w, h)

        // Langit
        drawRect(Brush.verticalGradient(listOf(LangitBiru, LangitMuda)))
        // Matahari
        drawCircle(KuningHangat, radius = u * 0.14f, center = Offset(w * 0.86f, h * 0.25f))
        // Awan
        drawOval(Color.White, topLeft = Offset(w * 0.08f, h * 0.12f), size = Size(u * 0.36f, u * 0.14f))
        drawOval(Color.White, topLeft = Offset(w * 0.45f, h * 0.08f), size = Size(u * 0.26f, u * 0.10f))
        // Bukit belakang
        drawOval(HijauTerang, topLeft = Offset(-w * 0.3f, h * 0.50f), size = Size(w * 1.0f, h * 0.8f))
        drawOval(HijauTerang, topLeft = Offset(w * 0.35f, h * 0.54f), size = Size(w * 1.0f, h * 0.8f))

        val tanah = h * 0.72f   // garis tempat lumbung & pohon berdiri

        // Lumbung (badan + atap + pintu)
        val lw = u * 0.36f
        val lh = u * 0.30f
        val lx = w * 0.60f - lw / 2
        val ly = tanah - lh
        drawRect(MerahLumbung, topLeft = Offset(lx, ly), size = Size(lw, lh))
        val atap = Path().apply {
            moveTo(lx - u * 0.04f, ly)
            lineTo(lx + lw / 2, ly - u * 0.18f)
            lineTo(lx + lw + u * 0.04f, ly)
            close()
        }
        drawPath(atap, CoklatAtap)
        drawRect(
            Color.White.copy(alpha = 0.9f),
            topLeft = Offset(lx + lw * 0.35f, ly + lh * 0.4f),
            size = Size(lw * 0.3f, lh * 0.6f)
        )

        // Pohon utama
        val px = w * 0.25f
        drawRect(CoklatBatang, topLeft = Offset(px - u * 0.03f, tanah - u * 0.24f), size = Size(u * 0.06f, u * 0.24f))
        drawCircle(HijauUtama, radius = u * 0.13f, center = Offset(px, tanah - u * 0.28f))
        drawCircle(HijauTua, radius = u * 0.09f, center = Offset(px + u * 0.08f, tanah - u * 0.22f))

        // Pohon kecil tambahan jika ilustrasi lebar
        if (w > h * 1.6f) {
            val px2 = w * 0.08f
            drawRect(CoklatBatang, topLeft = Offset(px2 - u * 0.02f, tanah - u * 0.16f), size = Size(u * 0.04f, u * 0.16f))
            drawCircle(HijauTua, radius = u * 0.09f, center = Offset(px2, tanah - u * 0.19f))
        }

        // Bukit depan
        drawOval(HijauUtama, topLeft = Offset(-w * 0.1f, tanah), size = Size(w * 1.2f, h * 0.6f))

        // Pagar kayu
        val pagarY = h * 0.82f
        drawLine(Color.White, Offset(0f, pagarY), Offset(w, pagarY), strokeWidth = u * 0.025f)
        drawLine(Color.White, Offset(0f, pagarY + u * 0.07f), Offset(w, pagarY + u * 0.07f), strokeWidth = u * 0.025f)
        var x = u * 0.06f
        while (x < w) {
            drawLine(
                Color.White,
                Offset(x, pagarY - u * 0.07f),
                Offset(x, pagarY + u * 0.13f),
                strokeWidth = u * 0.025f
            )
            x += u * 0.16f
        }
    }
}

/* ======== LEMBAR PUTIH MEMBULAT (bagian bawah layar) ======== */
@Composable
fun LembarPutih(
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(topStart = 32.dp, topEnd = 32.dp),
        color = Color.White
    ) {
        Column(
            modifier = Modifier.padding(horizontal = 24.dp, vertical = 28.dp),
            content = content
        )
    }
}

/* ================= TOMBOL PIL COKELAT ================= */
@Composable
fun TombolUtama(
    teks: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    isLoading: Boolean = false
) {
    Button(
        onClick = onClick,
        enabled = enabled && !isLoading,
        shape = RoundedCornerShape(50),
        colors = ButtonDefaults.buttonColors(
            containerColor = CoklatTua,
            contentColor = Color.White
        ),
        modifier = modifier
            .fillMaxWidth()
            .height(54.dp)
    ) {
        if (isLoading) {
            CircularProgressIndicator(
                color = Color.White,
                strokeWidth = 2.dp,
                modifier = Modifier.size(22.dp)
            )
        } else {
            Text(text = teks, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.width(8.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = null,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

/* ================= KOLOM INPUT MEMBULAT ================= */
@Composable
fun KolomInput(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    placeholder: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text,
    isPassword: Boolean = false,
    enabled: Boolean = true,
    trailingIcon: (@Composable () -> Unit)? = null   // ikon di kanan, misalnya kalender
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        placeholder = placeholder?.let { { Text(it) } },
        trailingIcon = trailingIcon,
        singleLine = true,
        enabled = enabled,
        keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
        visualTransformation = if (isPassword) PasswordVisualTransformation() else VisualTransformation.None,
        shape = RoundedCornerShape(16.dp),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = HijauUtama,
            unfocusedBorderColor = GarisLembut,
            focusedLabelColor = HijauUtama,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/* ================= CHIP STATUS ================= */
@Composable
fun ChipStatus(status: String, modifier: Modifier = Modifier) {
    val tersedia = status == "tersedia"
    Text(
        text = if (tersedia) "Tersedia" else "Terjual",
        color = if (tersedia) HijauTua else OranyeTua,
        style = MaterialTheme.typography.labelMedium,
        fontWeight = FontWeight.SemiBold,
        modifier = modifier
            .background(
                color = if (tersedia) HijauMuda else OranyeMuda,
                shape = RoundedCornerShape(50)
            )
            .padding(horizontal = 12.dp, vertical = 4.dp)
    )
}

/* ================= FUNGSI BANTU ================= */

// Memilih gambar hewan otomatis sesuai jenis
fun emojiHewan(jenis: String): String = when (jenis.trim().lowercase()) {
    "sapi" -> "🐄"
    "kerbau" -> "🐃"
    "kambing" -> "🐐"
    "domba" -> "🐑"
    "ayam" -> "🐔"
    "bebek" -> "🦆"
    "kuda" -> "🐎"
    "kelinci" -> "🐇"
    "babi" -> "🐖"
    else -> "🐾"
}

// 15000000 -> "Rp15.000.000"
fun formatRupiah(harga: Int): String {
    val format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
    format.maximumFractionDigits = 0
    return format.format(harga)
}