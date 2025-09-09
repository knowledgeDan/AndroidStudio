package com.example.biodatadanish

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


class ResultActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ResultScreen(
                nama = intent.getStringExtra("NAMA") ?: "",
                alamat = intent.getStringExtra("ALAMAT") ?: "",
                tanggal = intent.getStringExtra("TANGGAL") ?: "",
                gender = intent.getStringExtra("GENDER") ?: "",
                agama = intent.getStringExtra("AGAMA") ?: ""
            )
        }
    }
}

@Composable
fun ResultScreen(nama: String, alamat: String, tanggal: String, gender: String, agama: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Nama: $nama", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Alamat: $alamat", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Tanggal Lahir: $tanggal", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Jenis Kelamin: $gender", style = MaterialTheme.typography.bodyLarge)
        Text(text = "Agama: $agama", style = MaterialTheme.typography.bodyLarge)
    }
}
