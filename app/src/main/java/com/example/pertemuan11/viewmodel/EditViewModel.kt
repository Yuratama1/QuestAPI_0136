package com.example.pertemuan11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan11.repositori.RepositoryDataSiswa
import com.example.pertemuan11.ui.navigasi.DestinasiEdit
import kotlinx.coroutines.launch

class EditViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int =
        checkNotNull(savedStateHandle[DestinasiEdit.itemIdArg])

    var uiStateSiswa by mutableStateOf(UIStateSiswa())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var isSaving by mutableStateOf(false)
        private set

    var isSaveSuccess by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    init {
        getSatuSiswa()
    }

    private fun getSatuSiswa() {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val dataSiswa =
                    repositoryDataSiswa.getSatuSiswa(idSiswa)

                uiStateSiswa = dataSiswa.toUiStateSiswa(
                    isEntryValid = true
                )
            } catch (e: Exception) {
                errorMessage = e.message ?: "Gagal mengambil data siswa"
            } finally {
                isLoading = false
            }
        }
    }

    fun updateUiState(detailSiswa: DetailSiswa) {
        uiStateSiswa = UIStateSiswa(
            detailSiswa = detailSiswa,
            isEntryValid = validasiInput(detailSiswa)
        )
    }

    private fun validasiInput(
        detailSiswa: DetailSiswa = uiStateSiswa.detailSiswa
    ): Boolean {
        return with(detailSiswa) {
            nama.isNotBlank() &&
                    alamat.isNotBlank() &&
                    telpon.isNotBlank()
        }
    }

    suspend fun editSatuSiswa(): Boolean {
        if (!validasiInput()) {
            return false
        }

        isSaving = true
        errorMessage = null

        return try {
            val response = repositoryDataSiswa.editSatuSiswa(
                idSiswa,
                uiStateSiswa.detailSiswa.toDataSiswa()
            )

            isSaveSuccess = response.isSuccessful

            if (!response.isSuccessful) {
                errorMessage = "Gagal memperbarui data siswa"
            }

            response.isSuccessful
        } catch (e: Exception) {
            errorMessage = e.message ?: "Terjadi kesalahan saat mengedit data"
            false
        } finally {
            isSaving = false
        }
    }
}