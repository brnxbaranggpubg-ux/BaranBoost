# BaranBoost project state

- Repository: brnxbaranggpubg-ux/BaranBoost
- Working branch: work/ci-recovery
- Draft PR: https://github.com/brnxbaranggpubg-ux/BaranBoost/pull/1
- Target: Minecraft 1.21.4, Fabric, Java 21, client-side
- Build stack: Gradle + Fabric Loom 1.9.2; Minecraft 1.21.4; Yarn 1.21.4+build.8; Loader 0.16.10; Fabric API 0.119.2+1.21.4
- Implemented: persisted particle reduction toggle and 0–95% reduction chance; O-key toggle; /baranboost status, /baranboost toggle, /baranboost particles true|false, /baranboost chance <0-95>, and /baranboost profile low|balanced|high.
- Config path: config/baranboost.properties.
- CI root cause: runner Git client uses SHA-1 while this repository's Git transport advertises SHA-256 (fatal: mismatched algorithms: client sha1; server sha256). fetch-depth did not resolve it.
- CI workaround: workflow downloads a commit tarball via GitHub REST API, then builds using Gradle.
- Successful build: run 51981723121, commit 2843b78f73d5d189761415df01fd89f0957a6eb24b02e37875a7a4cf0bfe1986; Java 21; Gradle BUILD SUCCESSFUL; upload step passed.
- Verified artifact: artifact ID 17924907816; archive BaranBoost-0.1.0-build.zip; JAR baranboost-0.1.0.jar, 9,451 bytes; SHA-256 ff34fd4d24d055a77a07cb6b34b6b89d18151b2b1f7430d588bda31521bc1596; Java class major version 65; contains fabric.mod.json, mixin config, refmap, and expected classes.
- Additional successful PR validation: run 51981759976 for the same source commit completed successfully.
- Runtime status: no live Minecraft client launch or gameplay test was available; mixin method descriptor was checked against Yarn 1.21.4+build.8 documentation.
- Scope limitation: current code only reduces particle creation overhead. It does not yet implement RAM management, CPU/chunk renderer optimizations, or proven Sodium/Iris compatibility.
- Do not merge or publish a release without explicit authorization.
