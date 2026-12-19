# Chromatic Aberration Mod

A Fabric client-side mod that renders a configurable chromatic aberration
post-processing effect. Normal walking is the only enabled player-state
condition by default.

## Compatibility

| | |
| --- | --- |
| Minecraft | 1.20.3 - 1.20.4 |
| Fabric Loader | 0.15.0 or newer |
| Fabric API | required |
| Mod Menu | optional |
| Java | 17 or newer |

## Features

- Camera-speed-driven intensity with smooth fade in and fade out
- Optional fixed intensity and idle baseline modes
- Player-state filtering, with walking selected and all other states disabled by default
- Iris shader-pack yielding and an optional override
- Built-in shader debug modes
- English, Simplified Chinese, French, and Russian configuration text

## Configuration

Open the configuration from Mod Menu. Settings are saved to
`config/chromaticaberration.json`.

Defaults are 100% intensity, disabled center deadzone, disabled idle rendering,
smooth speed scaling, Iris yielding enabled, normal debug mode, and walking as
the only selected state condition.

## Building

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

The mod version is `beta1.2.0`.

## Installation

Install Fabric Loader and Fabric API for Minecraft 1.20.3 - 1.20.4, then place
the mod jar in the instance's `mods` folder. Mod Menu is optional.

## License

MIT. See [LICENSE](LICENSE).
