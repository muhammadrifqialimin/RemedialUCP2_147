package com.example.remedialucp2_147.room

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface PerpustakaanDao {

    @Query("SELECT * from tblBuku ORDER BY judul ASC")
    fun getAllBuku(): Flow<List<Buku>>

    @Query("SELECT * from tblBuku WHERE id = :id")
    fun getBuku(id: Int): Flow<Buku>

    @Query("SELECT * from tblBuku WHERE kategoriId = :kategoriId")
    fun getBukuByKategori(kategoriId: Int): Flow<List<Buku>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBuku(buku: Buku)

    @Update
    suspend fun updateBuku(buku: Buku)

    @Delete
    suspend fun deleteBuku(buku: Buku)


    @Query("SELECT * from tblKategori ORDER BY nama ASC")
    fun getAllKategori(): Flow<List<Kategori>>

    @Query("SELECT * from tblKategori WHERE id = :id")
    fun getKategori(id: Int): Flow<Kategori>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertKategori(kategori: Kategori)

    @Update
    suspend fun updateKategori(kategori: Kategori)

    @Delete
    suspend fun deleteKategori(kategori: Kategori)
}