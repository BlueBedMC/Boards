package com.bluebed.leaderboards.board;

import com.bluebed.leaderboards.Leaderboards;
import com.bluebed.leaderboards.util.TextDisplayUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Color;
import org.bukkit.Location;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.util.Transformation;

public class BoardTimer extends BoardDisplay {

    private final TextDisplay background;
    private final TextDisplay timer;
    private final Runnable onComplete;
    private BukkitTask animationTask;

    public BoardTimer(Location loc, Runnable onComplete) {
        background = loc.getWorld().spawn(loc, TextDisplay.class);
        timer = loc.getWorld().spawn(loc, TextDisplay.class);
        this.onComplete = onComplete;
    }

    @Override
    public void init() {
        background.setBackgroundColor(Color.GRAY);
        background.setAlignment(TextDisplay.TextAlignment.CENTER);
        TextDisplayUtil.setScale(background, 30, 0.3F, 0);
        TextDisplayUtil.setFixed(background);

        timer.setBackgroundColor(Color.SILVER);
        timer.setAlignment(TextDisplay.TextAlignment.CENTER);
        TextDisplayUtil.setScale(timer, 0, 0.3F, 0);
        TextDisplayUtil.setFixed(timer);
    }

    @Override
    public void start() {
        //background.text(Component.text(" "));
        timer.text(Component.text(" "));

        animationTask = new BukkitRunnable() {
            boolean removedLines = false;

            @Override
            public void run() {
                Transformation trans = timer.getTransformation();
                float currentX = trans.getScale().x;

                if (currentX >= 29 && !removedLines) {
                    removedLines = true;
                    Board currentBoard = BoardManager.getCurrentBoard();
                    currentBoard.getLines().remove();
                    currentBoard.getTitle().remove();
                }

                if (currentX >= 30) {
                    onComplete.run();
                    cancel();
                    return;
                }

                trans.getScale().set(currentX + 0.25f, trans.getScale().y, trans.getScale().z);
                timer.setTransformation(trans);
            }
        }.runTaskTimer(Leaderboards.getPlugin(), 0L, 2L);
    }


    @Override
    public void remove() {
        animationTask.cancel();
        timer.remove();
        background.remove();
    }
}
