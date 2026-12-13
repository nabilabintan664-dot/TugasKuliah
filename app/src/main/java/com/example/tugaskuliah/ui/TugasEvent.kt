package com.example.tugaskuliah.ui

import com.example.tugaskuliah.data.Tugas

sealed interface TugasEvent {
    data class NamaTugasBerubah(val nilai: String) : TugasEvent
    data class MataKuliahBerubah(val nilai: String) : TugasEvent
    data object Simpan : TugasEvent
    data class MulaiUbah(val tugas: Tugas) : TugasEvent
    data object BatalUbah : TugasEvent
    data class Hapus(val tugas: Tugas) : TugasEvent
    data class Centang(val tugas: Tugas, val selesai: Boolean) : TugasEvent
    data class NamaBerubah(val nilai: String) : TugasEvent
    data object SimpanNama : TugasEvent
    data class FilterBerubah(val aktif: Boolean) : TugasEvent
}