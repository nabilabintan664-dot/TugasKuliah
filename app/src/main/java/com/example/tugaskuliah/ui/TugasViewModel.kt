package com.example.tugaskuliah.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tugaskuliah.data.PengaturanDataStore
import com.example.tugaskuliah.data.TugasDatabase
import com.example.tugaskuliah.data.TugasRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TugasViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TugasRepository(
        TugasDatabase.getInstance(application).tugasDao(),
        PengaturanDataStore(application)
    )
    private val _uiState = MutableStateFlow(TugasUiState())
    val uiState = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.tugas.collect { daftar ->
                _uiState.update { it.copy(daftar = daftar, sedangMemuat = false) }
            }
        }
        viewModelScope.launch {
            repository.jumlahBelumSelesai.collect { jumlah ->
                _uiState.update { it.copy(jumlahBelumSelesai = jumlah) }
            }
        }
        viewModelScope.launch {
            repository.namaMahasiswa.collect { nama ->
                _uiState.update { it.copy(namaTersimpan = nama) }
            }
        }
        viewModelScope.launch {
            repository.hanyaBelumSelesai.collect { aktif ->
                _uiState.update { it.copy(hanyaBelumSelesai = aktif) }
            }
        }
        viewModelScope.launch {
            val nama = repository.namaMahasiswa.first()
            _uiState.update { it.copy(namaInput = nama) }
        }
    }

    fun onEvent(event: TugasEvent) {
        when (event) {
            is TugasEvent.NamaTugasBerubah ->
                _uiState.update { it.copy(namaTugasInput = event.nilai, pesan = null) }
            is TugasEvent.MataKuliahBerubah ->
                _uiState.update { it.copy(mataKuliahInput = event.nilai, pesan = null) }
            is TugasEvent.NamaBerubah ->
                _uiState.update { it.copy(namaInput = event.nilai) }
            TugasEvent.Simpan -> simpan()
            is TugasEvent.MulaiUbah -> _uiState.update {
                it.copy(
                    tugasDiedit = event.tugas,
                    namaTugasInput = event.tugas.nama,
                    mataKuliahInput = event.tugas.mataKuliah,
                    pesan = null
                )
            }
            TugasEvent.BatalUbah -> kosongkanForm()
            is TugasEvent.Hapus -> {
                if (_uiState.value.tugasDiedit?.id == event.tugas.id) kosongkanForm()
                viewModelScope.launch { repository.hapus(event.tugas) }
            }
            is TugasEvent.Centang -> {
                val baru = event.tugas.copy(selesai = event.selesai)
                if (_uiState.value.tugasDiedit?.id == baru.id) {
                    _uiState.update { it.copy(tugasDiedit = baru) }
                }
                viewModelScope.launch { repository.ubah(baru) }
            }
            TugasEvent.SimpanNama ->
                viewModelScope.launch { repository.simpanNama(_uiState.value.namaInput) }
            is TugasEvent.FilterBerubah ->
                viewModelScope.launch { repository.simpanFilter(event.aktif) }
        }
    }

    private fun kosongkanForm() {
        _uiState.update {
            it.copy(tugasDiedit = null, namaTugasInput = "", mataKuliahInput = "", pesan = null)
        }
    }

    private fun simpan() {
        val s = _uiState.value
        val nama = s.namaTugasInput.trim()
        val matkul = s.mataKuliahInput.trim()
        if (nama.isEmpty() || matkul.isEmpty()) {
            _uiState.update { it.copy(pesan = "Nama tugas dan mata kuliah tidak boleh kosong") }
            return
        }
        viewModelScope.launch {
            val lama = s.tugasDiedit
            if (lama == null) repository.tambah(nama, matkul)
            else repository.ubah(lama.copy(nama = nama, mataKuliah = matkul))
            kosongkanForm()
            _uiState.update { it.copy(pesan = "Tugas tersimpan") }
        }
    }
}