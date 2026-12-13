package com.example.tugaskuliah.data

import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flatMapLatest

class TugasRepository(
    private val dao: TugasDao,
    private val pengaturan: PengaturanDataStore
) {
    val namaMahasiswa: Flow<String> = pengaturan.namaMahasiswa
    val hanyaBelumSelesai: Flow<Boolean> = pengaturan.hanyaBelumSelesai
    val jumlahBelumSelesai: Flow<Int> = dao.amatiJumlahBelumSelesai()

    @OptIn(ExperimentalCoroutinesApi::class)
    val tugas: Flow<List<Tugas>> = pengaturan.hanyaBelumSelesai.flatMapLatest { aktif ->
        if (aktif) dao.amatiBelumSelesai() else dao.amatiSemua()
    }

    suspend fun tambah(nama: String, mataKuliah: String) {
        dao.sisipkan(Tugas(nama = nama, mataKuliah = mataKuliah))
    }

    suspend fun ubah(tugas: Tugas) = dao.perbarui(tugas)
    suspend fun hapus(tugas: Tugas) = dao.hapus(tugas)
    suspend fun simpanNama(nama: String) = pengaturan.simpanNama(nama)
    suspend fun simpanFilter(aktif: Boolean) = pengaturan.simpanFilter(aktif)
}