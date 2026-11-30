package chavez.alma.pokedexlist.model.dto

import kotlinx.serialization.Serializable


@Serializable
data class PokemonDTO(val name: String, val url: String){

}