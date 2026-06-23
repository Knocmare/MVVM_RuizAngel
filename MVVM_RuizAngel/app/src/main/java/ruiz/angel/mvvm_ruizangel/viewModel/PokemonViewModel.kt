package ruiz.angel.mvvm_ruizangel.viewModel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import ruiz.angel.mvvm_ruizangel.data.PokemonRepository

class PokemonViewModel: ViewModel() {
    val repository = PokemonRepository()

    private val _name = MutableStateFlow<String>("")
    val name: StateFlow<String> = _name
}