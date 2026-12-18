 Chromatic Aberration Mod

A Fabric client-side mod that applies a chromatic aberration post-processing effect to the player's view. By default, the intensity follows camera movement—the more the camera moves, the stronger the red and blue separation becomes. The effect can also be configured to use a fixed intensity.

## Compatibility

| | |
| --- | --- |
| Minecraft | 1.20.1 |
| Fabric Loader | 0.15.0 or newer |
| Fabric API | Required |
| Mod Menu | Optional (configuration screen) |
| Java | 17 or newer |

## Features

- **Movement-responsive intensity** — the effect gradually appears when the camera moves and strengthens smoothly as movement increases.
- **Clear center** — chromatic aberration is not applied in the middle of the screen and increases toward the edges, keeping the crosshair area clear.
- **Direct intensity mode** — ignores camera movement and uses only the slider to determine intensity.
- **Idle baseline** — optionally keeps 35% of the effect while standing still.
- **Player-state triggers** — the effect applies to all states by default. When disabled, it can be limited to movement, pose, riding, and environment conditions. Multiple selected conditions use OR logic.
- **Iris compatibility** — yields the final image automatically while an Iris shader pack is active and resumes when the shader pack is disabled.
- **Idle zero-cost behavior** — no post-processing is rendered when intensity is effectively zero.

## Configuration

Install Mod Menu to open the configuration screen from the mod list. The mod still works without Mod Menu. Settings are stored in `config/chromaticaberration.json`.

| Option | Type | Default | Description |
| --- | --- | --- | --- |
| Chromatic aberration intensity | Slider, 0–200% | 100% | Intensity multiplier; changes apply immediately. |
| Disable clear center | Toggle | Off | Applies chromatic aberration across the entire screen, including the crosshair area. |
| Render while idle | Toggle | Off | Keeps a 35% baseline intensity while not moving. |
| Ignore camera movement | Toggle | Off | Uses only the slider to control intensity. |
| All states | Toggle | On | Applies the effect without filtering player states. When disabled, the four condition groups below become editable. |
| Movement states | Multi-select | None | Walking, sprinting, sneaking, crawling, jumping, falling, swimming, underwater movement, floating, elytra flight, creative flight, spectator flight, climbing, and more. |
| Pose states | Multi-select | None | Standing, sneaking, swimming, elytra flight, sleeping, and riptide spin attack. |
| Riding states | Multi-select | None | Horses, pigs, striders, boats, minecarts, camels, and other entities. |
| Environment states | Multi-select | None | Underwater, lava, nausea, night vision, water breathing, taking damage, and view bobbing. |

Selected conditions use OR logic. For example, if both “Sprinting” and “Underwater” are selected, the effect is applied whenever either condition is active. When “All states” is disabled and no conditions are selected, the effect is not applied.

## Installation

1. Install Fabric Loader for Minecraft 1.20.1.
2. Place Fabric API in `mods/`. Mod Menu is optional, but is required to open the configuration screen.
3. Place this mod's jar in `mods/`.
4. Remove older copies of this mod first. Fabric will not start when two jars share the same mod ID.

## Building

Each branch is a complete Gradle project with the wrapper included.

```bash
./gradlew build        # Linux / macOS
gradlew.bat build      # Windows
```

Build output is written to `build/libs/`.

This version's artifact is named:

```text
chromatic-aberration-mod-beta1.2.0+mc1.20.1.jar
```

## Iris and Shader Packs

Shader packs are detected through the Iris API. While a shader pack is active, this mod does not modify the final image, preventing duplicate effects or conflicts over the framebuffer. The mod resumes automatically when the shader pack is disabled.

## Debug Key

Press <kbd>F8</kbd> to cycle through shader debug modes: normal, passthrough copy, force opaque alpha, and alpha visualization. This is useful when reporting rendering issues.

## License

MIT — see [LICENSE](LICENSE).
