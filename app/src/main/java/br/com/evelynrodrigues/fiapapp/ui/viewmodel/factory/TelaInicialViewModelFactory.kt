package br.com.evelynrodrigues.fiapapp.ui.viewmodel.factory

import br.com.evelynrodrigues.fiapapp.data.repository.UsuarioDataStorePreferences
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider

class TelaInicialViewModelFactory(
    private val usuarioDataStorePreferences: UsuarioDataStorePreferences
) : ViewModelProvider.Factory {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(TelaInicialViewModelFactory::class.java)) {
            return TelaInicialViewModelFactory(usuarioDataStorePreferences) as T
        }
        throw IllegalArgumentException("ViewModel desconhecido")
    }
}