package chavez.alma.pokedexlist.model.data.retrofit

import chavez.alma.pokedexlist.model.dto.ListElementDTO
import chavez.alma.pokedexlist.model.dto.PokemonDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


interface ApiService {

    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") pokemonNumber: Int): Response<PokemonDTO>


    @GET("pokemon")
    suspend fun getAllPokemons(): Response<List<ListElementDTO>>


}