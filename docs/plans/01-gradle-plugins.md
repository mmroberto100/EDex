# Step 01 — Gradle Plugins for build-logic Convention Plugins

**Status:** Done

## Context

`EDex` is a personal practice Android app based on the PokeAPI (`https://pokeapi.co/docs/v2`). It will never ship to Play Store — its purpose is to drill clean architecture, MVI, Coroutines/Flow, Ktor, Room, offline-first, Compose, animations, adaptive layouts (phone/tablet · portrait/landscape), testing, and per-feature modularization.

The project started as a fresh Android Studio template (single `:app` module, Compose enabled, AGP 9.2.1, Kotlin 2.2.10, Gradle 9.4.1, compileSdk 36, minSdk 34, JVM 11).

Each new feature and infra concern is planned and executed as its own small step, with the plan file checked into `docs/plans/` so we accumulate a versioned reference of every architectural decision.

This step laid down only the *Gradle plugins* — declared in `gradle/libs.versions.toml` — that the future `build-logic` convention plugins will consume. Nothing is wired up yet; no `build-logic` module is created here. That comes in Step 02.

## Decisions locked in this step
- **Platform**: Android-only (domain modules will be pure Kotlin/JVM, not KMP).
- **JVM toolchain**: JDK 17 (applied centrally in Step 02 via convention plugins, not here).
- **DI**: Koin · **Networking**: Ktor · **DB**: Room · **Serialization**: KotlinX Serialization. Runtime library coordinates added later as each feature needs them.
- **Plan tracking**: each step gets a markdown file under `docs/plans/`; `INDEX.md` lists them in order.

## Scope — what changed

A. **`gradle/libs.versions.toml`** — additions only.

**New `[versions]` entries:**
- `ksp = "2.2.10-2.0.2"` (matches Kotlin 2.2.10).
- `room = "2.8.4"` (latest stable; ships the first-party Gradle plugin).

**New `[plugins]` entries** (consumed by future convention plugins):
| Catalog key | Plugin ID | Used by future convention plugin |
|---|---|---|
| `android-library` | `com.android.library` | `android-library`, `android-feature` |
| `kotlin-android` | `org.jetbrains.kotlin.android` | `android-library`, `android-application`, `android-feature` |
| `kotlin-jvm` | `org.jetbrains.kotlin.jvm` | `jvm-library` (for domain modules) |
| `kotlin-serialization` | `org.jetbrains.kotlin.plugin.serialization` | `kotlinx-serialization` |
| `ksp` | `com.google.devtools.ksp` | `room` |
| `room` | `androidx.room` | `room` |

Existing entries kept as-is: `android-application`, `kotlin-compose`.

**New `[libraries]` entries** — Gradle-plugin artifacts that `build-logic` will list as `compileOnly` classpath deps so its convention plugins can apply other plugins programmatically (NIA-style pattern):
| Catalog key | Maven coordinate | Version ref |
|---|---|---|
| `android-gradle-plugin` | `com.android.tools.build:gradle` | `agp` |
| `kotlin-gradle-plugin` | `org.jetbrains.kotlin:kotlin-gradle-plugin` | `kotlin` |
| `compose-compiler-gradle-plugin` | `org.jetbrains.kotlin:compose-compiler-gradle-plugin` | `kotlin` |
| `kotlin-serialization-gradle-plugin` | `org.jetbrains.kotlin:kotlin-serialization` | `kotlin` |
| `ksp-gradle-plugin` | `com.google.devtools.ksp:com.google.devtools.ksp.gradle.plugin` | `ksp` |
| `room-gradle-plugin` | `androidx.room:room-gradle-plugin` | `room` |

B. **`docs/plans/INDEX.md`** — created.

C. **`docs/plans/01-gradle-plugins.md`** — this file.

No other files were changed. No new modules, no source changes, no version bumps to existing entries.

## Explicitly out of scope (deferred)
- Creating the `build-logic` module → **Step 02**.
- Writing convention plugin classes (`AndroidApplicationConventionPlugin`, etc.) → **Step 02**.
- Bumping JVM toolchain 11 → 17 → done centrally in Step 02 via the convention plugins.
- Adding library coordinates for runtime deps (Koin, Ktor, Room runtime, JUnit5, Turbine, AssertK, Coil, etc.) → added in their respective feature/infra steps as needed.
- Module split (`:core:*`, `:feature:*`) → later steps, per feature.
- App package rename or any source changes → out of scope.

## Critical files
- `gradle/libs.versions.toml` — edited (additions only).
- `docs/plans/INDEX.md` — new.
- `docs/plans/01-gradle-plugins.md` — new.

## Verification
1. `./gradlew --refresh-dependencies help` — catalog parses cleanly.
2. `./gradlew :app:dependencies --configuration releaseRuntimeClasspath` — `:app` resolves without regression (only catalog entries added; nothing consumes them yet).
3. `docs/plans/INDEX.md` and `docs/plans/01-gradle-plugins.md` exist.

## What comes next (preview)
- **Step 02 — `build-logic`**: create the included build, write the convention plugins (`android.application`, `android.library`, `android.feature`, `jvm.library`, `compose`, `koin`, `ktor`, `room`, `kotlinx.serialization`), set the JDK 17 toolchain centrally, and migrate `:app` to apply the new conventions.
- **Step 03 — Core modules scaffold**: `:core:domain`, `:core:data`, `:core:presentation`, `:core:design-system`, `:core:database` (empty shells using the conventions from Step 02).
- **Step 04+ — Features**: each Pokédex feature (list, detail, etc.) planned and shipped as its own step with its own plan file.
