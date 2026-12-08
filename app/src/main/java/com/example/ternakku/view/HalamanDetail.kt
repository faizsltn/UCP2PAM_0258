package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.ui.theme.HijauMuda
import com.example.ternakku.ui.theme.HijauTua
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.MerahLembut
import com.example.ternakku.ui.theme.TeksAbu
import com.example.ternakku.viewmodel.DetailViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel
import com.example.ternakku.viewmodel.StatusUIDetail
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun DetailHewanScreen(
    navigateToEditItem: (Int) -> Unit,
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    var tampilDialogHapus by rememberSaveable { mutableStateOf(false) }

    // Muat ulang data saat kembali dari halaman Edit
    LaunchedEffect(Unit) {
        viewModel.getSatuHewan()
    }

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Color.White)
    ) {
        when (val status = viewModel.statusUIDetail) {
            is StatusUIDetail.Loading -> TampilanLoading(Modifier.fillMaxSize())
            is StatusUIDetail.Error -> TampilanError(
                retryAction = { viewModel.getSatuHewan() },
                modifier = Modifier.fillMaxSize()
            )
            is StatusUIDetail.Success -> IsiDetailHewan(
                hewan = status.satuHewan,
                onEditClick = { navigateToEditItem(status.satuHewan.id) },
                onDeleteClick = { tampilDialogHapus = true }
            )
        }

        // Tombol kembali bulat di pojok kiri atas
        IconButton(
            onClick = navigateBack,
            modifier = Modifier
                .statusBarsPadding()
                .padding(16.dp)
                .background(Color.White, CircleShape)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                contentDescription = stringResource(R.string.back)
            )
        }
    }

    if (tampilDialogHapus) {
        DialogKonfirmasiHapus(
            onConfirm = {
                tampilDialogHapus = false
                coroutineScope.launch {
                    if (viewModel.hapusSatuHewan()) {
                        Toast.makeText(context, "Data berhasil dihapus", Toast.LENGTH_SHORT).show()
                        navigateBack()
                    } else {
                        Toast.makeText(context, "Gagal menghapus data", Toast.LENGTH_SHORT).show()
                    }
                }
            },
            onCancel = { tampilDialogHapus = false }
        )
    }
}

@Composable
fun IsiDetailHewan(
    hewan: DataHewan,
    onEditClick: () -> Unit,
    onDeleteClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        // Pemandangan dengan gambar hewan sesuai jenis
        HeaderPemandangan(
            emoji = emojiHewan(hewan.jenis),
            modifier = Modifier
                .fillMaxWidth()
                .height(320.dp)
        )

        LembarPutih(modifier = Modifier.offset(y = (-28).dp)) {
            // Nama + status
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = hewan.nama,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f)
                )
                ChipStatus(status = hewan.status)
            }

            Spacer(Modifier.height(12.dp))

            // Garis hijau + keterangan singkat
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier
                        .width(24.dp)
                        .height(2.dp)
                        .background(HijauUtama)
                )
                Spacer(Modifier.width(8.dp))
                Text(
                    text = "${hewan.jenis} ternak yang tercatat di katalog TernakKU",
                    style = MaterialTheme.typography.bodyMedium,
                    color = TeksAbu
                )
            }

            Spacer(Modifier.height(20.dp))

            KotakInformasi(hewan = hewan)

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Harga",
                style = MaterialTheme.typography.bodySmall,
                color = TeksAbu
            )
            Text(
                text = formatRupiah(hewan.harga),
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold,
                color = HijauTua
            )

            Spacer(Modifier.height(24.dp))

            TombolUtama(
                teks = "Edit Data",
                onClick = onEditClick
            )
            Spacer(Modifier.height(12.dp))
            OutlinedButton(
                onClick = onDeleteClick,
                shape = RoundedCornerShape(50),
                border = BorderStroke(1.dp, MerahLembut),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MerahLembut),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(Modifier.width(8.dp))
                Text(text = "Hapus Data", fontWeight = FontWeight.SemiBold)
            }
        }
    }
}

/* Kotak info 3 kolom: Jenis | Lahir | Umur */
@Composable
fun KotakInformasi(hewan: DataHewan, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(20.dp))
            .border(1.dp, HijauMuda, RoundedCornerShape(20.dp))
    ) {
        Text(
            text = "Informasi Ternak",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = HijauTua,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth()
                .background(HijauMuda)
                .padding(vertical = 8.dp)
        )
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 14.dp)
        ) {
            KolomInfo(label = "Jenis", nilai = hewan.jenis, modifier = Modifier.weight(1f))
            KolomInfo(label = "Lahir", nilai = formatTanggal(hewan.tanggalLahir), modifier = Modifier.weight(1f))
            KolomInfo(label = "Umur", nilai = hitungUmur(hewan.tanggalLahir), modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun KolomInfo(label: String, nilai: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.padding(horizontal = 4.dp)
    ) {
        Text(
            text = nilai,
            style = MaterialTheme.typography.titleSmall,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = TeksAbu
        )
    }
}

@Composable
fun DialogKonfirmasiHapus(
    onConfirm: () -> Unit,
    onCancel: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onCancel,
        title = { Text(stringResource(R.string.perhatian)) },
        text = { Text(stringResource(R.string.tanya_hapus)) },
        confirmButton = {
            TextButton(onClick = onConfirm) {
                Text(stringResource(R.string.ya), color = MerahLembut)
            }
        },
        dismissButton = {
            TextButton(onClick = onCancel) {
                Text(stringResource(R.string.tidak))
            }
        },
        containerColor = Color.White,
        shape = RoundedCornerShape(24.dp)
    )
}

/* ================= FUNGSI BANTU TANGGAL ================= */

// "2024-03-10" -> "10 Mar 2024"
fun formatTanggal(tanggal: String?): String {
    if (tanggal.isNullOrBlank()) return "-"
    return try {
        val date = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(tanggal)!!
        SimpleDateFormat("d MMM yyyy", Locale.forLanguageTag("id-ID")).format(date)
    } catch (e: Exception) {
        tanggal
    }
}

// Menghitung umur dari tanggal lahir, misalnya "1 th 9 bln"
fun hitungUmur(tanggalLahir: String?): String {
    if (tanggalLahir.isNullOrBlank()) return "-"
    return try {
        val lahir = Calendar.getInstance().apply {
            time = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(tanggalLahir)!!
        }
        val sekarang = Calendar.getInstance()
        var bulan = (sekarang.get(Calendar.YEAR) - lahir.get(Calendar.YEAR)) * 12 +
                (sekarang.get(Calendar.MONTH) - lahir.get(Calendar.MONTH))
        if (sekarang.get(Calendar.DAY_OF_MONTH) < lahir.get(Calendar.DAY_OF_MONTH)) bulan--

        when {
            bulan < 0 -> "-"
            bulan == 0 -> "< 1 bln"
            bulan < 12 -> "$bulan bln"
            bulan % 12 == 0 -> "${bulan / 12} th"
            else -> "${bulan / 12} th ${bulan % 12} bln"
        }
    } catch (e: Exception) {
        "-"
    }
}