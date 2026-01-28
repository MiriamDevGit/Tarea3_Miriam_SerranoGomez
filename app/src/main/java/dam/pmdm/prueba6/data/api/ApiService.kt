package dam.pmdm.prueba6.data.api

import dam.pmdm.prueba6.data.model.EpisodesApiResponse
import retrofit2.http.GET

interface ApiService {

    /*@GET("character")
    suspend fun getCharacters(): CharactersApiResponse*/

    @GET("episode")
    suspend fun getEpisodes(): EpisodesApiResponse
}