package com.example.biodatadanish

import android.app.DatePickerDialog
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import java.util.*
import androidx.compose.ui.platform.LocalContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            BiodataForm(
                onSubmit = { nama, alamat, tanggal, gender, agama ->
                    val intent = Intent(this, ResultActivity::class.java).apply {
                        putExtra("NAMA", nama)
                        putExtra("ALAMAT", alamat)
                        putExtra("TANGGAL", tanggal)
                        putExtra("GENDER", gender)
                        putExtra("AGAMA", agama)
                    }
                    startActivity(intent)
                }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BiodataForm(
    onSubmit: (String, String, String, String, String) -> Unit
) {
    var nama by remember { mutableStateOf("") }
    var alamat by remember { mutableStateOf("") }
    var tanggal by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var agama by remember { mutableStateOf("") }

    val agamaList = listOf("Islam", "Kristen", "Katolik", "Hindu", "Budha", "Konghucu", "Lainnya")
    var expanded by remember { mutableStateOf(false) }

    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        OutlinedTextField(
            value = nama,
            onValueChange = { nama = it },
            label = { Text("Nama Lengkap") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = alamat,
            onValueChange = { alamat = it },
            label = { Text("Alamat") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = tanggal,
            onValueChange = {},
            label = { Text("Tanggal Lahir") },
            modifier = Modifier.fillMaxWidth(),
            enabled = false,
            readOnly = true
        )

        Button(
            onClick = {
                val cal = Calendar.getInstance()
                DatePickerDialog(
                    context,
                    { _, y, m, d -> tanggal = "$d/${m + 1}/$y" },
                    cal.get(Calendar.YEAR),
                    cal.get(Calendar.MONTH),
                    cal.get(Calendar.DAY_OF_MONTH)
                ).show()
            }
        ) {
            Text("Pilih Tanggal")
        }

        // Gender
        Text("Jenis Kelamin")
        Row {
            RadioButton(
                selected = gender == "Laki-laki",
                onClick = { gender = "Laki-laki" }
            )
            Text("Laki-laki", modifier = Modifier.padding(end = 16.dp))

            RadioButton(
                selected = gender == "Perempuan",
                onClick = { gender = "Perempuan" }
            )
            Text("Perempuan")
        }

        // Dropdown Agama
        ExposedDropdownMenuBox(
            expanded = expanded,
            onExpandedChange = { expanded = it }
        ) {
            OutlinedTextField(
                value = agama,
                onValueChange = {},
                readOnly = true,
                label = { Text("Agama") },
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth()
            )
            ExposedDropdownMenu(
                expanded = expanded,
                onDismissRequest = { expanded = false }
            ) {
                agamaList.forEach {
                    DropdownMenuItem(
                        text = { Text(it) },
                        onClick = {
                            agama = it
                            expanded = false
                        }
                    )
                }
            }
        }

        Button(
            onClick = {
                if (nama.isNotEmpty() && alamat.isNotEmpty() && tanggal.isNotEmpty() && gender.isNotEmpty() && agama.isNotEmpty()) {
                    onSubmit(nama, alamat, tanggal, gender, agama)
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Simpan")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun BiodataFormPreview() {
    // Dummy onSubmit supaya bisa jalan di Preview
    BiodataForm(onSubmit = { _, _, _, _, _ -> })
}
