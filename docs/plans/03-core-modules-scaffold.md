# Step 03 — Core Modules Scaffold

**Status:** Done

## Context

Steps 01 and 02 set up the version catalog and the `build-logic` convention plugins. Until now only `:app` consumed them.

This step created the five shared `:core:*` modules as **empty shells** that apply those conventions, establishing the architectural seams the rest of the project will fill in over later steps. The shells:
- prove every convention plugin works on a non-`:app` module,
- give later feature steps a place to declare dependencies without inventing modules ad hoc,
- match the architecture from the `android-module-structure` skill.

No production code was written. Each module is just `build.gradle.kts` (+ `AndroidManifest.xml` for Android modules) wired into the root build.

## Decisions locked in this step
- **Scope**: all 5 core modules in one step.
- **Module path style**: nested colon paths — `:core:domain`, `:core:data`, etc. → directories `core/domain/`, `core/data/`, etc.
- **Per-module convention assignment**:

| Module | Conventions | Why |
|---|---|---|
| `:core:domain` | `edex.jvm.library` | Pure Kotlin/JVM. |
| `:core:data` | `edex.android.library` | Will hold shared data infra (Ktor client factory, shared DTOs) needing Android context types later. |
| `:core:database` | `edex.android.library` | Will host the shared Room DB; the Room convention will be added on top later. |
| `:core:presentation` | `edex.android.library` + `edex.compose` | Will host `ObserveAsEvents`, `UiText`, etc. |
| `:core:design-system` | `edex.android.library` + `edex.compose` | Will host theme, colors, typography, shared composables. |

- **Namespaces**: `com.mmunoz.edex.core.<module>`. `:core:design-system`'s namespace is `com.mmunoz.edex.core.designsystem` (Android namespaces can't contain dashes).
- **Source files**: none. Empty source sets compile fine.
- **`:app` was not touched** — wiring `:app → :core:*` happens organically when the first feature needs it.

## What changed
- New: `core/domain/build.gradle.kts`.
- New: `core/data/build.gradle.kts` + `core/data/src/main/AndroidManifest.xml`.
- New: `core/database/build.gradle.kts` + `core/database/src/main/AndroidManifest.xml`.
- New: `core/presentation/build.gradle.kts` + `core/presentation/src/main/AndroidManifest.xml`.
- New: `core/design-system/build.gradle.kts` + `core/design-system/src/main/AndroidManifest.xml`.
- Edited: `settings.gradle.kts` — five `include(...)` lines added after `include(":app")`.

## Verification (recorded)
1. `./gradlew projects` — all 5 modules listed under `:core` alongside `:app` and the `:build-logic:convention` included build.
2. `./gradlew :core:domain:assemble` — pure-JVM module assembled.
3. `./gradlew :core:data:assembleDebug :core:database:assembleDebug` — Android library modules assembled.
4. `./gradlew :core:presentation:assembleDebug :core:design-system:assembleDebug` — Compose+library combo assembled on non-`:app` modules.
5. `./gradlew :app:assembleDebug` — `:app` still builds.

## Explicitly out of scope (deferred)
- Any code inside any core module — Result/Error types, UiText, theme objects, etc. each come in dedicated future steps.
- Wiring `:app` to depend on any core module — wait until there's a real reason.
- `edex.android.feature`, `edex.room`, `edex.ksp`, `edex.koin`, `edex.ktor`, `edex.kotlinx-serialization` conventions — separate steps when the libraries are added to the catalog.
- Creating any `:feature:*` module.

## Critical files
- `core/domain/build.gradle.kts`
- `core/data/build.gradle.kts` + `core/data/src/main/AndroidManifest.xml`
- `core/database/build.gradle.kts` + `core/database/src/main/AndroidManifest.xml`
- `core/presentation/build.gradle.kts` + `core/presentation/src/main/AndroidManifest.xml`
- `core/design-system/build.gradle.kts` + `core/design-system/src/main/AndroidManifest.xml`
- `settings.gradle.kts`

## What comes next (preview)
- **Step 04 — `core:domain` Result/Error types**: add the generic `Result<T, E>` wrapper, `DataError` sealed types, `EmptyResult`, and the `map`/`onSuccess`/`onFailure` helpers per the `android-error-handling` skill. First *code* in the project beyond the template.
- **Step 05+ — incremental seeding** of each core module as future features need it (theme into `:core:design-system`, `UiText`/`ObserveAsEvents` into `:core:presentation`, Ktor client factory into `:core:data` alongside the `edex.ktor` convention, Room scaffolding into `:core:database` alongside the `edex.room` convention).
- **Step N — first feature** (likely Pokémon list) — adds `:feature:pokedex:domain/data/presentation` triplet and the `edex.koin` + `edex.android.feature` conventions.
