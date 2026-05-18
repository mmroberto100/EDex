# Step 04 — `core:domain` Result + Error Types

**Status:** Done

## Context

Step 03 scaffolded `:core:domain` as an empty `edex.jvm.library` module. This step added the first production code in the project: the generic typed-result wrapper and shared error types that every layer (data, domain, validation, auth, presentation) will use to express success/failure outcomes. Establishing these now means every subsequent step — repositories, validators, use cases, ViewModels — can return `Result<T, E>` from day one.

The contents come from the team-pattern `android-error-handling` skill.

## Decisions locked in this step
- **Package**: single `com.mmunoz.edex.core.domain.util` for all three files.
- **Files**: three (`Error.kt`, `Result.kt`, `DataError.kt`). `Result.kt` carries `Result`, `EmptyResult`, and the four extension helpers.
- **Inside `Result`**, the nested `Error` data class references the outer `Error` marker via its FQN (`com.mmunoz.edex.core.domain.util.Error`) to avoid name shadowing.
- **No tests in this step** — JUnit 5 + Turbine + AssertK toolchain belongs to Step 05; tests for these helpers land there.
- **No changes to `:core:domain/build.gradle.kts`** — `edex.jvm.library` already provides everything needed.
- **No consumers yet** — no module starts depending on `:core:domain` in this step.

## What was added

Three files under `core/domain/src/main/kotlin/com/mmunoz/edex/core/domain/util/`:

- **`Error.kt`** — `interface Error` marker.
- **`Result.kt`** — `sealed interface Result<out D, out E : Error>` with nested `Success` and `Error` data classes; `typealias EmptyResult<E> = Result<Unit, E>`; inline helpers `map`, `onSuccess`, `onFailure`, and `asEmptyResult`. All helpers return `Result` to allow chaining.
- **`DataError.kt`** — `sealed interface DataError : Error` with nested `Network` (13 values) and `Local` (3 values) enums covering the cross-feature error vocabulary.

## Verification (recorded)
1. `./gradlew :core:domain:compileKotlin` — succeeded; three files compile cleanly under JDK 17 / Kotlin 2.2.10.
2. `./gradlew :core:domain:assemble` — produced a non-empty JAR.
3. `./gradlew :app:assembleDebug` — still builds (no accidental cross-module wiring).

## Explicitly out of scope (deferred)
- **Tests** → Step 05 testing toolchain.
- **`Result.toUiText()` / `DataError.toUiText()` mappings** → the step where `:core:presentation` gets `UiText`.
- **Safe-call helpers for Ktor** (`safeCall`, `responseToResult`, `HttpClient.get/post/delete`) → the step that adds the Ktor convention + `core:data` client setup.
- **Feature-specific error enums** → land with each feature that introduces them.
- **Wiring `:app` (or any other module) to depend on `:core:domain`** → wait for the first real consumer.

## Critical files
- `core/domain/src/main/kotlin/com/mmunoz/edex/core/domain/util/Error.kt`
- `core/domain/src/main/kotlin/com/mmunoz/edex/core/domain/util/Result.kt`
- `core/domain/src/main/kotlin/com/mmunoz/edex/core/domain/util/DataError.kt`

## What comes next (preview)
- **Step 05 — Testing toolchain**: add JUnit 5 + Turbine + AssertK + `kotlinx-coroutines-test` library coordinates to the catalog, an `edex.jvm.test` (and/or `edex.android.test`) convention plugin, and the first tests covering the helpers added in this step.
- **Step 06+** — either `:core:design-system` (theme/colors/typography) or networking/Ktor convention, depending on user preference.
