package chavez.alma.pokedexlist.model.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class ImageDTO(
    @SerialName("front_default") val frontDefault: String,
    @SerialName("back_default") val backDefault: String
)
