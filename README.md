# Gardnercraft

Gardnercraft is a Fabric server-side mod that adds Gardnercraft-themed items and an armor trim while using Polymer so vanilla clients can see the custom textures through a server resource pack.

## Features

- Adds `The Gardnercraft` custom item.
- Adds the Gardnercraft armor trim smithing template.
- Adds the Gardnercraft music disc with a custom song.
- Includes custom item and armor trim textures.
- Uses Polymer resource pack metadata so the server-generated pack includes this mod's assets.

## Requirements

- Minecraft `26.4`
- Fabric Loader `0.20.1` or newer
- Java `25`
- Fabric API `0.169.3+26.4` or newer
- Polymer bundled `0.19.0+26.4-rc-1` on the server, which provides Polymer Core and Polymer Resource Pack

Vanilla clients can join, but they must accept the server resource pack to see the custom textures.

## Recommendations

- [Gardnercraft Advancements Pack](https://github.com/ILLEGALKONG/gardnercraft_advancements)

## Roadmap

- Modrinth and Curseforge Page
- More Version Compatibility

## Building

Requires a JDK 25 (not just a JRE). Run:

```powershell
./gradlew build
```

On Windows, this project writes Gradle build output to:

```text
%LOCALAPPDATA%\GardnercraftMod\build
```

This avoids OneDrive file-lock issues when the project is stored inside a synced Desktop folder. On other operating systems, Gradle uses the normal project `build/` directory.

The built mod jar is created under:

```text
%LOCALAPPDATA%\GardnercraftMod\build\libs
```

## Server Installation

Place the Gardnercraft mod jar in the server `mods` folder. Players do not need the Gardnercraft mod installed on their client.

Also place Polymer bundled in the server `mods` folder:

```text
polymer-bundled-0.19.0+26.4-rc-1.jar
```

Start the server once, then enable Polymer AutoHost in:

```text
config/polymer/auto-host.json
```

Set:

```json
{
  "enabled": true
}
```

If the server is behind a proxy, tunnel, panel, or domain setup, make sure AutoHost is configured with a public address that players can reach. If the resource pack prompt appears but the client fails to download it, the AutoHost URL is the first thing to check.

## Development Notes

Polymer dependencies are resolved through the Nucleoid Maven repository. The local `libs/` folder is intentionally ignored and should not be committed.

Do not commit generated folders or files such as:

- `.gradle/`
- `build/`
- `bin/`
- `libs/`
- generated mod jars
- generated Polymer resource packs
- server logs, worlds, configs, or crash reports

## License

This project is licensed under the MIT License. See [LICENSE](LICENSE) for details.
