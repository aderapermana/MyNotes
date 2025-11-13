package com.example.mynotes

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class NoteAdapter(private val listener: OnItemClickListener) :
    RecyclerView.Adapter<NoteAdapter.NoteViewHolder>() {

    private val daftarCatatan = NoteRepository.daftarCatatan

    class NoteViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvItemJudul)
        val tvPrioritas: TextView = itemView.findViewById(R.id.tvItemPrioritas)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): NoteViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_row_note, parent, false)
        return NoteViewHolder(view)
    }

    override fun getItemCount(): Int {
        return daftarCatatan.size
    }

    override fun onBindViewHolder(holder: NoteViewHolder, position: Int) {
        val catatan = daftarCatatan[position]
        holder.tvJudul.text = catatan.judul
        holder.tvPrioritas.text = "Prioritas: ${catatan.prioritas}"

        holder.itemView.setOnClickListener {
            listener.onItemClick(catatan)
        }
    }

    interface OnItemClickListener {
        fun onItemClick(note: Note)
    }
}