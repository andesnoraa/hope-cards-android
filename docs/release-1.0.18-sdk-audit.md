# Hope Cards 1.0.18 (51) release audit

Date: 2026-12-10. Application ID: `com.aaronsedna.hopecards`.

## Policy and Console preflight

Production version 1.0.17 (50) was published on December 9, 2026 (submission 43). The Play Console Policy status showed no policy issues. The Memory section had no P90 values yet, so current anonymous RSS/swap and bitmap compliance cannot be verified from available Play data. The new Google Play requirements start February 15, 2027.

The published 1.0.17 bundle had 11.3 MB uncompressed DEX, with 63% optimization, 63% obfuscation, and 63% shrinking. The new release bundle also exceeds 10 MB DEX and retains more than 25% coverage in all three measurements. The Play Console recommended optimized resource shrinking; for the project's AGP 8.13, `android.r8.optimizedResourceShrinking=true` is now enabled and is present as enabled in the bundle's R8 metadata.

## Release runtime dependency review

Reviewed the resolved `releaseRuntimeClasspath` (186 unique Maven coordinates) and used Gradle dependency insight for the ad, billing, Guava, OkHttp, and WorkManager paths. An OSV batch query of those resolved coordinates returned zero known advisories. Dependency metadata remains enabled.

Key resolved SDKs: Google Mobile Ads 25.5.0; Unity Ads 4.21.0 and AdMob mediation 4.21.0.0; UMP 4.0.0; Play Billing 9.2.1; Fragment 1.9.1; WorkManager 2.12.0; DataStore Preferences 1.3.0; Guava 33.7.2-android; OkHttp 4.12.0. Billing 9.2.1's deprecated `Purchase.getProducts()` usage was replaced with `getProductsList()`.

## Artifact and validation

- Version: 1.0.18 (versionCode 51)
- Bundle: `android/app/build/outputs/bundle/release/app-release.aab`
- SHA-256: `d23a42a97aeb02bd59712a04617efe49c810b1583a6f7de3311b38f14edaa3c6`
- Package: `com.aaronsedna.hopecards`; min API 24; target SDK 36
- Bundle signature: `jarsigner -verify` reported `jar verified`; Gradle used the existing release signing configuration.
- DEX: 11,320,336 uncompressed bytes. R8 8.13.19 reports optimization enabled, obfuscation enabled, shrinking enabled, and optimized resource shrinking enabled. Coverage: optimization 62.88%, obfuscation 63.20%, shrinking 63.18%.
- Unit tests: 96 debug and 96 release executions passed, with zero failures or errors.
- `:app:lint` and `:app:bundleRelease` passed. No connected device was available for live ad delivery verification.

## Release notes

`Improved Daily Hope and quiz reliability.`

## Play publication

Submitted to the Production track on December 10, 2026 as submission 44. Play Console showed the release as `In review`. Managed publishing is off, so Play will publish the release automatically after approval. The 100% full rollout is configured.

Play Console showed one non-blocking warning that the App Bundle contains native code but no debug symbols were uploaded. No blocking release errors were shown. The release notes shown in Console were provided for all seven configured locales; the en-US text is `Improved Daily Hope and quiz reliability.`
