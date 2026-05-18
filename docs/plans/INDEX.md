# EDex — Plans Index

A versioned, append-only log of every architectural step taken in this project. Each row links to the plan file that captures the decision, scope, and verification for that step.

| # | Step | File | Status |
|---|------|------|--------|
| 01 | Gradle plugins in version catalog | [01-gradle-plugins.md](01-gradle-plugins.md) | Done |
| 02 | `build-logic` module + foundational convention plugins | [02-build-logic.md](02-build-logic.md) | Done |
| 03 | Core modules scaffold (`:core:*` empty shells) | [03-core-modules-scaffold.md](03-core-modules-scaffold.md) | Done |
| 04 | `core:domain` Result + Error types | [04-core-domain-result.md](04-core-domain-result.md) | Done |
| 05 | `:core:design-system` foundation (brand tokens, Plus Jakarta Sans, 18 type colors, EdexTheme) | [05-design-system-foundation.md](05-design-system-foundation.md) | Done |
| 06 | Testing toolchain (JUnit 5 + Turbine + AssertK + coroutines-test, `edex.test.unit` convention, retroactive Result tests) | [06-testing-toolchain.md](06-testing-toolchain.md) | Done |

## Conventions
- Files are zero-padded and kebab-cased: `NN-<slug>.md`.
- One step = one plan = one PR-sized change. No bundling.
- Each plan must include: **Context**, **Scope**, **Out of scope**, **Critical files**, **Verification**, **What comes next** (preview only).
- Status values: `In progress` · `Done` · `Superseded` (with link to the superseding step).
