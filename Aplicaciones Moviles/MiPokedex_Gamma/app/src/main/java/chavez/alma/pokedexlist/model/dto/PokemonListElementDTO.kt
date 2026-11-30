package chavez.alma.pokedexlist.model.dto

import kotlinx.serialization.Serializable


@Serializable
data class PokemonListElementDTO(val name: String, val url: String){

}