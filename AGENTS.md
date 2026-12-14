# AGENTS.md — Vorn-MC/StackableTools

Stackable items mod for Minecraft, built for Fabric and NeoForge in Kotlin and ported to Horizon in Rust.

## Organisation-wide instructions

Read [Vorn-MC/.github/AGENTS.md](https://github.com/Vorn-MC/.github/blob/main/AGENTS.md) first. The shared rules apply here, especially:

- English only in code, comments, commit messages and documentation.
- Small, focused commits.
- Push the working branch after every commit so CI runs early.
- Never push directly to `main`; open the pull request early so each push triggers CI.

This file only adds repository-specific details.

## Layout

| Path | Purpose |
| --- | --- |
| `core/` | Shared Kotlin logic and unit tests |
| `fabric/`, `neoforge/` | Loader-specific entry points and resources |
| `horizon/` | Native Rust port |
| `docs/` | Architecture and generation notes |
| `versions.json` | Supported Minecraft and loader matrix |
| `.github/workflows/` | Build, game test and release workflows |

## Toolchain and checks

The toolchain is pinned with mise.

```bash
mise install
mise run test          # shared core tests
mise run test:neoforge # NeoForge game tests
mise run test:game     # Fabric game tests
mise run build:matrix  # Fabric and NeoForge generation jars
```

Run `mise tasks` for the full list. CI runs `.github/workflows/build.yml` and `gametest.yml`.

## Build layout exception

The generation-based build is kept instead of a root multi-project or Stonecutter. `versions.json`
drives `scripts/build-generation-jars.sh`, which builds one JAR per Minecraft line from
`fabric/mc-*` and `neoforge/mc-*`. Keep the per-version source trees and the generation script in
sync; do not replace them with a single-version build without a dedicated migration.

## Coordinates

- Java and Kotlin package: `dev.vornmc.stackabletools`.
- Maven group: `dev.vornmc`; artifact: `stackabletools`.
- Mod ID, data namespace and config path stay `stackabletools`.

## Rules

- Keep `versions.json`, the README version table and the loader metadata in sync.
- Add a game test for behaviour that depends on Minecraft classes.
- Do not commit `build/`, `dist/`, `.gradle/` or run logs.
