# Utilitary

[Documentation](https://fraynn.pages.dev/utilitary/intro) | [Modrinth](https://modrinth.com/mod/utilitary)

The official library for Utilitary Minecraft library mod.

---
## Authors

- [Fraynn](https://fraynn.pages.dev/):
    - Programmer: ProstStuff
    - Documentation Writer: Freyya (CallMeFreyya)

---

[License (LGPL-3.0)](./LICENSE.md)

---

## Maven

```gradle
repositories {
    maven {
		name = "JitPack"
		url = uri('https://jitpack.io')
	}
}

dependencies {
    // In Common gradle
    compileOnly "com.github.ProstStuff.Utilitary:common:<version>-<minecraft_version>"
    // In Fabric gradle
    implementation "com.github.ProstStuff.Utilitary:fabric:<version>-<minecraft_version>"
    // In NeoForge gradle
    implementation "com.github.ProstStuff.Utilitary:neoforge:<version>-<minecraft_version>"
}
```