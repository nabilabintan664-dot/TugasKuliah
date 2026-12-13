package com.example.tugaskuliah.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun TugasScreen(viewModel: TugasViewModel = viewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    TugasContent(state, viewModel::onEvent)
}

@Composable
fun TugasContent(state: TugasUiState, onEvent: (TugasEvent) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            "🎀 Daftar Tugas Kuliah",
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.primary
        )
        Text("Nama: ${state.namaTersimpan.ifBlank { "belum diatur" }}")
        OutlinedTextField(
            value = state.namaInput,
            onValueChange = { onEvent(TugasEvent.NamaBerubah(it)) },
            label = { Text("Nama mahasiswa") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { onEvent(TugasEvent.SimpanNama) }) { Text("Simpan nama") }

        HorizontalDivider()

        OutlinedTextField(
            value = state.namaTugasInput,
            onValueChange = { onEvent(TugasEvent.NamaTugasBerubah(it)) },
            label = { Text("Nama tugas") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = state.mataKuliahInput,
            onValueChange = { onEvent(TugasEvent.MataKuliahBerubah(it)) },
            label = { Text("Mata kuliah") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { onEvent(TugasEvent.Simpan) }) {
                Text(if (state.tugasDiedit == null) "Simpan" else "Perbarui")
            }
            if (state.tugasDiedit != null) {
                TextButton(onClick = { onEvent(TugasEvent.BatalUbah) }) { Text("Batal") }
            }
        }
        state.pesan?.let {
            Text(
                it,
                color = if (it.contains("kosong")) MaterialTheme.colorScheme.error
                else MaterialTheme.colorScheme.primary
            )
        }

        HorizontalDivider()

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("Hanya yang belum selesai", modifier = Modifier.weight(1f))
            Switch(
                checked = state.hanyaBelumSelesai,
                onCheckedChange = { onEvent(TugasEvent.FilterBerubah(it)) }
            )
        }
        Text("Belum selesai: ${state.jumlahBelumSelesai}", fontWeight = FontWeight.SemiBold)

        when {
            state.sedangMemuat -> CircularProgressIndicator()
            state.daftar.isEmpty() -> Text("Tidak ada tugas.")
            else -> state.daftar.forEach { tugas ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = tugas.selesai,
                            onCheckedChange = { onEvent(TugasEvent.Centang(tugas, it)) }
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                tugas.nama,
                                fontWeight = FontWeight.SemiBold,
                                textDecoration = if (tugas.selesai) TextDecoration.LineThrough else null
                            )
                            Text(tugas.mataKuliah)
                        }
                        TextButton(onClick = { onEvent(TugasEvent.MulaiUbah(tugas)) }) { Text("Ubah") }
                        TextButton(onClick = { onEvent(TugasEvent.Hapus(tugas)) }) { Text("Hapus") }
                    }
                }
            }
        }
    }
}