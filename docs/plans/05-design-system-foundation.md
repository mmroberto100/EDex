# Step 05 — `:core:design-system` Foundation

**Status:** Done

## Context

The user shared five screenshots of the Pokédex list screen (brand navy titles, white surface, mint-green and salmon-red type cards, indigo FAB, soft skeleton loading state, geometric humanist typography). This step extracted those references into **design tokens** that live in `:core:design-system`, so every future screen paints from a single source of truth.

`:core:design-system` was scaffolded as empty `edex.android.library` + `edex.compose` in Step 03. This step seeded it with: brand colors, Plus Jakarta Sans typography, Material 3 shapes, `EdexTheme`, the 18-type Pokémon color palette, and `@Preview` composables.

**No actual screen components** in this step — Pokémon-card, chips, FAB, top-bar all belong to the feature that owns them. Tokens and theme only.

## Decisions locked
- **Font**: Plus Jakarta Sans via `androidx.compose.ui:ui-text-google-fonts` (Downloadable Fonts API through Google Play Services).
- **Brand palette extracted from screenshots**: `BrandNavy #1F2235`, `BrandSurface #FFFFFF`, `BrandWatermark #EEF1F4`, `BrandAccent #5C4FE0`.
- **Grass + Fire** type colors come from the screenshots: `Grass card #4FD3A4` / `chip #3FB58B`; `Fire card #EA5A6E` / `chip #D14758`.
- **The other 16 Pokémon types**: canonical Pokémon type colors as starting values (restyle in a follow-up step when more references arrive).
- **Dark theme**: skipped this step; `lightColorScheme` only.
- **Type identifier**: lowercase `String` keys (matches PokeAPI). `PokemonType` enum deferred to `:feature:pokedex:domain`.
- **Library deps**: declared directly in `:core:design-system/build.gradle.kts`. Not promoted to `edex.compose` convention yet.

## What was added

**Catalog (`gradle/libs.versions.toml`)**:
- New `[libraries]` entry: `androidx-compose-ui-text-google-fonts` → `androidx.compose.ui:ui-text-google-fonts` (version via Compose BOM).

**`core/design-system/build.gradle.kts`**: added `dependencies { … }` block for material3, ui, ui-graphics, ui-text-google-fonts.

**New Kotlin files** under `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/`:
- `theme/Color.kt` — brand tokens + `LightEdexColorScheme`.
- `theme/Type.kt` — `GoogleFont.Provider`, `PlusJakartaSansFontFamily`, `EdexTypography` (display/headline/title/body/label).
- `theme/Shape.kt` — `EdexShapes` with extraSmall/small/medium (16dp = card)/large/extraLarge.
- `theme/PokemonTypeColors.kt` — `PokemonTypeColors(background, chip)` data class, 18-entry map keyed by lowercase type name, `typeColorsFor(key)` helper with neutral fallback.
- `theme/EdexTheme.kt` — `@Composable fun EdexTheme(content)` wrapping MaterialTheme.
- `preview/DesignSystemPreview.kt` — `PalettePreview`, `TypographyPreview`, `PokemonTypeColorsPreview`.

**New resources** under `core/design-system/src/main/res/values/`:
- `font_certs.xml` — standard `com_google_android_gms_fonts_certs` arrays (canonical dev + prod cert hashes).
- `preloaded_fonts.xml` — empty array scaffold required by the Downloadable Fonts pipeline.

## Verification (recorded)
1. `./gradlew :core:design-system:compileDebugKotlin` — Kotlin compiles.
2. `./gradlew :core:design-system:assembleDebug` — non-empty AAR produced.
3. `./gradlew :app:assembleDebug` — no regression.
4. **Manual** in Android Studio: open `DesignSystemPreview.kt` to verify palette + typography + 18 type cards render.

## Explicitly out of scope (deferred)
- Dark theme.
- Bundled Plus Jakarta Sans TTFs (currently Downloadable Fonts).
- Pokémon card / type chip / FAB / top bar / skeleton-loading composables — lives in `:feature:pokedex:presentation`.
- Pokéball watermark SVG asset.
- Motion/animation specs (captured in plan only).
- `PokemonType` domain enum — lands with `:feature:pokedex:domain`.
- Promoting material3/ui to the `edex.compose` convention.
- Testing toolchain — Step 06.
- Wiring `:app` to depend on `:core:design-system`.

## Critical files
- `gradle/libs.versions.toml`
- `core/design-system/build.gradle.kts`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/theme/Color.kt`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/theme/Type.kt`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/theme/Shape.kt`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/theme/PokemonTypeColors.kt`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/theme/EdexTheme.kt`
- `core/design-system/src/main/kotlin/com/mmunoz/edex/core/designsystem/preview/DesignSystemPreview.kt`
- `core/design-system/src/main/res/values/font_certs.xml`
- `core/design-system/src/main/res/values/preloaded_fonts.xml`

## What comes next (preview)
- **Step 06 — Testing toolchain** (postponed): JUnit 5 + Turbine + AssertK + `kotlinx-coroutines-test` catalog entries, `edex.jvm.test` / `edex.android.test` conventions, retroactive tests for Step 04's Result helpers.
- **Step 07 — `:core:presentation` `UiText` + `ObserveAsEvents`**.
- **Step 08+ — First feature module** so the tokens get exercised on a real list screen. Detail screen follows once the GIF arrives.
- **Design-system iteration** — restyle the 16 non-Grass/non-Fire type colors when more references come; add dark theme; Pokéball watermark vector asset; possibly bundle Plus Jakarta Sans TTFs.
