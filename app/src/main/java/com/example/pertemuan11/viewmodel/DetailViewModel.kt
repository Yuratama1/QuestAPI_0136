package com.example.pertemuan11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pertemuan11.modeldata.DataSiswa
import com.example.pertemuan11.repositori.RepositoryDataSiswa
import com.example.pertemuan11.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUIDetail {

    data class Success(
        val siswa: DataSiswa
    ) : StatusUIDetail

    data object Error : StatusUIDetail

    data object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int =
        checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    var statusUIDetail: StatusUIDetail by mutableStateOf(
        StatusUIDetail.Loading
    )
        private set

    init {
        getSatuSiswa()
    }

    fun getSatuSiswa() {
        viewModelScope.launch {
            statusUIDetail = StatusUIDetail.Loading

            statusUIDetail = try {
                val dataSiswa =
                    repositoryDataSiswa.getSatuSiswa(idSiswa)

                StatusUIDetail.Success(dataSiswa)
            } catch (e: IOException) {
                StatusUIDetail.Error
            } catch (e: HttpException) {
                StatusUIDetail.Error
            } catch (e: Exception) {
                StatusUIDetail.Error
            }
        }
    }

    suspend fun hapusSatuSiswa(): Boolean {
        return try {
            val response =
                repositoryDataSiswa.hapusSatuSiswa(idSiswa)

            response.isSuccessful
        } catch (e: Exception) {
            false
        }
    }
}