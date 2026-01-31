package com.example.remedialucp2_147.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.remedialucp2_147.Repositori.RepositoryPerpustakaan
import com.example.remedialucp2_147.room.Buku

class EntryViewModel(private val repositoryPerpustakaan: RepositoryPerpustakaan): ViewModel() {

    var uiStateBuku by mutableStateOf(UIStateBuku())
        private set

    private fun validasiInput(
        uiState: DetailBuku = uiStateBuku.detailBuku
    ): Boolean {
        return with(uiState) {
            judul.isNotBlank() && penulis.isNotBlank() && status.isNotBlank()
        }
    }

    fun updateUiState(detailBuku: DetailBuku) {
        uiStateBuku = UIStateBuku(
            detailBuku = detailBuku,
            isEntryValid = validasiInput(detailBuku)
        )
    }

    suspend fun saveBuku() {
        if (validasiInput()) {
            repositoryPerpustakaan.insertBuku(
                uiStateBuku.detailBuku.toBuku()
            )
        }
    }
}

data class UIStateBuku(
    val detailBuku: DetailBuku = DetailBuku(),
    val isEntryValid: Boolean = false
)

data class DetailBuku(
    val id: Int = 0,
    val judul: String = "",
    val penulis: String = "",
    val status: String = "",
    val kategoriId: String = ""
)

fun DetailBuku.toBuku(): Buku = Buku(
    id = id,
    judul = judul,
    penulis = penulis,
    status = status,
    kategoriId = kategoriId.toIntOrNull(),
    isDeleted = false
)

fun Buku.toDetailBuku(): DetailBuku = DetailBuku(
    id = id,
    judul = judul,
    penulis = penulis,
    status = status,
    kategoriId = kategoriId?.toString() ?: ""
)