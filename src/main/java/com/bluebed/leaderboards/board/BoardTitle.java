package com.bluebed.leaderboards.board;

import com.bluebed.leaderboards.Leaderboards;
import com.bluebed.leaderboards.util.AnimationUtil;
import com.bluebed.leaderboards.util.TextDisplayUtil;
import net.kyori.adventure.text.Component;
import org.bukkit.Location;
import org.bukkit.entity.TextDisplay;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.scheduler.BukkitTask;

public abstract class BoardTitle {
    private final Location loc;
    private final TextDisplay title;
    private final TextDisplay description;
    private BukkitTask animationTask;

    public abstract String getColor();
    public abstract String getIcon();
    public abstract String getName();
    public abstract String getDescription();

    public BoardTitle(Location loc) {
        this.loc = loc;
        this.title = loc.getWorld().spawn(loc, TextDisplay.class);
        this.description = loc.getWorld().spawn(loc.clone().subtract(0, 0.15, 0), TextDisplay.class);
    }

    public void init() {
        TextDisplayUtil.removeBackground(title);
        TextDisplayUtil.setFixed(title);
        TextDisplayUtil.setScale(title, 2.5f);

        TextDisplayUtil.removeBackground(description);
        TextDisplayUtil.setFixed(description);
        TextDisplayUtil.setScale(description, 0.5f);
        TextDisplayUtil.setOpacity(description, (byte) 0);
    }

    public void start() {
        System.out.println(getName());
        title.text(Component.text(getColor() + getIcon()));
        description.text(Component.text(getDescription()));

        // big
        AnimationUtil.animateScale(Leaderboards.getPlugin(), title, 2.5f, 3.5f, 0.1f, () -> {
            // small
            AnimationUtil.animateScale(Leaderboards.getPlugin(), title, 3.5f, 2.5f, -0.2f, () -> {
                // text
                if (animationTask != null) animationTask.cancel();

                animationTask = new BukkitRunnable() {
                    int textIndex = 0;

                    @Override
                    public void run() {
                        if (textIndex == 0) title.text(title.text().append(Component.text(" " + getColor())));
                        if (textIndex >= getName().length()) {
                            cancel();
                            return;
                        }

                        // Build new text each tick
                        String partial = getName().substring(0, textIndex + 1);
                        title.text(Component.text(getColor() + getIcon() + " " + partial));

                        textIndex++;
                    }
                }.runTaskTimer(Leaderboards.getPlugin(), 0, 1L);

                Location base = loc.clone();
                double targetX = base.getX();

                new BukkitRunnable() {
                    int tick = 0;

                    @Override
                    public void run() {
                        boolean allDone = true;

                        double progress = Math.min(1, tick / 10.0);
                        double eased = easeOutCubic(progress);

                        Location loc = description.getLocation();
                        double currentX = loc.getX();
                        double newX = targetX - 0.3 + (0.3 * progress);

                        loc.setX(newX);
                        description.teleport(loc);

                        byte opacity = (byte) (-128 + (127 * eased));
                        description.setTextOpacity(opacity);

                        if (progress < 1) allDone = false;

                        tick++;
                        if (allDone) cancel();
                    }
                }.runTaskTimer(Leaderboards.getPlugin(), 0L, 1L);
            });
        });

    }

    public void remove() {
        if (animationTask != null) animationTask.cancel();

        animationTask = new BukkitRunnable() {
            float i = 0;

            @Override
            public void run() {
                if (i > 0.5) {
                    cancel();
                    return;
                }

                byte opacity = (byte) (127 - (i * 25));
                description.setTextOpacity(opacity);

                Location loc = description.getLocation();
                loc.add(0.05, 0, 0);
                description.teleport(loc);

                i++;
            }
        }.runTaskTimer(Leaderboards.getPlugin(), 0, 2L);

        Location base = loc.clone();
        double targetX = base.getX();

        new BukkitRunnable() {
            int tick = 0;

            @Override
            public void run() {
                boolean allDone = true;

                double progress = Math.min(1, tick / 10.0);
                double eased = easeInCubic(progress);

                Location loc = description.getLocation();
                double currentX = loc.getX();
                double newX = targetX + (0.3 * progress);

                loc.setX(newX);
                description.teleport(loc);

                byte opacity = (byte) (128 - (127 * eased));
                description.setTextOpacity(opacity);

                if (progress < 1) allDone = false;

                tick++;

                if (allDone) {
                    title.remove();
                    description.remove();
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
