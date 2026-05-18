package com.mmunoz.edex.core.designsystem.preview

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.mmunoz.edex.core.designsystem.theme.BrandAccent
import com.mmunoz.edex.core.designsystem.theme.BrandNavy
import com.mmunoz.edex.core.designsystem.theme.BrandSurface
import com.mmunoz.edex.core.designsystem.theme.BrandWatermark
import com.mmunoz.edex.core.designsystem.theme.EdexTheme
import com.mmunoz.edex.core.designsystem.theme.PokemonTypeColors
import com.mmunoz.edex.core.designsystem.theme.pokemonTypeColors

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun PalettePreview() {
    EdexTheme {
        Surface {
            Column(Modifier.padding(16.dp)) {
                Text("Palette", style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.height(16.dp))
                Swatch("BrandNavy #1F2235", BrandNavy)
                Swatch("BrandSurface #FFFFFF", BrandSurface)
                Swatch("BrandWatermark #EEF1F4", BrandWatermark)
                Swatch("BrandAccent #5C4FE0", BrandAccent)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360)
@Composable
private fun TypographyPreview() {
    EdexTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text("displayLarge — Pokedex", style = MaterialTheme.typography.displayLarge)
                Text("headlineMedium — Pokedex", style = MaterialTheme.typography.headlineMedium)
                Text("titleLarge — Bulbasaur", style = MaterialTheme.typography.titleLarge)
                Text("titleMedium — Bulbasaur", style = MaterialTheme.typography.titleMedium)
                Text("bodyLarge — descriptive body copy", style = MaterialTheme.typography.bodyLarge)
                Text("bodyMedium — descriptive body copy", style = MaterialTheme.typography.bodyMedium)
                Text("labelLarge — Grass", style = MaterialTheme.typography.labelLarge)
                Text("labelMedium — Grass", style = MaterialTheme.typography.labelMedium)
                Text("labelSmall — Grass", style = MaterialTheme.typography.labelSmall)
            }
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 1300)
@Composable
private fun PokemonTypeColorsPreview() {
    EdexTheme {
        Surface {
            Column(
                modifier = Modifier.padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(
                    "Pokémon type colors (18)",
                    style = MaterialTheme.typography.titleLarge,
                )
                Spacer(Modifier.height(8.dp))
                pokemonTypeColors.forEach { (key, colors) ->
                    TypeCard(key, colors)
                }
            }
        }
    }
}

@Composable
private fun Swatch(label: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(color),
        )
        Spacer(Modifier.width(12.dp))
        Text(label, style = MaterialTheme.typography.bodyMedium)
    }
}

@Composable
private fun TypeCard(name: String, colors: PokemonTypeColors) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(colors.background)
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(
            name.replaceFirstChar { it.titlecase() },
            style = MaterialTheme.typography.titleMedium,
            color = Color.White,
        )
        Spacer(Modifier.width(12.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(colors.chip)
                .padding(horizontal = 10.dp, vertical = 4.dp),
        ) {
            Text(
                "chip",
                style = MaterialTheme.typography.labelSmall,
                color = Color.White,
            )
        }
    }
}
