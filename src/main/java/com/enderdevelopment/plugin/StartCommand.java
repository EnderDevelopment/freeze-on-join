package com.enderdevelopment.plugin;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.title.Title;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.time.Duration;
import java.util.List;

public final class StartCommand implements CommandExecutor, TabCompleter {

    private final Main plugin;

    public StartCommand(Main plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        plugin.unfreezeAll();
        Title title = Title.title(
                Component.text("START").color(NamedTextColor.GOLD),
                Component.text("The game has begun!").color(NamedTextColor.YELLOW),
                Title.Times.times(Duration.ofMillis(300), Duration.ofMillis(2500), Duration.ofMillis(500))
        );
        for (Player p : plugin.getServer().getOnlinePlayers()) {
            p.showTitle(title);
        }
        plugin.getServer().sendMessage(
                Component.text("The game has started!").color(NamedTextColor.GOLD)
        );
        return true;
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        return List.of();
    }
}
