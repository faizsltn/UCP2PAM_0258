package com.example.ternakku.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ExitToApp
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.modeldata.DataHewan
import com.example.ternakku.ui.theme.CoklatTua
import com.example.ternakku.ui.theme.GarisLembut
import com.example.ternakku.ui.theme.HijauMuda
import com.example.ternakku.ui.theme.HijauTua
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.Krem
import com.example.ternakku.ui.theme.KuningHangat
import com.example.ternakku.ui.theme.KuningMuda
import com.example.ternakku.ui.theme.MerahLembut
import com.example.ternakku.ui.theme.TeksAbu
import com.example.ternakku.viewmodel.HomeViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel
import com.example.ternakku.viewmodel.StatusUiHewan
import java.text.NumberFormat
import java.util.Locale

@Composable
fun HomeScreen(
    navigateToItemEntry: () -> Unit,
    onDetailClick: (Int) -> Unit,
    navigateToLogin: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    var tampilDialogLogout by rememberSaveable { mutableStateOf(false) }

    // Muat ulang data setiap kali kembali ke halaman ini
    LaunchedEffect(Unit) {
        viewModel.loadHewan()
    }

    // Jika token tidak valid / kadaluarsa -> kembali ke Login
    LaunchedEffect(viewModel.listHewan) {
        if (viewModel.listHewan is StatusUiHewan.SesiHabis) {
            viewModel.logout()
            navigateToLogin()
        }
    }

    Scaffold(
        modifier = modifier,
        containerColor = Krem,
        topBar = {
            BarSapaan(
                username = viewModel.username,
                onLogout = { tampilDialogLogout = true }
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = navigateToItemEntry,
                containerColor = CoklatTua,
                contentColor = Color.White,
                shape = RoundedCornerShape(50),
                icon = { Icon(Icons.Default.Add, contentDescription = null) },
                text = { Text(stringResource(R.string.entry_hewan)) }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
        ) {
            // Kolom pencarian diletakkan di luar daftar,
            // supaya tidak hilang saat data sedang dimuat
            KolomCari(
                value = viewModel.kataKunci,
                onValueChange = viewModel::updateKataKunci,
                modifier = Modifier.padding(start = 16.dp, end = 16.dp, top = 4.dp, bottom = 12.dp)
            )
            HomeStatus(
                homeUiState = viewModel.listHewan,
                hewanTampil = viewModel.hewanTampil,
                kataKunci = viewModel.kataKunci,
                retryAction = { viewModel.loadHewan() },
                onDetailClick = onDetailClick,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
            )
        }
    }

    if (tampilDialogLogout) {
        AlertDialog(
            onDismissRequest = { tampilDialogLogout = false },
            title = { Text("Keluar dari akun?") },
            text = { Text("Kamu perlu login lagi untuk mengakses katalog ternak.") },
            confirmButton = {
                TextButton(onClick = {
                    tampilDialogLogout = false
                    viewModel.logout()
                    navigateToLogin()
                }) {
                    Text("Keluar", color = MerahLembut)
                }
            },
            dismissButton = {
                TextButton(onClick = { tampilDialogLogout = false }) {
                    Text("Batal")
                }
            },
            containerColor = Color.White,
            shape = RoundedCornerShape(24.dp)
        )
    }
}

/* ============ BAR ATAS: sapaan + tombol logout ============ */
@Composable
fun BarSapaan(
    username: String,
    onLogout: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = modifier
            .fillMaxWidth()
            .statusBarsPadding()
            .padding(horizontal = 16.dp, vertical = 12.dp)
    ) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(44.dp)
                .background(HijauMuda, CircleShape)
        ) {
            Text(text = "🧑‍🌾", fontSize = 22.sp)
        }
        Spacer(Modifier.width(12.dp))
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = "Selamat datang 👋",
                style = MaterialTheme.typography.bodySmall,
                color = TeksAbu
            )
            Text(
                text = "Halo, $username",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
        IconButton(
            onClick = onLogout,
            modifier = Modifier.background(Color.White, CircleShape)
        ) {
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ExitToApp,
                contentDescription = stringResource(R.string.logout),
                tint = CoklatTua
            )
        }
    }
}

/* ============ KOLOM PENCARIAN ============ */
@Composable
fun KolomCari(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val focusManager = LocalFocusManager.current

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        placeholder = { Text("Cari nama atau jenis hewan...") },
        leadingIcon = {
            Icon(Icons.Default.Search, contentDescription = null, tint = HijauUtama)
        },
        trailingIcon = {
            if (value.isNotEmpty()) {
                IconButton(onClick = { onValueChange("") }) {
                    Icon(Icons.Default.Clear, contentDescription = "Hapus pencarian", tint = TeksAbu)
                }
            }
        },
        singleLine = true,
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
        shape = RoundedCornerShape(50),
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = HijauUtama,
            unfocusedBorderColor = GarisLembut,
            focusedContainerColor = Color.White,
            unfocusedContainerColor = Color.White
        ),
        modifier = modifier.fillMaxWidth()
    )
}

/* ============ Menentukan tampilan sesuai status ============ */
@Composable
fun HomeStatus(
    homeUiState: StatusUiHewan,
    hewanTampil: List<DataHewan>,
    kataKunci: String,
    retryAction: () -> Unit,
    onDetailClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    when (homeUiState) {
        is StatusUiHewan.Loading -> TampilanLoading(modifier)
        is StatusUiHewan.Success -> DaftarHewan(
            hewan = hewanTampil,                 // hasil pencarian
            semuaHewan = homeUiState.hewan,      // untuk kartu ringkasan
            kataKunci = kataKunci,
            onDetailClick = onDetailClick,
            modifier = modifier
        )
        is StatusUiHewan.Error -> TampilanError(retryAction, modifier)
        is StatusUiHewan.SesiHabis -> TampilanLoading(modifier)
    }
}

@Composable
fun TampilanLoading(modifier: Modifier = Modifier) {
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        CircularProgressIndicator(color = HijauUtama)
    }
}

@Composable
fun TampilanError(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "📡", fontSize = 56.sp)
        Spacer(Modifier.height(12.dp))
        Text(
            text = stringResource(R.string.gagal),
            style = MaterialTheme.typography.titleMedium,
            fontWeight = FontWeight.Bold
        )
        Text(
            text = "Pastikan backend sudah berjalan dan koneksi aktif",
            style = MaterialTheme.typography.bodyMedium,
            color = TeksAbu,
            textAlign = TextAlign.Center
        )
        Spacer(Modifier.height(16.dp))
        Button(
            onClick = retryAction,
            shape = RoundedCornerShape(50),
            colors = ButtonDefaults.buttonColors(containerColor = HijauUtama)
        ) {
            Text(stringResource(R.string.retry))
        }
    }
}

/* ============ Daftar: kartu ringkasan + 1 kartu hewan per baris ============ */
@Composable
fun DaftarHewan(
    hewan: List<DataHewan>,
    semuaHewan: List<DataHewan>,
    kataKunci: String,
    onDetailClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    val sedangMencari = kataKunci.isNotBlank()

    LazyColumn(
        modifier = modifier,
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 0.dp, bottom = 96.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Ringkasan selalu dihitung dari SEMUA hewan, bukan hasil pencarian
        item {
            KartuRingkasan(hewan = semuaHewan)
        }
        item {
            Text(
                text = if (sedangMencari) "Hasil pencarian \"${kataKunci.trim()}\" (${hewan.size})"
                else "Katalog ternakmu",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )
        }

        if (hewan.isEmpty()) {
            item {
                Text(
                    text = if (sedangMencari) "Tidak ada hewan yang cocok dengan \"${kataKunci.trim()}\""
                    else stringResource(R.string.tidak_ada_data),
                    color = TeksAbu,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 32.dp)
                )
            }
        } else {
            items(items = hewan, key = { it.id }) { item ->
                KartuHewan(
                    hewan = item,
                    onClick = { onDetailClick(item.id) }
                )
            }
        }
    }
}

@Composable
fun KartuRingkasan(hewan: List<DataHewan>, modifier: Modifier = Modifier) {
    val tersedia = hewan.count { it.status == "tersedia" }
    val terjual = hewan.count { it.status == "terjual" }
    val jumlahJenis = hewan.map { it.jenis.trim().lowercase() }.distinct().size
    // Total harga semua hewan yang masih tersedia (Long supaya tidak overflow)
    val nilaiTersedia = hewan.filter { it.status == "tersedia" }.sumOf { it.harga.toLong() }

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(24.dp))
            .background(Brush.linearGradient(listOf(KuningMuda, KuningHangat)))
            .padding(14.dp)
    ) {
        // Ilustrasi peternakan besar, selebar kartu
        IlustrasiPeternakan(
            modifier = Modifier
                .fillMaxWidth()
                .height(150.dp)
        )

        Spacer(Modifier.height(14.dp))

        Row(
            verticalAlignment = Alignment.Bottom,
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${hewan.size}",
                    style = MaterialTheme.typography.displaySmall,
                    fontWeight = FontWeight.Bold,
                    color = CoklatTua
                )
                Text(
                    text = "Total hewan ternak",
                    style = MaterialTheme.typography.bodyMedium,
                    color = CoklatTua
                )
            }
            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "Nilai ternak tersedia",
                    style = MaterialTheme.typography.labelSmall,
                    color = CoklatTua
                )
                Text(
                    text = formatRupiahPanjang(nilaiTersedia),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HijauTua
                )
            }
        }

        Spacer(Modifier.height(14.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(horizontal = 6.dp)
        ) {
            InfoKecil(label = "Tersedia", nilai = tersedia)
            InfoKecil(label = "Terjual", nilai = terjual)
            InfoKecil(label = "Jenis", nilai = jumlahJenis)
        }
    }
}

@Composable
fun InfoKecil(label: String, nilai: Int) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = CoklatTua
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "$nilai",
            style = MaterialTheme.typography.labelLarge,
            fontWeight = FontWeight.Bold,
            color = HijauTua,
            modifier = Modifier
                .background(Color.White, RoundedCornerShape(50))
                .padding(horizontal = 16.dp, vertical = 4.dp)
        )
    }
}

/* Kartu hewan melebar: gambar hewan besar di kiri, informasi di kanan */
@Composable
fun KartuHewan(
    hewan: DataHewan,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val umur = hitungUmur(hewan.tanggalLahir)

    Card(
        onClick = onClick,
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        modifier = modifier.fillMaxWidth()
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            // Gambar hewan otomatis sesuai jenis
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier
                    .size(112.dp)
                    .background(HijauMuda, RoundedCornerShape(20.dp))
            ) {
                Text(text = emojiHewan(hewan.jenis), fontSize = 60.sp)
            }
            Spacer(Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = hewan.nama,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Text(
                    text = if (umur == "-") hewan.jenis else "${hewan.jenis} • umur $umur",
                    style = MaterialTheme.typography.bodySmall,
                    color = TeksAbu
                )
                Spacer(Modifier.height(8.dp))
                Text(
                    text = formatRupiah(hewan.harga),
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = HijauTua
                )
                Spacer(Modifier.height(8.dp))
                ChipStatus(status = hewan.status)
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = TeksAbu
            )
        }
    }
}

// Format Rupiah untuk angka besar (Long), misalnya total nilai ternak
private fun formatRupiahPanjang(nilai: Long): String {
    val format = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"))
    format.maximumFractionDigits = 0
    return format.format(nilai)
}