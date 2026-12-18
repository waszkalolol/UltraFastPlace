UltraFastPlace - Fabric 1.21.4

FEATURES
- Press P in-game to open the settings screen.
- Toggle FastPlace ON/OFF.
- Set delay from 0 to 4 ticks.
- Settings are saved in config/ultrafastplace.properties.
- Client-side only.

BUILD
1. Install Java 21 (JDK).
2. Install Gradle 8.10.2 or another Gradle version compatible with Fabric Loom 1.9.
3. Open this folder in a terminal.
4. Run:
   gradle build
5. The mod JAR will be in:
   build/libs/ultrafastplace-1.0.0.jar

INSTALL
Put the built JAR into .minecraft/mods.
Use Minecraft 1.21.4, Fabric Loader, and Fabric API 0.119.2+1.21.4.

NOTE
Delay 0 removes the local item-use cooldown as far as this client helper can.
It does not bypass server-side limits, anti-cheat, or server rules. Some servers
may reject rapid placement or disallow this kind of modification. Use only where
client-side modifications are permitted.
