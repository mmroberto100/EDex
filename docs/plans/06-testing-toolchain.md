# Step 06 — Testing Toolchain

**Status:** Done

## Context

The project had production code but zero tests. This step laid down the testing foundation: JUnit 5/6 + AssertK + Turbine + `kotlinx-coroutines-test` in the catalog, a single `edex.test.unit` convention plugin that wires them into any consuming module (works for both pure-JVM and Android library modules), application to `:core:domain`, and retroactive unit tests for the `Result` helpers introduced in Step 04.

This **locks in the testing posture**: every future feature / repository / ViewModel step can apply `edex.test.unit` and start writing tests immediately.

## Decisions locked in this step
- **JUnit BOM 6.0.3** (Jupiter 6 — modern stable). Coordinates: `org.junit.jupiter:junit-jupiter-*`.
- **One universal convention `edex.test.unit`** — works on both `edex.jvm.library` and `edex.android.library` modules.
- **Turbine 1.2.1, AssertK 0.28.1, `kotlinx-coroutines-test` 1.11.0** included up front.
- **JUnit BOM** for Jupiter version alignment; `junit-platform-launcher` added explicitly (Gradle 9 + JUnit 6 require it on the test runtime classpath; otherwise `Failed to load JUnit Platform`).
- **Compose UI testing, instrumented tests, MockK/Mockito, coverage tools** → all out of scope for this step.

## What was added

**Catalog (`gradle/libs.versions.toml`)** — new `[versions]`: `junitBom=6.0.3`, `turbine=1.2.1`, `assertk=0.28.1`, `coroutines=1.11.0`. New `[libraries]`: `junit-bom`, `junit-jupiter-api`, `junit-jupiter-engine`, `junit-jupiter-params`, `junit-platform-launcher`, `turbine`, `assertk`, `kotlinx-coroutines-test`.

**Convention plugin** `build-logic/convention/src/main/kotlin/TestUnitConventionPlugin.kt`:
- `tasks.withType<Test>().configureEach { useJUnitPlatform() }`.
- `testImplementation(platform(libs.junit.bom))` plus `junit-jupiter-api`, `junit-jupiter-params`, `turbine`, `assertk`, `kotlinx-coroutines-test`.
- `testRuntimeOnly` for `junit-jupiter-engine` and `junit-platform-launcher`.

Registered in `build-logic/convention/build.gradle.kts` as `edex.test.unit` → `TestUnitConventionPlugin`.

**`:core:domain/build.gradle.kts`** — applies `id("edex.test.unit")` alongside `edex.jvm.library`.

**`core/domain/src/test/kotlin/com/mmunoz/edex/core/domain/util/ResultTest.kt`** — 10 JUnit 5 + AssertK tests covering every helper from Step 04:
- `map` transforms `Success` data; passes through `Error` without invoking the transform lambda.
- `onSuccess` runs only on `Success`, returns `this`; no-op on `Error`.
- `onFailure` runs only on `Error`, returns `this`; no-op on `Success`.
- `asEmptyResult` converts `Success(value)` → `Success(Unit)`; preserves `Error`.
- Chained `onSuccess`/`onFailure` invokes only the matching branch on `Success` and on `Error`.

## Verification (recorded)
- `./gradlew :core:domain:test` → 10 tests, 0 failures, 0 ignored.
- `./gradlew :app:assembleDebug` → no regression.

## Explicitly out of scope (deferred)
- Compose UI testing (`ComposeTestRule`, robot pattern) — lands with first feature's UI.
- Instrumented `androidTest` source set.
- MockK / Mockito — fakes-only stance per the testing skill.
- Test coverage tools (JaCoCo / Kover).
- Migrating `:app`'s JUnit 4 → JUnit 5.
- `DataError` unit tests — pure enums, no behavior.

## Critical files
- `gradle/libs.versions.toml`
- `build-logic/convention/build.gradle.kts`
- `build-logic/convention/src/main/kotlin/TestUnitConventionPlugin.kt`
- `core/domain/build.gradle.kts`
- `core/domain/src/test/kotlin/com/mmunoz/edex/core/domain/util/ResultTest.kt`

## What comes next (preview)
- **Step 07 — `:core:presentation` `UiText` + `ObserveAsEvents`**.
- **Step 08+ — First feature module** (`:feature:pokedex:domain/data/presentation`) with `edex.koin` + `edex.ktor` + `edex.android.feature` conventions.
- **Compose UI testing convention** — when the first screen needs UI tests.
