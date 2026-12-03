package com.example.pertemuan11.viewmodel

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.pertemuan11.repositori.AplikasiDataSiswa

fun CreationExtras.aplikasiDataSiswa(): AplikasiDataSiswa {
    return this[
        ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY
    ] as AplikasiDataSiswa
}

object PenyediaViewModel {

    val Factory = viewModelFactory {

        initializer {
            HomeViewModel(
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }

        initializer {
            EntryViewModel(
                aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }

        initializer {
            DetailViewModel(
                savedStateHandle = createSavedStateHandle(),
                repositoryDataSiswa =
                    aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }

        initializer {
            EditViewModel(
                savedStateHandle = createSavedStateHandle(),
                repositoryDataSiswa =
                    aplikasiDataSiswa().container.repositoryDataSiswa
            )
        }
    }
}