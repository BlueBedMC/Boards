package com.bluebed.leaderboards.board;

import lombok.Getter;
import org.bukkit.Location;

@Getter
public class Board extends BoardDisplay {
    private final Location loc;

    private final BoardTitle title;
    private final BoardTimer timer;
    private final BoardLines lines;

    public Board(Location loc, BoardTitle title, BoardLines lines) {
        this.loc = loc;
        this.title = title;
        this.lines = lines;

        System.out.println(title.getName());

        this.timer = new BoardTimer(loc.clone().subtract(0, 0.25, 0), () -> {
            remove();
            BoardManager.nextBoard();
        });

        init();
    }

    @Override
    public void init() {
        title.init();
        timer.init();
        lines.init();
    }

    @Override
    public void start() {
        title.start();
        lines.start();
        timer.start();
    }

    @Override
    public void remove() {
        timer.remove();
    }

}
