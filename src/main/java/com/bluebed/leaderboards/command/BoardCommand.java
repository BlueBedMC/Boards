package com.bluebed.leaderboards.command;

import com.bluebed.leaderboards.board.BoardManager;
import com.bluebed.leaderboards.board.BoardTitle;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class BoardCommand implements CommandExecutor {
    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String s, @NotNull String[] args) {
        if (!(sender instanceof Player player)) return true;

        if (!player.hasPermission("board.admin")) {
            player.sendMessage("§cNo permission, sorry!");
            return true;
        }

        player.sendMessage("§aSet board to your location.");
        BoardManager.setLocation(player.getLocation());
        if (!BoardManager.isRunning()) BoardManager.create();

        return false;
    }
}
