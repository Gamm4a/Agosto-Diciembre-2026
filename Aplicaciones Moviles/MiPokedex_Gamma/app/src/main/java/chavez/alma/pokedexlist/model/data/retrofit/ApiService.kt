package chavez.alma.pokedexlist.model.data.retrofit

import chavez.alma.pokedexlist.model.domain.Pokemon
import chavez.alma.pokedexlist.model.dto.PokemonDTO
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path


interface ApiService {

    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") pokemonNumber: Int): Response<Pokemon>


    @GET("pokemon")
    suspend fun getAllPokemons(): Response<List<PokemonDTO>>


}