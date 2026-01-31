package com.example.remedialucp2_147.Repositori

import android.content.Context
import com.example.remedialucp2_147.room.DatabasePerpustakaan

interface ContainerApp {
    val RepositoryPerpustakaan: RepositoryPerpustakaan
}

class ContainerDataApp(private val context: Context) : ContainerApp {
    override val RepositoryPerpustakaan: RepositoryPerpustakaan by lazy {
        OfflineRepositoriPerpustakaan(DatabasePerpustakaan.getDatabase(context).perpustakaanDao())
    }
}