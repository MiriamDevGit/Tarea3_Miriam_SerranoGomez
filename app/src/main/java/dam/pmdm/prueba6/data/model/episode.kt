package dam.pmdm.prueba6.data.model

data class episode(
    val name: String,
    val episode: String,
    val air_date: String
)

data class EpisodesApiResponse(
    val results: List<episode>
)