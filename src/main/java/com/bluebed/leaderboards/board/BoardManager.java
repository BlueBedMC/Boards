package com.bluebed.leaderboards.board;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.Location;

import java.util.ArrayList;
import java.util.List;

public class BoardManager {

    @Setter
    @Getter
    private static Board currentBoard;

    @Setter
    @Getter
    private static Location location;

    private static List<Board> boards = new ArrayList<>();

    @Getter
    private static boolean running = false;

    public static void create() {
        running = true;

        boards.clear();

        boards = new ArrayList<>();

        boards.add(
                new Board(
                        location,
                        new BoardTitle(location) {
                            @Override
                            public String getColor() {
                                return "§e§l";
                            }

                            @Override
                            public String getIcon() {
                                return "\uD83D\uDCD5";
                            }

                            @Override
                            public String getName() {
                                return "NOTICES";
                            }

                            @Override
                            public String getDescription() {
                                return "";
                            }
                        },
                        new BoardLines(location.clone().subtract(0, 0.8, 0),
                                List.of(
                                        "§e\uD83E\uDDF1 §fAdded new §dRandomiser §fmode",
                                        "§4⚔ §dPractice PvP §fbugs fixed",
                                        "§a\uD83C\uDF0D §fSurvival reset!",
                                        "§b\uD83D\uDC8E §fGangs rewards increased",
                                        "§c\uD83E\uDE93 §fMace improved",
                                        "§2\uD83D\uDC38 §aFrog UHC §freturns §eFriday",
                                        "§6\uD83C\uDF81 §fNew vote crate prizes!",
                                        "§6\uD83D\uDD25 §fLifesteal hearts patched",
                                        "§7\uD83D\uDCAC §fChat formatting updated",
                                        "§f\uD83E\uDDED New /map command added"
                                ))
                )
        );

        boards.add(
                new Board(
                        location,
                        new BoardTitle(location) {
                            @Override
                            public String getColor() {
                                return "§6§l";
                            }

                            @Override
                            public String getIcon() {
                                return "\uD83C\uDFC6";
                            }

                            @Override
                            public String getName() {
                                return "LEADERBOARD";
                            }

                            @Override
                            public String getDescription() {
                                return "§7⌚ Resets in 67h";
                            }
                        },
                        new BoardLines(location.clone().subtract(0, 0.8, 0),
                                List.of(
                                        "§61. §eBlue_Bed §7- §f1520 pts",
                                        "§62. §bquadflame §7- §f1410 pts",
                                        "§63. §ahi12167pies §7- §f1330 pts",
                                        "§64. §dPlantal §7- §f1215 pts",
                                        "§65. §fstasio §7- §f1102 pts",
                                        "§66. §coek §7- §f975 pts",
                                        "§67. §9Cyan_Bed §7- §f860 pts",
                                        "§68. §exFlxme §7- §f835 pts",
                                        "§69. §aNotch §7- §f790 pts",
                                        "§610. §7jeb_ §7- §f725 pts"
                                ))
                )
        );
        boards.add(
                new Board(
                        location,
                        new BoardTitle(location) {
                            @Override
                            public String getColor() {
                                return "§d§l";
                            }

                            @Override
                            public String getIcon() {
                                return "\uD83C\uDF89";
                            }

                            @Override
                            public String getName() {
                                return "EVENTS";
                            }

                            @Override
                            public String getDescription() {
                                return "";
                            }
                        },
                        new BoardLines(location.clone().subtract(0, 0.8, 0),
                                List.of(
                                        "§d🎯 §fArchery Contest §7- §aOngoing",
                                        "§b🐸 §fFrog UHC §7- §eThis Friday",
                                        "§6🔥 §fPvP Blitz §7- §fSaturday 7PM",
                                        "§a🪓 §fMining Rush §7- §fStarts Monday",
                                        "§e💰 §fDouble Coins Weekend!",
                                        "§c🎲 §fMini Event Rotation soon",
                                        "§d🎁 §fTop voters get crates",
                                        "§7🕒 §fNext reset: §e24 Oct",
                                        "§b📜 §fJoin §e/discord §ffor info",
                                        "§f🏁 §fEvent rewards coming soon"
                                ))
                )
        );

        nextBoard();
    }

    public static void nextBoard() {
        if (boards.isEmpty()) return;

        if (currentBoard != null) {
            currentBoard.remove();
        }

        int index = (currentBoard == null) ? 0 : boards.indexOf(currentBoard) + 1;
        if (index >= boards.size()) {
            create();
            index = 0;
        }

        currentBoard = boards.get(index);
        currentBoard.start();
    }
}
