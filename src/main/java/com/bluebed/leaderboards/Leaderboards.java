package com.bluebed.leaderboards;

import com.bluebed.leaderboards.board.BoardManager;
import com.bluebed.leaderboards.command.BoardCommand;
import lombok.Getter;
import org.bukkit.plugin.java.JavaPlugin;

public final class Leaderboards extends JavaPlugin {

    @Getter
    private static Leaderboards plugin;

    @Override
    public void onEnable() {
        plugin = this;

        getCommand("board").setExecutor(new BoardCommand());
    }

    @Override
    public void onDisable() {
        BoardManager.getCurrentBoard().remove();
    }
}
