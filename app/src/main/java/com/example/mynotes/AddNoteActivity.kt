package com.example.mynotes

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup

class AddNoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_note)

        val etJudul: EditText = findViewById(R.id.etJudul)
        val etIsi: EditText = findViewById(R.id.etIsi)
        val rgPrioritas: RadioGroup = findViewById(R.id.rgPrioritas)
        val btnSimpan: Button = findViewById(R.id.btnSimpan)

        btnSimpan.setOnClickListener {
            val judul = etJudul.text.toString()
            val isi = etIsi.text.toString()

            val idRadioTerpilih = rgPrioritas.checkedRadioButtonId
            val rbTerpilih: RadioButton = findViewById(idRadioTerpilih)
            val prioritas = rbTerpilih.text.toString()

            val catatanBaru = Note(judul, isi, prioritas)

            NoteRepository.daftarCatatan.add(catatanBaru)

            finish()
        }
    }
}