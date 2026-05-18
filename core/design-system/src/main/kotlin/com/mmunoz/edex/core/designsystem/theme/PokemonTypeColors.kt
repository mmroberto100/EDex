package com.mmunoz.edex.core.designsystem.theme

import androidx.compose.ui.graphics.Color

data class PokemonTypeColors(
    val background: Color,
    val chip: Color,
)

private val NeutralFallback = PokemonTypeColors(
    background = Color(0xFFB0B6C1),
    chip = Color(0xFF8A91A0),
)

// Grass + Fire come from the Step 05 list-screen screenshots (stylized).
// The other 16 use canonical Pokémon type colors as starting values —
// restyle in a follow-up step when more visual references arrive.
val pokemonTypeColors: Map<String, PokemonTypeColors> = mapOf(
    "normal" to PokemonTypeColors(Color(0xFFA8A77A), Color(0xFF878764)),
    "fire" to PokemonTypeColors(Color(0xFFEA5A6E), Color(0xFFD14758)),
    "water" to PokemonTypeColors(Color(0xFF6390F0), Color(0xFF4B78D3)),
    "grass" to PokemonTypeColors(Color(0xFF4FD3A4), Color(0xFF3FB58B)),
    "electric" to PokemonTypeColors(Color(0xFFF7D02C), Color(0xFFD9B520)),
    "ice" to PokemonTypeColors(Color(0xFF96D9D6), Color(0xFF77BAB7)),
    "fighting" to PokemonTypeColors(Color(0xFFC22E28), Color(0xFFA22420)),
    "poison" to PokemonTypeColors(Color(0xFFA33EA1), Color(0xFF853283)),
    "ground" to PokemonTypeColors(Color(0xFFE2BF65), Color(0xFFC1A14F)),
    "flying" to PokemonTypeColors(Color(0xFFA98FF3), Color(0xFF8A71D3)),
    "psychic" to PokemonTypeColors(Color(0xFFF95587), Color(0xFFD9416F)),
    "bug" to PokemonTypeColors(Color(0xFFA6B91A), Color(0xFF879A12)),
    "rock" to PokemonTypeColors(Color(0xFFB6A136), Color(0xFF96832A)),
    "ghost" to PokemonTypeColors(Color(0xFF735797), Color(0xFF5C4279)),
    "dragon" to PokemonTypeColors(Color(0xFF6F35FC), Color(0xFF581FE0)),
    "dark" to PokemonTypeColors(Color(0xFF705746), Color(0xFF584336)),
    "steel" to PokemonTypeColors(Color(0xFFB7B7CE), Color(0xFF9999B2)),
    "fairy" to PokemonTypeColors(Color(0xFFD685AD), Color(0xFFB76A8E)),
)

fun typeColorsFor(key: String): PokemonTypeColors {
    return pokemonTypeColors[key.lowercase()] ?: NeutralFallback
}
