package com.example.pertemuan11.view

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pertemuan11.R
import com.example.pertemuan11.viewmodel.EditViewModel
import com.example.pertemuan11.viewmodel.PenyediaViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    navigateBack: () -> Unit,
    onNavigateUp: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: EditViewModel = viewModel(
        factory = PenyediaViewModel.Factory
    )
) {
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            SiswaTopAppBar(
                title = stringResource(R.string.edit_siswa),
                canNavigateBack = true,
                navigateUp = onNavigateUp
            )
        },
        modifier = modifier
    ) { innerPadding ->

        if (viewModel.isLoading) {
            androidx.compose.material3.CircularProgressIndicator(
                modifier = Modifier.padding(innerPadding)
            )
        } else {
            EntrySiswaBody(
                detailSiswa = viewModel.uiStateSiswa.detailSiswa,
                isEntryValid = viewModel.uiStateSiswa.isEntryValid &&
                        !viewModel.isSaving,
                onSiswaValueChange = viewModel::updateUiState,
                onSaveClick = {
                    coroutineScope.launch {
                        if (viewModel.editSatuSiswa()) {
                            navigateBack()
                        }
                    }
                },
                modifier = Modifier.padding(innerPadding)
            )
        }

        viewModel.errorMessage?.let { pesan ->
            androidx.compose.material3.Text(
                text = pesan,
                modifier = Modifier.padding(
                    top = innerPadding.calculateTopPadding() + 8.dp,
                    start = 16.dp
                ),
                color = androidx.compose.material3.MaterialTheme.colorScheme.error
            )
        }
    }
}
