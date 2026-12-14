# Changelog

All notable changes to this project are documented in this file.

The format is based on [Keep a Changelog](https://keepachangelog.com/en/1.1.0/),
and this project adheres to [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [Unreleased]

### Fixed

- Hovering a stackable item no longer crashes the client with
  `The call getTooltipLines is not cancellable`. The tooltip injector now declares
  itself cancellable, as required before it can replace the returned tooltip list.

## [2.0.0]

### Changed

- Java and Kotlin packages moved to `dev.vornmc.stackabletools`. This is a breaking
  change for addons that referenced the old `stackabletools` package.
- Maven group is now `dev.vornmc`; the artifact stays `stackabletools`.
- Metadata links point to `Vorn-MC/StackableTools`; the metadata author is `VornMC`
  with Yoann credited as the creator.
- Horizon metadata version is now `2.0.0`, matching the Java mod version.
