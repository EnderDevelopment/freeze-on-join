# FreezeOnJoin – Minecraft Plugin

FreezeOnJoin is a Minecraft plugin for Paper 1.21 servers that freezes every player the moment they join the server, blocking both movement and camera control until an owner runs the `/start` command. When the game starts, all players are unfrozen and everyone online sees a large "START" title on screen. This makes the plugin ideal for minigames, events, and timed challenges where all participants should wait for a simultaneous start signal. Frozen players are kept frozen across respawns, teleports, and even reconnects, so the state is enforced reliably until the owner releases everyone.

## Install

1. Build the plugin with Maven (`mvn package`) or download the ready-made `plugin.jar`.
2. Place the jar file into the `plugins` folder of your Paper server (version 1.21 or newer).
3. Restart the server. The plugin is enabled automatically and requires no configuration.

## Use

1. Players who join the server are placed into spectator mode immediately and cannot move or turn their camera.
2. A player with the `freezestart.start` permission (server operators by default) runs `/start`.
3. All players are released from spectator mode, and a "START – The game has begun!" title is shown to everyone online, along with a chat message.
4. Frozen state persists through respawns, teleports, and relogs until `/start` is executed.

---

More Minecraft plugin projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/2a895a7f-3d3c-4a69-81c1-286898d37687?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=2a895a7f-3d3c-4a69-81c1-286898d37687
