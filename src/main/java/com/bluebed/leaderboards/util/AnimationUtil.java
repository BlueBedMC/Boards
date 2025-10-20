package com.bluebed.leaderboards.util;

import org.bukkit.entity.TextDisplay;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.util.Transformation;
import org.joml.Vector3f;

public class AnimationUtil {

    public static void animateScale(Plugin plugin, TextDisplay display, float from, float to, float step, Runnable onFinish) {
        Vector3f start = new Vector3f(from, from, from);

        Transformation transformation = display.getTransformation();
        transformation.getScale().set(start);
        display.setTransformation(transformation);

        new BukkitRunnable() {
            float current = from;

            @Override
            public void run() {
                if ((step > 0 && current >= to) || (step < 0 && current <= to)) {
                    Vector3f target = new Vector3f(to, to, to);

                    Transformation transformation = display.getTransformation();
                    transformation.getScale().set(target);
                    display.setTransformation(transformation);

                    if (onFinish != null) onFinish.run();
                    cancel();
                    return;
                }

                current += step;
                Vector3f scale = new Vector3f(current, current, current);

                Transformation transformation = display.getTransformation();
                transformation.getScale().set(scale);
                display.setTransformation(transformation);
            }
        }.runTaskTimer(plugin, 0L, 1L);
    }

}
