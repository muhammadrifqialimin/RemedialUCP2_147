package com.example.remedialucp2_147.viewmodel.provider

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.remedialucp2_147.PerpustakaanApp
import com.example.remedialucp2_147.viewmodel.DetailViewModel
import com.example.remedialucp2_147.viewmodel.EntryViewModel
import com.example.remedialucp2_147.viewmodel.HomeViewModel

object PenyediaViewModel {

    val Factory = viewModelFactory {
        initializer {
            HomeViewModel(aplikasiPerpustakaan().container.RepositoryPerpustakaan)
        }

        initializer {
            EntryViewModel(aplikasiPerpustakaan().container.RepositoryPerpustakaan)
        }

        initializer {
            DetailViewModel(
                createSavedStateHandle(),
                aplikasiPerpustakaan().container.RepositoryPerpustakaan
            )
        }
    }
}

fun CreationExtras.aplikasiPerpustakaan(): PerpustakaanApp =
    (this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as PerpustakaanApp)