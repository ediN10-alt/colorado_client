# Colorado Client (Minecraft Java 1.21.4, Fabric)

## JAR bauen
Am PC: JDK 21 und Gradle 8.12 installieren, im Ordner `gradle build` ausführen.
Die Datei liegt dann in `build/libs/`.

Ohne Installation: Ordnerinhalt (inklusive `.github`) in ein GitHub-Repository laden,
unter "Actions" den Build abwarten und das Artefakt `colorado-client` herunterladen.

## Installieren
1. Fabric Loader für 1.21.4 installieren (fabricmc.net)
2. Fabric API (1.21.4) und die Colorado-JAR in den `mods`-Ordner legen
3. Spiel starten. Rechte Umschalttaste = Menü, C = Zoom

Manche Server verbieten einzelne Funktionen (z. B. Fullbright). Vorher die Regeln lesen.
