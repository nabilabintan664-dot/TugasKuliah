package com.example.tugaskuliah.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "pengaturan_tugas")

private val NAMA = stringPreferencesKey("nama_mahasiswa")
private val FILTER = booleanPreferencesKey("hanya_belum_selesai")

class PengaturanDataStore(private val context: Context) {
    val namaMahasiswa: Flow<String> = context.dataStore.data.map { it[NAMA] ?: "" }
    val hanyaBelumSelesai: Flow<Boolean> = context.dataStore.data.map { it[FILTER] ?: false }

    suspend fun simpanNama(nama: String) {
        context.dataStore.edit { it[NAMA] = nama.trim() }
    }

    suspend fun simpanFilter(aktif: Boolean) {
        context.dataStore.edit { it[FILTER] = aktif }
    }
}