package com.example.daftarbuahinteraktif

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Toast

class MainActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var  editTextBuah: EditText
    private lateinit var buttonTambah: Button

    private val daftarBuah = mutableListOf(
        "Apel", "Pisang", "Jeruk", "Mangga", "Anggur",
        "Semangka", "Melon", "Pepaya", "Jambu", "Nanas",
        "Durian", "Rambutan", "Manggis", "Salak", "Markisa"
        )

    private lateinit var adapter: ArrayAdapter<String>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        listView = findViewById(R.id.listViewBuah)
        editTextBuah = findViewById(R.id.editTextBuah)
        buttonTambah = findViewById(R.id.buttonTambah)

        adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            daftarBuah
        )

        listView.adapter = adapter

        listView.setOnItemClickListener{ parent, _, position, _ ->
            val buahTerpilih = parent.getItemAtPosition(position) as String
            Toast.makeText(this, "Anda Memilih $buahTerpilih", Toast.LENGTH_SHORT).show()
        }

        buttonTambah.setOnClickListener {
            val buahBaru = editTextBuah.text.toString().trim()
            if (buahBaru.isNotEmpty()) {
                daftarBuah.add(buahBaru)
                adapter.notifyDataSetChanged()
                editTextBuah.text.clear()
            } else {
                Toast.makeText(this, "Masukan nama buah terlebih dahulu", Toast.LENGTH_SHORT).show()
            }
        }
    }
}