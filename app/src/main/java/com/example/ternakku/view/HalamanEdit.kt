package com.example.ternakku.view

import android.widget.Toast
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ternakku.ui.theme.Krem
import com.example.ternakku.uicontroller.route.DestinasiEdit
import com.example.ternakku.viewmodel.EditViewModel
import com.example.ternakku.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@Composable
fun EditHewanScreen(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(factory = PenyediaViewModel.Factory)
) {
    val coroutineScope = rememberCoroutineScope()
    val context = LocalContext.current
    var sedangMenyimpan by remember { mutableStateOf(false) }

    Scaffold(
        modifier = modifier,
        containerColor = Krem,
        topBar = {
            TernakTopAppBar(
                title = stringResource(DestinasiEdit.titleRes),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        }
    ) { innerPadding ->
        // Memakai body form yang sama dengan halaman Entry
        EntryHewanBody(
            uiStateHewan = viewModel.uiStateHewan,
            pesanError = viewModel.pesanError,
            onHewanValueChange = viewModel::updateUiState,
            isLoading = sedangMenyimpan,
            onSaveClick = {
                coroutineScope.launch {
                    sedangMenyimpan = true
                    if (viewModel.editSatuHewan()) {
                        Toast.makeText(context, "Data berhasil diubah", Toast.LENGTH_SHORT).show()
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