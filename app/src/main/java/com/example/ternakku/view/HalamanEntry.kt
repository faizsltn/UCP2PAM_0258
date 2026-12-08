package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDefaults
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SelectableDates
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.R
import com.example.ternakku.ui.theme.HijauMuda
import com.example.ternakku.ui.theme.HijauTua
import com.example.ternakku.ui.theme.HijauUtama
import com.example.ternakku.ui.theme.Krem
import com.example.ternakku.ui.theme.LangitBiru
import com.example.ternakku.ui.theme.TeksAbu
import com.example.ternakku.uicontroller.route.DestinasiEntry
import com.example.ternakku.viewmodel.DetailHewan
import com.example.ternakku.viewmodel.EntryViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel
import com.example.ternakku.viewmodel.UIStateHewan
import com.example.ternakku.viewmodel.tanggalLahirValid
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.TimeZone

@Composable
fun EntryHewanScreen(
    navigateBack: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EntryViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    var sedangMenyimpan by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        containerColor = Krem,
        topBar = {
            TernakTopAppBar(
                title = stringResource(DestinasiEntry.titleRes),
                canNavigateBack = true,
                navigateUp = navigateBack
            )
        }
    ) { innerPadding ->
        EntryHewanBody(
            uiStateHewan = viewModel.uiStateHewan,
            pesanError = viewModel.pesanError,
            onHewanValueChange = viewModel::updateUiState,
            isLoading = sedangMenyimpan,
            onSaveClick = {
                coroutineScope.launch {
                    sedangMenyimpan = true
                    if (viewModel.addHewan() != null) {
                        Toast.makeText(context, "Data berhasil ditambahkan", Toast.LENGTH_SHORT).show()
                        navigateBack()
                    }
                    sedangMenyimpan = false
                }
            },
            modifier = Modifier
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .fillMaxWidth()
        )
    }
}

/* Body form, dipakai ulang oleh halaman Edit */
@Composable
fun EntryHewanBody(
    uiStateHewan: UIStateHewan,
    pesanError: String?,
    onHewanValueChange: (DetailHewan) -> Unit,
    onSaveClick: () -> Unit,
    modifier: Modifier = Modifier,
    isLoading: Boolean = false
) {
    Column(
        modifier = modifier.padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Gambar hewan berubah otomatis sesuai jenis yang dipilih
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp)
                .clip(RoundedCornerShape(28.dp))
                .background(Brush.verticalGradient(listOf(LangitBiru, HijauMuda)))
        ) {
            Text(text = emojiHewan(uiStateHewan.detailHewan.jenis), fontSize = 72.sp)
        }

        Surface(
            shape = RoundedCornerShape(28.dp),
            color = Color.White,
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                FormInputHewan(
                    detailHewan = uiStateHewan.detailHewan,
                    onValueChange = onHewanValueChange
                )

                if (pesanError != null) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = pesanError,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                Spacer(Modifier.height(20.dp))

                TombolUtama(
                    teks = stringResource(R.string.btn_simpan),
                    onClick = onSaveClick,
                    enabled = uiStateHewan.isEntryValid,
                    isLoading = isLoading
                )
            }
        }
    }
}

private val pilihanJenis = listOf("Sapi", "Kambing", "Domba", "Ayam", "Kerbau", "Bebek")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FormInputHewan(
    detailHewan: DetailHewan,
    onValueChange: (DetailHewan) -> Unit,
    modifier: Modifier = Modifier
) {
    var tampilKalender by remember { mutableStateOf(false) }

    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        KolomInput(
            value = detailHewan.nama,
            onValueChange = { onValueChange(detailHewan.copy(nama = it)) },
            label = "Nama Hewan*",
            placeholder = "contoh: Sapi Limousin"
        )

        KolomInput(
            value = detailHewan.jenis,
            onValueChange = { onValueChange(detailHewan.copy(jenis = it)) },
            label = "Jenis*",
            placeholder = "contoh: Sapi"
        )
        // Pilihan cepat jenis hewan
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.horizontalScroll(rememberScrollState())
        ) {
            pilihanJenis.forEach { jenis ->
                FilterChip(
                    selected = detailHewan.jenis.equals(jenis, ignoreCase = true),
                    onClick = { onValueChange(detailHewan.copy(jenis = jenis)) },
                    label = { Text("${emojiHewan(jenis)} $jenis") },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HijauMuda,
                        selectedLabelColor = HijauTua
                    )
                )
            }
        }

        // Tanggal lahir: bisa diketik, atau pilih lewat ikon kalender
        KolomInput(
            value = detailHewan.tanggalLahir,
            onValueChange = { input ->
                onValueChange(
                    detailHewan.copy(tanggalLahir = input.filter { it.isDigit() || it == '-' }.take(10))
                )
            },
            label = "Tanggal Lahir*",
            placeholder = "YYYY-MM-DD",
            keyboardType = KeyboardType.Number,
            trailingIcon = {
                IconButton(onClick = { tampilKalender = true }) {
                    Icon(
                        imageVector = Icons.Default.DateRange,
                        contentDescription = "Pilih dari kalender",
                        tint = HijauUtama
                    )
                }
            }
        )
        if (detailHewan.tanggalLahir.isNotEmpty() && !tanggalLahirValid(detailHewan.tanggalLahir)) {
            Text(
                text = "Format tanggal: YYYY-MM-DD",
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 8.dp)
            )
        }

        KolomInput(
            value = detailHewan.harga,
            onValueChange = { input ->
                onValueChange(detailHewan.copy(harga = input.filter { it.isDigit() }.take(9)))
            },
            label = "Harga (Rp)*",
            placeholder = "contoh: 15000000",
            keyboardType = KeyboardType.Number
        )

        Text(
            text = "Status",
            style = MaterialTheme.typography.labelLarge,
            color = TeksAbu
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("tersedia" to "Tersedia", "terjual" to "Terjual").forEach { (nilai, label) ->
                FilterChip(
                    selected = detailHewan.status == nilai,
                    onClick = { onValueChange(detailHewan.copy(status = nilai)) },
                    label = { Text(label) },
                    shape = RoundedCornerShape(50),
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = HijauMuda,
                        selectedLabelColor = HijauTua
                    )
                )
            }
        }
    }

    if (tampilKalender) {
        DialogKalender(
            tanggalAwal = detailHewan.tanggalLahir,
            onPilih = { tanggal ->
                onValueChange(detailHewan.copy(tanggalLahir = tanggal))
                tampilKalender = false
            },
            onBatal = { tampilKalender = false }
        )
    }
}

/* Dialog kalender untuk memilih tanggal lahir */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DialogKalender(
    tanggalAwal: String,
    onPilih: (String) -> Unit,
    onBatal: () -> Unit
) {
    val state = rememberDatePickerState(
        initialSelectedDateMillis = tanggalKeMillis(tanggalAwal),
        // Tanggal lahir tidak boleh di masa depan
        selectableDates = object : SelectableDates {
            override fun isSelectableDate(utcTimeMillis: Long): Boolean =
                utcTimeMillis <= System.currentTimeMillis()
        }
    )

    DatePickerDialog(
        onDismissRequest = onBatal,
        confirmButton = {
            TextButton(onClick = {
                val terpilih = state.selectedDateMillis
                if (terpilih != null) onPilih(millisKeTanggal(terpilih)) else onBatal()
            }) {
                Text("Pilih", color = HijauUtama)
            }
        },
        dismissButton = {
            TextButton(onClick = onBatal) {
                Text("Batal", color = TeksAbu)
            }
        },
        colors = DatePickerDefaults.colors(containerColor = Color.White)
    ) {
        DatePicker(
            state = state,
            colors = DatePickerDefaults.colors(
                containerColor = Color.White,
                selectedDayContainerColor = HijauUtama,
                todayDateBorderColor = HijauUtama,
                todayContentColor = HijauUtama,
                selectedYearContainerColor = HijauUtama
            )
        )
    }
}

/* Konversi "2024-03-10" <-> milidetik (kalender memakai zona waktu UTC) */
private fun formatTanggalUtc(): SimpleDateFormat =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).apply { timeZone = TimeZone.getTimeZone("UTC") }

private fun tanggalKeMillis(tanggal: String): Long? {
    if (!tanggalLahirValid(tanggal)) return null
    return try {
        formatTanggalUtc().parse(tanggal)?.time
    } catch (e: Exception) {
        null
    }
}

private fun millisKeTanggal(millis: Long): String = formatTanggalUtc().format(Date(millis))

