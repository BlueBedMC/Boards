package com.bluebed.leaderboards.board;

import com.bluebed.leaderboards.Leaderboards;
import com.bluebed.leaderboards.util.TextDisplayUtil;
import lombok.Getter;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

import java.util.ArrayList;
import java.util.List;

@Getter
public class BoardLines extends BoardDisplay {
    private final Location loc;
    private final List<String> lines;
    private final List<TextDisplay> textDisplays = new ArrayList<>();

    private BukkitTask animationTask;

    public BoardLines(Location loc, List<String> lines) {
        this.loc = loc;
        this.lines = lines;

        for (int i = 0; i < 10; i++) {
            // spawn them a bit left
            TextDisplay textDisplay = loc.getWorld().spawn(loc.clone().subtract(0.5, 0.3 * i, 0), TextDisplay.class);
            textDisplays.add(textDisplay);
        }
    }

    @Override
    public void init() {
        for (TextDisplay textDisplay : textDisplays) {
            int index = textDisplays.indexOf(textDisplay);
            if (lines.size() < index) break;

            TextDisplayUtil.removeBackground(textDisplay);
            TextDisplayUtil.setFixed(textDisplay);
            TextDisplayUtil.setScale(textDisplay, 1F);
            TextDisplayUtil.setOpacity(textDisplay, (byte) 0);
            textDisplay.text(Component.text(lines.get(index)));
        }
    }

    @Override
    public void start() {
        Location base = loc.clone();
        double targetX = base.getX();

        animationTask = new BukkitRunnable() {
            int tick = 0;

            @Override
            public void run() {
                boolean allDone = true;

                for (int i = 0; i < textDisplays.size(); i++) {
                    TextDisplay td = textDisplays.get(i);

                    if (tick < i) {
                        allDone = false;
                        continue;
                    }

                    double progress = Math.min(1, (tick - i) / 10.0);
                    double eased = easeOutCubic(progress);

                    Location loc = td.getLocation();
                    double currentX = loc.getX();
                    double newX = targetX - 1 + (1 * progress);

                    loc.setX(newX);
                    td.teleport(loc);

                    byte opacity = (byte) (-128 + (127 * eased));
                    td.setTextOpacity(opacity);

                    if (progress < 1) allDone = false;
                }

                tick++;
                if (allDone) cancel();
            }
        }.runTaskTimer(Leaderboards.getPlugin(), 6L, 1L);
    }

    @Override
    public void remove() {
        if (animationTask != null) animationTask.cancel();

        Location base = loc.clone();
        double targetX = base.getX();

        new BukkitRunnable() {
            int tick = 0;

            @Override
            public void run() {
                boolean allDone = true;

                for (int i = 0; i < textDisplays.size(); i++) {
                    TextDisplay td = textDisplays.get(i);

                    if (tick < i) {
                        allDone = false;
                        continue;
                    }

                    double progress = Math.min(1, (tick - i) / 10.0);
                    double eased = easeInCubic(progress);

                    Location loc = td.getLocation();
                    double currentX = loc.getX();
                    double newX = targetX + (1 * progress);

                    loc.setX(newX);
                    td.teleport(loc);

                    byte opacity = (byte) (128 - (127 * eased));
                    td.setTextOpacity(opacity);

                    if (progress < 1) allDone = false;
                }

                tick++;

                if (allDone) {
                    for (TextDisplay td : textDisplays) td.remove();
                    textDisplays.clear();
                    cancel();
                }
            }
        }.runTaskTimer(Leaderboards.getPlugin(), 0L, 1L);
    }

    private double easeOutCubic(double x) {
        return 1 - Math.pow(1 - x, 3);
    }

    private double easeInCubic(double x) {
        return x * x * x;
    }

}
