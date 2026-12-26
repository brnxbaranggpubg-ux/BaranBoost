# BaranBoost project state

- Repository: brnxbaranggpubg-ux/BaranBoost
- Working branch: work/baranboost-core
- Target: Minecraft 1.21.4, Fabric, Java 21, client-side
- Initial scope: configurable particle spawn reduction, persisted in config; O key and /baranboost command.
- Build: Gradle + Fabric Loom; GitHub Actions uploads JAR artifacts.
- Acceptance: compile on Java 21, verify mixin target, inspect uploaded JAR artifact.
- Status: source and workflow authored; CI verification pending.
- Known limitation: this first version reduces particle creation only. It does not claim general RAM, chunk, or CPU optimization.
