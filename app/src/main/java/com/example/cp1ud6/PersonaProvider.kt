package com.example.cp1ud6

class PersonaProvider {
    companion object{
        fun cargarLista():MutableList<Persona> {
            return mutableListOf(
                Persona("Carlos","Le gusta fumar",R.drawable.chica01)
            )
        }
    }

}