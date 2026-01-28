package dam.pmdm.prueba6.data.model

data class character (
    val name: String,
    val image: String
)

data class CharactersApiResponse(
    val results: List<character>
)