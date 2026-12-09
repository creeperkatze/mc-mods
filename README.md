![Minecraft Mods](.github/assets/title.png)

All my Minecraft mods in one place.

![GitHub Branch Check Runs](https://img.shields.io/github/check-runs/creeperkatze/mc-mods/main)
![GitHub Issues](https://img.shields.io/github/issues/creeperkatze/mc-mods)
![GitHub Pull Requests](https://img.shields.io/github/issues-pr/creeperkatze/mc-mods)
[![Crowdin](https://badges.crowdin.net/creeperkatze-mc-mods/localized.svg)](https://crowdin.com/project/creeperkatze-mc-mods)
![GitHub Repo stars](https://img.shields.io/github/stars/creeperkatze/mc-mods?style=flat)

[![ko-fi](https://ko-fi.com/img/githubbutton_sm.svg)](https://ko-fi.com/creeperkatze)

## 🔗 Quick links

- 🐛 [Report a bug](https://github.com/creeperkatze/mc-mods/issues/new?template=1-bug_report.yml)
- 💡 [Suggest a feature](https://github.com/creeperkatze/mc-mods/issues/new?template=2-feature_request.yml)
- 💬 [Ask for help on Discord](https://discord.gg/Qds5QMrnDv)
- 🌐 [Help translate on Crowdin](https://crowdin.com/project/creeperkatze-mc-mods)

## 📦 Mods

| Icon                                                                                                  | Name                      | Description                                                                                                                                           | Links                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------- | ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| <img src="accelerate/src/main/resources/assets/accelerate/icon.png" width="48" alt="Accelerate icon"> | [Accelerate](accelerate/) | Change and configure your creative and spectator fly speed with the scroll wheel to fly up to 1000x faster.                                           | <a href="https://modrinth.com/mod/MEVdpviL"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1778908"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |
| <img src="rearrange/src/main/resources/assets/rearrange/icon.png" width="48" alt="Rearrange icon">    | [Rearrange](rearrange/)   | Drag and drop to reorder and sort your multiplayer server list, singleplayer worlds, resource packs and data packs.                                   | <a href="https://modrinth.com/mod/LI06Bzs9"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1780189"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |
| <img src="organize/src/main/resources/assets/organize/icon.png" width="48" alt="Organize icon">       | [Organize](organize/)     | Sort your resource packs into folders and browse them in the pack screen.                                                                             | <a href="https://modrinth.com/mod/JC5JBj2W"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1780188"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |
| <img src="gather/src/main/resources/assets/gather/icon.png" width="48" alt="Gather icon">             | [Gather](gather/)         | Host your world for friends with offline mode, more players, a custom server name and more LAN options.                                               |                                                                                                                                                                                                                                                                                |
| <img src="illuminate/src/main/resources/assets/illuminate/icon.png" width="48" alt="Illuminate icon"> | [Illuminate](illuminate/) | Bring your room into the game with ambient RGB lighting for biomes, weather, damage, status effects and more through OpenRGB, SignalRGB and Hyperion. | <a href="https://modrinth.com/mod/i9Haq2Rw"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1795192"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |
| <img src="resume/src/main/resources/assets/resume/icon.png" width="48" alt="Resume icon">             | [Resume](resume/)         | See where you left off while your world or server loads, with a screenshot of the moment you quit as the loading screen.                              | <a href="https://modrinth.com/mod/OqUhIefq"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1796754"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |
| <img src="exchange/src/main/resources/assets/exchange/icon.png" width="48" alt="Exchange icon">       | [Exchange](exchange/)     | Copy your saved Distant Horizons and Voxy LODs between the two mods when you open a world, so you don't have to explore it again.                     | <a href="https://modrinth.com/mod/U0ZAI8Lr"><img src="https://modrinth.com/favicon.ico" width="16" alt="">&nbsp;Modrinth</a><br><a href="https://www.curseforge.com/projects/1837564"><img src="https://cdn.simpleicons.org/curseforge" width="16" alt="">&nbsp;CurseForge</a> |

## 🌐 Translating

Translations are managed on [Crowdin](https://crowdin.com/project/creeperkatze-mc-mods). You can contribute without any technical knowledge, just pick your language and start translating.

New translations are automatically pulled every Monday.

## 🛠️ Development

Any installed JDK can launch `./gradlew`. Gradle runs itself on JDK 25 and compiles each Minecraft version with the JDK set as `java` in its `gradle/minecraft/<minecraft>.versions.toml`, downloading any that are missing.

| Command                                           | What it does                              |
| ------------------------------------------------- | ----------------------------------------- |
| `./gradlew build`                                 | Build all mods                            |
| `./gradlew :<mod>:<minecraft>-<loader>:runClient` | Launch a development client               |
| `./gradlew runAll -PrunAll=<minecraft>-<loader>`  | Launch a client with every mod            |
| `./gradlew :<mod>:<minecraft>-fabric:genSources`  | Decompile Minecraft for browsing its code |
