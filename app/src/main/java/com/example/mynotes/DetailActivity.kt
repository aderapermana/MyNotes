package com.example.mynotes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        val tvJudul: TextView = findViewById(R.id.tvDetailJudul)
        val tvIsi: TextView = findViewById(R.id.tvDetailIsi)
        val tvPrioritas: TextView = findViewById(R.id.tvDetailPrioritas)

        val judul = intent.getStringExtra("JUDUL")
        val isi = intent.getStringExtra("ISI")
        val prioritas = intent.getStringExtra("PRIORITAS")

        tvJudul.text = judul
        tvIsi.text = isi
        tvPrioritas.text = "Prioritas: $prioritas"
    }
}