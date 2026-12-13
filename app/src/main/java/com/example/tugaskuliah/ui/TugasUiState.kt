package com.example.tugaskuliah.ui

import com.example.tugaskuliah.data.Tugas

data class TugasUiState(
    val daftar: List<Tugas> = emptyList(),
    val jumlahBelumSelesai: Int = 0,
    val namaTugasInput: String = "",
    val mataKuliahInput: String = "",
    val tugasDiedit: Tugas? = null,
    val namaInput: String = "",
    val namaTersimpan: String = "",
    val hanyaBelumSelesai: Boolean = false,
    val sedangMemuat: Boolean = true,
    val pesan: String? = null
)