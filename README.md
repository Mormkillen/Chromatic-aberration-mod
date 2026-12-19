# Chromatic Aberration Mod

A Fabric client-side mod that renders a configurable chromatic aberration
post-processing effect.

[Download on Modrinth](https://modrinth.com/mod/chromatic-aberration-mod)

## Features

- Player-state filtering, with all states enabled by default
- Automatic Iris shader-pack yielding with an optional override
- Configuration menu with built-in shader debug modes
- English, Simplified Chinese, French, and Russian configuration text

## Supported versions

Each source version is maintained in a dedicated branch.

| Minecraft | Mod version | Java | Source branch |
| --- | --- | --- | --- |
| 1.20.1 | `beta-1.2.1` | 17+ | [`Fabric-beta-1.2.1+mc1.20.1`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.1%2Bmc1.20.1) |
| 1.20.2 | `beta1.2.0` | 17+ | [`Fabric-beta-1.2.0+mc1.20.2`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.20.2) |
| 1.20.3 - 1.20.4 | `beta1.2.0` | 17+ | [`Fabric-beta-1.2.0+mc1.20.4`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.20.4) |
| 1.20.5 - 1.20.6 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.20.6`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.20.6) |
| 1.21 - 1.21.1 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.1`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.1) |
| 1.21.2 - 1.21.3 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.3`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.3) |
| 1.21.4 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.4`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.4) |
| 1.21.5 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.5`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.5) |
| 1.21.6 - 1.21.8 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.8`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.8) |
| 1.21.9 - 1.21.10 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.10`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.10) |
| 1.21.11 | `beta1.2.0` | 21+ | [`Fabric-beta-1.2.0+mc1.21.11`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc1.21.11) |
| 26.1 - 26.1.x | `beta1.2.0` | 25+ | [`Fabric-beta-1.2.0+mc26.1.2`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc26.1.2) |
| 26.2 - 26.2.x | `beta1.2.0` | 25+ | [`Fabric-beta-1.2.0+mc26.2`](https://github.com/Mormkillen/Chromatic-aberration-mod/tree/Fabric-beta-1.2.0%2Bmc26.2) |

## Building

Each source branch is a standalone Gradle project. Select the branch for the
required Minecraft version, then run:

```bash
./gradlew build
```

On Windows:

```powershell
.\gradlew.bat build
```

The output jar is written to `build/libs/`.

## Release notes

- [English](RELEASE_NOTES_en_us.md)
- [Chinese](RELEASE_NOTES_zh_cn.md)

## License

MIT. See [LICENSE](LICENSE).
