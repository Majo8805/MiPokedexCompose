package enriquez.mariajose.mipokedexcompose.model.data.retrofit

import enriquez.mariajose.mipokedexcompose.model.data.dto.PokemonListElementDTO
import enriquez.mariajose.mipokedexcompose.model.domain.Pokemon
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {
    @GET("pokemon/{id}")
    suspend fun getPokemon(@Path("id") pokemonNumber: Int): Response<Pokemon>

    @GET("pokemon")
    suspend fun getPokemons(): Response<List<PokemonListElementDTO>>
}