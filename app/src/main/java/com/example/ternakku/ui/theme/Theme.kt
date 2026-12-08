package com.example.ternakku.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

private val SkemaWarnaTernak = lightColorScheme(
    primary = HijauUtama,
    onPrimary = Color.White,
    primaryContainer = HijauMuda,
    onPrimaryContainer = HijauTua,
    secondary = CoklatTua,
    onSecondary = Color.White,
    secondaryContainer = KuningMuda,
    onSecondaryContainer = CoklatTua,
    background = Krem,
    onBackground = TeksUtama,
    surface = Color.White,
    onSurface = TeksUtama,
    surfaceVariant = KremTua,
    onSurfaceVariant = TeksAbu,
    outline = GarisLembut,
    error = MerahLembut
)

private val BentukTernak = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(28.dp)
)

// Tema terang dengan warna tetap (tidak mengikuti wallpaper HP),
// supaya tampilan selalu sesuai desain
@Composable
fun TernakkuTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = SkemaWarnaTernak,
        typography = Typography,
        shapes = BentukTernak,
        content = content
    )
}