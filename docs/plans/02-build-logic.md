# Step 02 — `build-logic` Module with Foundational Convention Plugins

**Status:** Done

## Context

Step 01 added the Gradle plugin entries and Gradle-plugin Maven coordinates to `gradle/libs.versions.toml` (see `01-gradle-plugins.md`). Nothing consumed them yet.

This step created the `build-logic` included build and four foundational convention plugins that centralise the Android/Kotlin configuration every module will share, then migrated `:app` to use them. After this step, the JVM toolchain, compileSdk/minSdk, Kotlin compiler options, and Compose enablement live in **one** place — `build-logic/convention/` — instead of being copy-pasted across every future module.

Per-library conventions (Koin, Ktor, Room, KotlinX Serialization, `android.feature`) were intentionally out of scope; each will get its own step once its library coordinates are added to the catalog.

## Decisions locked in this step
- **Structure**: NIA-style included build — `build-logic/` is its own Gradle build with one subproject `:convention` that holds all plugin classes.
- **Plugin ID namespace**: `edex.*` (e.g. `edex.android.application`).
- **JDK toolchain**: 17, set centrally inside the conventions. `:app`'s former `JavaVersion.VERSION_11` setting was removed.
- **Plugin classes**: no Kotlin package — classes sit at `src/main/kotlin/` root (matches NIA).
- **Compose convention's deps**: BOM + tooling-preview + debug tooling + androidTest BOM + ui-test-junit4 live in the convention. Module-specific Compose deps (material3, ui, ui-graphics, activity-compose) stay in `:app/build.gradle.kts`.
- **App-specific config stays in `:app`**: applicationId, versionCode, versionName, buildTypes/proguard, testInstrumentationRunner.

## What changed

### A. New `build-logic` included build

**`build-logic/settings.gradle.kts`** (new):
- Imports the root `libs` catalog from `../gradle/libs.versions.toml`.
- Declares repositories: google, mavenCentral, gradlePluginPortal.
- `rootProject.name = "build-logic"`; `include(":convention")`.

**`build-logic/convention/build.gradle.kts`** (new):
- Applies `` `kotlin-dsl` ``; group `com.mmunoz.edex.buildlogic`.
- Java source/target = 17; Kotlin `jvmTarget = JVM_17`.
- `compileOnly` deps: `libs.android.gradle.plugin`, `libs.kotlin.gradle.plugin`, `libs.compose.compiler.gradle.plugin`.
- Registers four plugins via `gradlePlugin { plugins { register(...) } }`:

| Register name | Plugin ID | `implementationClass` |
|---|---|---|
| `androidApplication` | `edex.android.application` | `AndroidApplicationConventionPlugin` |
| `androidLibrary` | `edex.android.library` | `AndroidLibraryConventionPlugin` |
| `jvmLibrary` | `edex.jvm.library` | `JvmLibraryConventionPlugin` |
| `compose` | `edex.compose` | `ComposeConventionPlugin` |

**`build-logic/convention/src/main/kotlin/`** — five Kotlin files:

1. **`KotlinAndroid.kt`** — `Project.libs` accessor (VersionCatalog) and `Project.configureKotlinAndroidJvmTarget()` (sets Kotlin `jvmTarget = JVM_17` on `KotlinAndroidProjectExtension`).
2. **`AndroidApplicationConventionPlugin.kt`** — applies `com.android.application`; configures `ApplicationExtension` directly (`compileSdk = 36`, `defaultConfig { minSdk = 34; targetSdk = 36 }`, `compileOptions` Java 17); calls `configureKotlinAndroidJvmTarget()`.
3. **`AndroidLibraryConventionPlugin.kt`** — applies `com.android.library`; configures `LibraryExtension` directly (same as application, **without** `targetSdk` — libraries don't have one in AGP 9); calls `configureKotlinAndroidJvmTarget()`.
4. **`JvmLibraryConventionPlugin.kt`** — applies `org.jetbrains.kotlin.jvm`; sets JDK 17 toolchain on `JavaPluginExtension` + Kotlin `jvmTarget = JVM_17`. For pure-Kotlin domain modules.
5. **`ComposeConventionPlugin.kt`** — applies `org.jetbrains.kotlin.plugin.compose`; enables `buildFeatures.compose = true` on whichever Android extension is present (checks `ApplicationExtension` and `LibraryExtension` separately, since `CommonExtension` no longer exposes `buildFeatures` in AGP 9); adds Compose BOM (platform) + tooling-preview + debug tooling + androidTest BOM + ui-test-junit4 via `libs.findLibrary(...)`.

### Implementation notes (AGP 9 quirks encountered)
- `CommonExtension` is **non-generic** in AGP 9.2.x and `compileSdk`/`defaultConfig`/`buildFeatures` are no longer accessible through it. Each Android convention configures its specific extension (`ApplicationExtension` / `LibraryExtension`) directly instead of going through a shared `CommonExtension` helper.
- `defaultConfig.targetSdk` exists on `ApplicationExtension` but **not** on `LibraryExtension` (libraries inherit the consuming app's targetSdk).
- AGP 9 + Kotlin 2.2 auto-applies the `org.jetbrains.kotlin.android` plugin when `com.android.application` (or `com.android.library`) is applied — explicitly applying `org.jetbrains.kotlin.android` again throws `Cannot add extension with name 'kotlin', as there is an extension already registered`. The Android conventions therefore only apply the AGP plugin.

### B. Root build wired
- `settings.gradle.kts` — added `includeBuild("build-logic")` inside `pluginManagement`.
- `build.gradle.kts` — expanded `plugins { … }` to `apply false` for `android.application`, `android.library`, `kotlin.android`, `kotlin.jvm`, `kotlin.compose`.

### C. `:app` migrated
- `app/build.gradle.kts` now applies `id("edex.android.application")` + `id("edex.compose")`.
- Removed from `:app` (now centralised): `compileSdk { … }`, `defaultConfig.minSdk`, `defaultConfig.targetSdk`, `compileOptions { VERSION_11 }`, `buildFeatures { compose = true }`, Compose BOM platform deps, tooling/test Compose deps.

## Verification (recorded)
1. `./gradlew --refresh-dependencies help` — succeeded.
2. `./gradlew :app:assembleDebug` — succeeded.
3. `./gradlew :app:assembleRelease` — succeeded.
4. `./gradlew :app:dependencies --configuration debugRuntimeClasspath` — Compose BOM present (proves compose convention is contributing deps).

## Explicitly out of scope (deferred)
- `edex.android.feature`, `edex.koin`, `edex.ktor`, `edex.room`, `edex.ksp`, `edex.kotlinx-serialization` — each gets its own step when the corresponding library coords are added to the catalog.
- Creating `:core:*` or `:feature:*` modules → Step 03.
- Any testing convention (JUnit5, Turbine, AssertK) → later step when those libs are added.
- Detekt/ktlint/Spotless — not requested.

## Critical files
- `build-logic/settings.gradle.kts` (new)
- `build-logic/convention/build.gradle.kts` (new)
- `build-logic/convention/src/main/kotlin/KotlinAndroid.kt` (new)
- `build-logic/convention/src/main/kotlin/AndroidApplicationConventionPlugin.kt` (new)
- `build-logic/convention/src/main/kotlin/AndroidLibraryConventionPlugin.kt` (new)
- `build-logic/convention/src/main/kotlin/JvmLibraryConventionPlugin.kt` (new)
- `build-logic/convention/src/main/kotlin/ComposeConventionPlugin.kt` (new)
- `settings.gradle.kts` (edited)
- `build.gradle.kts` (edited)
- `app/build.gradle.kts` (edited)

## What comes next (preview)
- **Step 03 — Core modules scaffold**: `:core:domain` (using `edex.jvm.library`), `:core:presentation`, `:core:design-system`, `:core:data`, `:core:database` (using `edex.android.library` + `edex.compose` where applicable). Empty shells, no code yet.
- **Step 04+ — first feature module**, library conventions (Koin, Ktor, Room, Serialization) added in dedicated steps as they're needed.
