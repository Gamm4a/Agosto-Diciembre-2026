package chavez.alma.pokedexlist.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import chavez.alma.pokedexlist.R
import chavez.alma.pokedexlist.model.data.CompanionPrefecences
import chavez.alma.pokedexlist.model.data.retrofit.RetroFitClient
import chavez.alma.pokedexlist.model.domain.Pokemon
import chavez.alma.pokedexlist.model.dto.AbilityDTO
import chavez.alma.pokedexlist.model.dto.TypeDTO
import kotlinx.coroutines.launch

class PokemonDetailViewModel(
    private val companitionDataStore: CompanionPrefecences, private val pokemonNumber: Int = 0
) : ViewModel() {
    private val api = RetroFitClient.apiService

    var pokemon by mutableStateOf<Pokemon?>(null)
    var statusPokemon by mutableStateOf("")
    private set
    fun saveCompanion(pokemon: Pokemon) {
        viewModelScope.launch {
            companitionDataStore.saveCompanion(pokemon)
        }

    }


    fun loadPokemon() {
        viewModelScope.launch {
            try {
                val response = api.getPokemon(pokemonNumber = pokemonNumber)
                if (response.isSuccessful) {
                    val pokemonDTO = response.body()
                    val pokemon = Pokemon(
                        name = pokemonDTO?.name ?: "",
                        number = pokemonDTO?.number ?: 0,
                        type = toStringType(pokemonDTO?.types),
                        description = "Descripción No disponible",
                        height = pokemonDTO?.height ?: 0f,
                        weight = pokemonDTO?.weight ?: 0f,
                        favorite = false,
                        ability = toStringAbility(pokemonDTO?.abilities),
                        image = R.drawable.wtp,
                        sqlImage = null,
                        imageURl = pokemonDTO?.image?.frontDefault
                    )

                }else{
                    statusPokemon ="Error en la petición: ${response.code()}"
                }
            }catch (e: Exception){
                statusPokemon = "Error de red "
                Log.e("ERROR PETICIÓN", e.toString())
            }
        }
    }

    fun toStringType(typeArray: Array<TypeDTO>?): String {
        var type = ""
        if (typeArray != null) {

            for (a: TypeDTO in typeArray) {
                type += a.type.name + "/"

            }
        }
        return type
    }

    fun toStringAbility(abilityArray: Array<AbilityDTO>?): String{
        var ability =""
        if  (abilityArray != null){
            for(a: AbilityDTO in abilityArray){
                ability += a.ability.name +", "
            }
        }
    }

}