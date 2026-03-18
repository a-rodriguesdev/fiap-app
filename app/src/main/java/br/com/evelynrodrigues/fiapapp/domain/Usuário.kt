package br.com.evelynrodrigues.fiapapp.domain

data class Usuario(
    val nome: String = "",
    val email: String = "",
    val idade: Int = 0,
    val temaEscuro: Boolean = false
)