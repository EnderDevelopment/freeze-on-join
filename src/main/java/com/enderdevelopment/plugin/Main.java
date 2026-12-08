package com.enderdevelopment.plugin;

import org.bukkit.Bukkit;
import org.bukkit.GameMode;
import org.bukkit.entity.Player;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Vector;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class Main extends JavaPlugin {

    private final Set<UUID> frozen = new HashSet<>();
    private BukkitTask task;

    @Override
    public void onEnable() {
        Bukkit.getPluginManager().registerEvents(new FreezeListener(this), this);
        StartCommand startCommand = new StartCommand(this);
        getCommand("start").setExecutor(startCommand);
        getCommand("start").setTabCompleter(startCommand);
        // Re-apply the freeze state every tick so players cannot move or look around.
        task = Bukkit.getScheduler().runTaskTimer(this, this::applyFreeze, 1L, 1L);
    }

    @Override
    public void onDisable() {
        if (task != null) {
            task.cancel();
        }
        frozen.clear();
    }

    public void freeze(UUID id) {
        frozen.add(id);
        Player p = Bukkit.getPlayer(id);
        if (p != null) {
            applyTo(p);
        }
    }

    public boolean isFrozen(UUID id) {
        return frozen.contains(id);
    }

    public Set<UUID> getFrozen() {
        return frozen;
    }

    public void unfreezeAll() {
        frozen.clear();
        for (Player p : Bukkit.getOnlinePlayers()) {
            if (p.getGameMode() == GameMode.SPECTATOR) {
                p.setGameMode(GameMode.SURVIVAL);
            }
        }
    }

    /** Enforces the frozen state: spectator mode removes movement and camera control. */
    private void applyFreeze() {
        for (UUID id : frozen) {
            Player p = Bukkit.getPlayer(id);
            if (p != null) {
                applyTo(p);
            }
        }
    }

    private void applyTo(Player p) {
        p.setGameMode(GameMode.SPECTATOR);
        p.setVelocity(new Vector(0, 0, 0));
        p.setFreezeTicks(Math.max(p.getFreezeTicks(), 40));
        if (p.isInsideVehicle()) {
            p.leaveVehicle();
        }
    }
}
