package com.example.remedialucp2_147.Repositori

import com.example.remedialucp2_147.room.Buku
import com.example.remedialucp2_147.room.Kategori
import com.example.remedialucp2_147.room.PerpustakaanDao
import kotlinx.coroutines.flow.Flow

interface RepositoryPerpustakaan {
    fun getAllBuku(): Flow<List<Buku>>
    fun getBuku(id: Int): Flow<Buku>
    suspend fun insertBuku(buku: Buku)
    suspend fun deleteBuku(buku: Buku)
    suspend fun updateBuku(buku: Buku)

    fun getAllKategori(): Flow<List<Kategori>>
    fun getKategori(id: Int): Flow<Kategori>
    suspend fun insertKategori(kategori: Kategori)
    suspend fun deleteKategori(kategori: Kategori)
    suspend fun updateKategori(kategori: Kategori)
}

class OfflineRepositoriPerpustakaan(
    private val perpustakaanDao: PerpustakaanDao
) : RepositoryPerpustakaan {

    //buku
    override fun getAllBuku(): Flow<List<Buku>> = perpustakaanDao.getAllBuku()
    override fun getBuku(id: Int): Flow<Buku> = perpustakaanDao.getBuku(id)
    override suspend fun insertBuku(buku: Buku) = perpustakaanDao.insertBuku(buku)
    override suspend fun deleteBuku(buku: Buku) = perpustakaanDao.deleteBuku(buku)
    override suspend fun updateBuku(buku: Buku) = perpustakaanDao.updateBuku(buku)

    //Kategori
    override fun getAllKategori(): Flow<List<Kategori>> = perpustakaanDao.getAllKategori()
    override fun getKategori(id: Int): Flow<Kategori> = perpustakaanDao.getKategori(id)
    override suspend fun insertKategori(kategori: Kategori) =
        perpustakaanDao.insertKategori(kategori)
    override suspend fun deleteKategori(kategori: Kategori) =
        perpustakaanDao.deleteKategori(kategori)
    override suspend fun updateKategori(kategori: Kategori) =
        perpustakaanDao.updateKategori(kategori)
}