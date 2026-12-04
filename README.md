# Vampire Slayer Helper (Minecraft 26.2 - Fabric)

## Option A: Automatic Cloud Build (No Java/Gradle install needed)
1. Create a new repository on https://github.com
2. Upload the contents of this folder (`build.gradle`, `gradle.properties`, `settings.gradle`, `src/`, and `.github/`).
3. Open the **Actions** tab in your GitHub repository — it will automatically build the mod in ~1 minute.
4. Click the completed run and download **`vampirehelper-1.0.0-mc26.2`** under **Artifacts** to get `vampirehelper-1.0.0.jar`.

## Option B: Local Build
1. Install JDK 21 and Gradle.
2. Run `gradle build` in this directory.
3. Find your mod at `build/libs/vampirehelper-1.0.0.jar`.
