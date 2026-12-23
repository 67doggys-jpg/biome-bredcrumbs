# Biome Breadcrumbs — development starter

**Target:** Minecraft Java 1.21.11 · Fabric · Java 21

Biome Breadcrumbs is a small prototype that displays an action-bar message when a player moves into a different biome. It is intended as a learning/dev starting point, not a finished public release.

## Build

1. Install JDK 21.
2. Install Gradle 9.2 or newer.
3. Open this folder in IntelliJ IDEA or another Gradle-compatible IDE.
4. Run `gradle build`.
5. The remapped mod JAR should be generated in `build/libs/`.

The first Gradle run needs an internet connection to download Minecraft, Fabric, and Gradle dependencies.

## Current prototype behavior

- Tracks the biome each online player is currently in.
- Shows an action-bar notification when that biome changes.
- Clears a player's tracking entry when they disconnect.
- Does not send player data to any external service.

## Known limitations — do not publish this starter as-is

- This is a prototype and has not been compiled or tested in a live Minecraft instance here.
- Biome history is kept in memory only and resets when the server restarts.
- It currently has no settings, discovery book, persistent collection, translations, or polished project artwork.
- The starter source was substantially AI-generated. Modrinth's current rules require an AI-content disclosure for substantial AI-generated code and prohibit publishing projects that are primarily or entirely AI-generated. Do not upload this starter as-is. Make substantial original contributions, test them, and complete the applicable disclosures before considering publication.
- Create your own project icon and gallery screenshots. Modrinth currently prohibits AI-generated images on project pages.

## Suggested original next steps

To turn this into a genuinely authored project, design and implement your own features, for example:
- A persistent biome discovery journal.
- Optional sound and notification settings.
- A configurable list of biomes to ignore.
- Translations and accessibility options.
- Multiplayer/server configuration.

Record all third-party dependencies and their versions accurately on any eventual project page.
