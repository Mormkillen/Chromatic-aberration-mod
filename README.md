# Chromatic Aberration Mod

A Fabric client-side mod that renders a configurable chromatic aberration
post-processing effect. All player-state conditions are enabled by default.

## Compatibility

| | |
| --- | --- |
| Minecraft | 1.21.9 - 1.21.10 |
| Fabric Loader | 0.15.0 or newer |
| Fabric API | required |
| Mod Menu | optional |
| Java | 21 or newer |

## Features

- Camera-speed-driven intensity with smooth fade in and fade out
- Optional fixed intensity and idle baseline modes
- Player-state filtering, with Apply to all states enabled by default
- Iris shader-pack yielding and an optional override
- Built-in shader debug modes
- English, Simplified Chinese, French, and Russian configuration text

## Configuration

Open the configuration from Mod Menu. Settings are saved to
`config/chromaticaberration.json`.

Defaults are 100% intensity, disabled center deadzone, disabled idle rendering,
smooth speed scaling, Iris yielding enabled, normal debug mode, and Apply to all
states enabled. Individual state conditions start unselected.

## Building

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

This source project supports Minecraft 1.21.9 and 1.21.10. Prebuilt release jars
are supplied for both versions. The mod version is `beta1.2.0`.

## Installation

Install Fabric Loader and Fabric API for Minecraft 1.21.9 or 1.21.10, then place
the matching mod jar in the instance's `mods` folder. Mod Menu is optional.

## License

MIT. See [LICENSE](LICENSE).
