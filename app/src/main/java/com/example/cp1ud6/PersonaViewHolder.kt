package com.example.cp1ud6

import android.view.View
import androidx.recyclerview.widget.RecyclerView.ViewHolder
import com.example.cp1ud6.databinding.PersonasBinding

class PersonaViewHolder(view: View):ViewHolder(view) {
    private val binding = PersonasBinding.bind(view)

    fun render(item: Persona){
        binding.tvPersona.text=item.nombre
        binding.tvDescripcion.text=item.descripcion
        binding.ivPersona.setImageResource(item.imagen)

    }
}