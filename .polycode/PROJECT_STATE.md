# BaranBoost project state

- Repository: brnxbaranggpubg-ux/BaranBoost
- Working branch: work/ci-recovery
- Draft PR: https://github.com/brnxbaranggpubg-ux/BaranBoost/pull/1
- Target: Minecraft 1.21.4, Fabric, Java 21, client-side
- Build stack: Gradle + Fabric Loom 1.9.2; Minecraft 1.21.4; Yarn 1.21.4+build.8; Loader 0.16.10; Fabric API 0.119.2+1.21.4
- Implemented: persisted particle reduction toggle and 0–95% reduction chance; O-key toggle; /baranboost status, /baranboost toggle, /baranboost particles true|false, /baranboost chance <0-95>, and /baranboost profile low|balanced|high.
- Config path: config/baranboost.properties.
- CI root cause: runner Git client uses SHA-1 while this repository's Git transport advertises SHA-256 (fatal: mismatched algorithms: client sha1; server sha256). fetch-depth did not resolve it.
- CI workaround: workflow downloads a commit tarball via GitHub REST API, then builds using Gradle; source archive, Java 21, and Gradle setup steps passed on run 51981723121.
- Latest branch head: 2843b78f73d5d189761415df01fd89f0957a6eb24b02e37875a7a4cf0bfe1986
- Latest CI: run 51981723121 is in progress at Build and test; PR run 51981759976 is also in progress. No successful JAR artifact verified yet.
- Scope limitation: current code only reduces particle creation overhead. It does not yet implement RAM management, CPU/chunk renderer optimizations, or proven Sodium/Iris compatibility.
- Next: poll both runs; on failure fetch full logs, repair source, and rerun. On success download artifact and inspect jar metadata, mixin config, mod metadata, size, and provenance. Do not merge or publish a release without explicit authorization.
