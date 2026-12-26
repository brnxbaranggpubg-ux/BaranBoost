# BaranBoost

Client-side Fabric mod for Minecraft 1.21.4 and Java 21.

## Current features

- Configurable particle-spawn reduction (0–95%).
- Toggle particle reduction with **O**.
- Commands:
  - `/baranboost` — show current status.
  - `/baranboost toggle` — toggle particle reduction.
  - `/baranboost particles true|false` — enable or disable it.
  - `/baranboost chance <0-95>` — set the reduction chance.
  - `/baranboost profile low|balanced|high` — apply a preset.
- Settings persist in `config/baranboost.properties`.

## Important scope

This initial implementation reduces particle creation overhead. It does not claim to implement general RAM cleaning, CPU scheduling, chunk-rendering replacement, or automatic Sodium/Iris compatibility. Those require separate, version-specific implementation and runtime testing. Do not treat the presence of this mod as a guarantee of higher FPS on every device.

## Build

The GitHub Actions workflow downloads the source archive through GitHub's REST API (the repository's Git transport currently reports a SHA-1/SHA-256 object-format mismatch), then runs:

```sh
gradle build --no-daemon
```

Target: Minecraft 1.21.4, Fabric Loader 0.16.10+, Fabric API 0.119.2+1.21.4, Java 21.
