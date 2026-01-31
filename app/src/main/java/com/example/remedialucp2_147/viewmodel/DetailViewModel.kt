package com.example.remedialucp2_147.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.remedialucp2_147.Repositori.RepositoryPerpustakaan
import com.example.remedialucp2_147.view.route.DestinasiDetail
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class DetailViewModel (
    savedStateHandle: SavedStateHandle,
    private val repositoryPerpustakaan: RepositoryPerpustakaan) : ViewModel(){
    private val idBuku: Int = checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    val uiDetailState: StateFlow<DetailBukuUiState> =
        repositoryPerpustakaan.getBuku(idBuku)
            .filterNotNull()
            .map {
                DetailBukuUiState(detailBuku = it.toDetailBuku())
            }.stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(TIMEOUT_MILLIS),
                initialValue = DetailBukuUiState()
            )

    suspend fun deleteBuku(){
        repositoryPerpustakaan.deleteBuku(uiDetailState.value.detailBuku.toBuku())
    }

    companion object {
        private const val TIMEOUT_MILLIS = 5_000L
    }
}
data class DetailBukuUiState(
    val detailBuku: DetailBuku = DetailBuku()
)