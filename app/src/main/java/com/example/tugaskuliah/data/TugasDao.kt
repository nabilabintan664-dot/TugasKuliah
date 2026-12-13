package com.example.tugaskuliah.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TugasDao {
    @Query("SELECT * FROM tugas ORDER BY dibuat_pada DESC")
    fun amatiSemua(): Flow<List<Tugas>>

    @Query("SELECT * FROM tugas WHERE selesai = 0 ORDER BY dibuat_pada DESC")
    fun amatiBelumSelesai(): Flow<List<Tugas>>

    @Query("SELECT COUNT(*) FROM tugas WHERE selesai = 0")
    fun amatiJumlahBelumSelesai(): Flow<Int>

    @Insert
    suspend fun sisipkan(tugas: Tugas): Long

    @Update
    suspend fun perbarui(tugas: Tugas)

    @Delete
    suspend fun hapus(tugas: Tugas)
}