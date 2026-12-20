# TDLib for Android (JitPack)

Builds the official [TDLib](https://github.com/tdlib/td) Android library (`org.drinkless.tdlib`,
ABIs `arm64-v8a`, `armeabi-v7a`, `x86_64`, `x86`) with GitHub Actions and serves it via JitPack.
No TDLib sources or binaries are stored in this repo.

## 1. Upload
Push these files to a new **public** GitHub repo, e.g. `USERNAME/REPO`.

## 2. Build the AAR
- **Tag push:** `git tag 1.0.0 && git push origin 1.0.0`
- **Manual:** Actions → *Build TDLib Android AAR* → *Run workflow* → set `release_tag` (and optionally `td_ref`, e.g. `v1.8.0`).

The build takes roughly 1–3 hours. When it finishes, the Release for that tag contains `tdlib.aar`.

## 3. Publish on JitPack
Open `https://jitpack.io/#USERNAME/REPO`, click **Get it** next to the tag.
`jitpack.yml` only downloads the release `tdlib.aar`, so it finishes in seconds.
Only request the tag on JitPack **after** the release asset exists.

## 4. Use in Android Studio
`settings.gradle.kts`:
```kotlin
dependencyResolutionManagement {
    repositories {
        google()
        mavenCentral()
        maven("https://jitpack.io")
    }
}
```
`app/build.gradle.kts`:
```kotlin
dependencies {
    implementation("com.github.USERNAME:REPO:TAG")
}
```
Usage:
```java
import org.drinkless.tdlib.Client;
import org.drinkless.tdlib.TdApi;

Client client = Client.create(object -> { /* updates */ }, null, null);
```

## Notes
- If you are on an older TDLib tag where the build scripts differ, use `td_ref: master`.
- Change NDK version / STL in the `env:` block of the workflow if needed.

## Auto-update
`.github/workflows/build-tdlib.yml` প্রতিদিন upstream `tdlib/td` চেক করে। নতুন TDLib version এলে নিজে থেকে build → GitHub Release → JitPack trigger করে।
- NDK fallback list: repo variable `NDK_CANDIDATES` দিয়ে বদলানো যায় (space দিয়ে আলাদা, প্রথমটা আগে try হয়)।
- Manual run: Actions → *Build TDLib Android AAR* → *Run workflow* (`release_tag` খালি রাখলে auto)।
