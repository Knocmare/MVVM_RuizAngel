package ruiz.angel.mvvm_ruizangel.data

import ruiz.angel.mvvm_ruizangel.data.models.Pokemon

class PokemonRepository {
    private val pokemons = mutableListOf<Pokemon>()

    fun addPokemon(pokemon: Pokemon) {
        pokemons.add(pokemon)
    }

    fun getPokemons(): List<Pokemon> = pokemons.toList()
}