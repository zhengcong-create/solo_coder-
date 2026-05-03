package com.pokemon.ui;

import com.pokemon.model.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private static Scanner scanner = new Scanner(System.in);

    public static void clearScreen() {
        try {
            if (System.getProperty("os.name").contains("Windows")) {
                new ProcessBuilder("cmd", "/c", "cls").inheritIO().start().waitFor();
            } else {
                System.out.print("\033[H\033[2J");
                System.out.flush();
            }
        } catch (Exception e) {
            for (int i = 0; i < 50; i++) {
                System.out.println();
            }
        }
    }

    public static void printTitle() {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                                      ║");
        System.out.println("║    ██████╗  ██████╗ ██╗  ██╗███████╗███╗   ███╗ ██████╗ ███╗   ██╗           ║");
        System.out.println("║    ██╔══██╗██╔═══██╗██║ ██╔╝██╔════╝████╗ ████║██╔═══██╗████╗  ██║           ║");
        System.out.println("║    ██████╔╝██║   ██║█████╔╝ █████╗  ██╔████╔██║██║   ██║██╔██╗ ██║           ║");
        System.out.println("║    ██╔═══╝ ██║   ██║██╔═██╗ ██╔══╝  ██║╚██╔╝██║██║   ██║██║╚██╗██║           ║");
        System.out.println("║    ██║     ╚██████╔╝██║  ██╗███████╗██║ ╚═╝ ██║╚██████╔╝██║ ╚████║           ║");
        System.out.println("║    ╚═╝      ╚═════╝ ╚═╝  ╚═╝╚══════╝╚═╝     ╚═╝ ╚═════╝ ╚═╝  ╚═══╝           ║");
        System.out.println("║                                                                                      ║");
        System.out.println("║                              终端版宝可梦战斗游戏                                   ║");
        System.out.println("║                               基于回合制的精彩对决                                   ║");
        System.out.println("║                                                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public static void printMainMenu(Player player, Difficulty difficulty) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                    主 菜 单                                         ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                                      ║");
        System.out.println("║   ╔═══════════════════════════════╗   ╔═══════════════════════════════╗          ║");
        System.out.println("║   ║  训练师信息                    ║   ║  游戏状态                      ║          ║");
        System.out.println("║   ╠═══════════════════════════════╣   ╠═══════════════════════════════╣          ║");
        System.out.println("║   ║  名字: " + padRight(player.getName(), 22) + "║   ║  金币: " + padRight(String.valueOf(player.getMoney()), 22) + "║          ║");
        System.out.println("║   ║  连胜: " + padRight(String.valueOf(player.getWinStreak()) + " 场", 22) + "║   ║  难度: " + padRight(difficulty.getName(), 22) + "║          ║");
        System.out.println("║   ║  战绩: " + padRight(player.getTotalWins() + "胜 / " + player.getTotalLosses() + "负", 22) + "║   ║  队伍: " + padRight(player.getTeam().size() + "/6 只", 22) + "║          ║");
        System.out.println("║   ╚═══════════════════════════════╝   ╚═══════════════════════════════╝          ║");
        System.out.println("║                                                                                      ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                                      ║");
        System.out.println("║   ┌────────────────────────────────────────────────────────────────────────────┐   ║");
        System.out.println("║   │  【1】野生宝可梦战斗  │  【2】训练师对战  │  【3】查看队伍                  │   ║");
        System.out.println("║   ├────────────────────────────────────────────────────────────────────────────┤   ║");
        System.out.println("║   │  【4】调整难度        │  【5】游戏说明    │  【6】退出游戏                  │   ║");
        System.out.println("║   └────────────────────────────────────────────────────────────────────────────┘   ║");
        System.out.println("║                                                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════╝");
    }

    public static void printDualBattleScreen(Pokemon playerPokemon, Pokemon enemyPokemon, boolean isWild) {
        System.out.println();
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                    ⚔️  战 斗  ⚔️                                   ║");
        System.out.println("╠══════════════════════════════════════════════════════════════════════════════════╣");
        System.out.println("║                                                                                      ║");
        
        printEnemySection(enemyPokemon, isWild);
        
        System.out.println("║                                                                                      ║");
        System.out.println("║   ──────────────────────────────────────────────────────────────────────────────   ║");
        System.out.println("║                                                                                      ║");
        
        printPlayerSection(playerPokemon);
        
        System.out.println("║                                                                                      ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════════╝");
    }

    private static void printEnemySection(Pokemon enemyPokemon, boolean isWild) {
        List<String> enemyArt = getPokemonArt(enemyPokemon.getName(), false);
        List<String> enemyStatus = getPokemonStatusDisplay(enemyPokemon, true);
        
        int maxLines = Math.max(enemyArt.size(), enemyStatus.size());
        
        for (int i = 0; i < maxLines; i++) {
            String artLine = i < enemyArt.size() ? enemyArt.get(i) : "";
            String statusLine = i < enemyStatus.size() ? enemyStatus.get(i) : "";
            
            System.out.println("║   " + padRight(artLine, 42) + "   " + padRight(statusLine, 35) + "    ║");
        }
        
        String title = isWild ? "野生宝可梦" : "对手宝可梦";
        System.out.println("║   ┌────────────────────────────────────────────────────────────────────────────┐   ║");
        System.out.println("║   │  " + padRight(title + ": " + enemyPokemon.getName(), 68) + "│   ║");
        System.out.println("║   └────────────────────────────────────────────────────────────────────────────┘   ║");
    }

    private static void printPlayerSection(Pokemon playerPokemon) {
        List<String> playerArt = getPokemonArt(playerPokemon.getName(), true);
        List<String> playerStatus = getPokemonStatusDisplay(playerPokemon, false);
        
        int maxLines = Math.max(playerArt.size(), playerStatus.size());
        
        for (int i = 0; i < maxLines; i++) {
            String statusLine = i < playerStatus.size() ? playerStatus.get(i) : "";
            String artLine = i < playerArt.size() ? playerArt.get(i) : "";
            
            System.out.println("║   " + padRight(statusLine, 35) + "   " + padRight(artLine, 42) + "    ║");
        }
        
        System.out.println("║   ┌────────────────────────────────────────────────────────────────────────────┐   ║");
        System.out.println("║   │  你的宝可梦: " + padRight(playerPokemon.getName(), 62) + "│   ║");
        System.out.println("║   └────────────────────────────────────────────────────────────────────────────┘   ║");
    }

    private static List<String> getPokemonStatusDisplay(Pokemon pokemon, boolean isEnemy) {
        List<String> display = new ArrayList<>();
        
        String levelStr = "Lv." + pokemon.getLevel();
        String typeStr = "属性: " + pokemon.getType();
        
        display.add("");
        display.add("  ┌─────────────────────────────┐");
        display.add("  │  " + padRight(pokemon.getName(), 15) + " " + padRight(levelStr, 10) + "│");
        display.add("  ├─────────────────────────────┤");
        display.add("  │  " + padRight(typeStr, 27) + "│");
        display.add("  │                             │");
        
        String hpBar = createColorHpBar(pokemon.getCurrentHp(), pokemon.getMaxHp());
        display.add("  │  HP: " + hpBar + " │");
        
        String hpText = pokemon.getCurrentHp() + "/" + pokemon.getMaxHp();
        display.add("  │      " + padRight(hpText, 22) + "│");
        
        if (pokemon.getPrimaryStatus() != StatusEffect.NONE) {
            display.add("  │  状态: " + padRight(pokemon.getPrimaryStatus().getChineseName(), 22) + "│");
        }
        
        display.add("  └─────────────────────────────┘");
        display.add("");
        
        return display;
    }

    private static String createColorHpBar(int current, int max) {
        int barLength = 15;
        double percent = (double) current / max;
        int filled = (int) (percent * barLength);
        
        StringBuilder bar = new StringBuilder();
        bar.append("[");
        
        for (int i = 0; i < filled; i++) {
            if (percent > 0.5) {
                bar.append("█");
            } else if (percent > 0.2) {
                bar.append("▓");
            } else {
                bar.append("░");
            }
        }
        
        for (int i = filled; i < barLength; i++) {
            bar.append(" ");
        }
        
        bar.append("]");
        return bar.toString();
    }

    public static List<String> getPokemonArt(String pokemonName, boolean isPlayer) {
        String lowerName = pokemonName.toLowerCase();
        List<String> art = new ArrayList<>();
        
        switch (lowerName) {
            case "皮卡丘":
                art = getPikachuArt(isPlayer);
                break;
            case "小火龙":
                art = getCharmanderArt(isPlayer);
                break;
            case "火恐龙":
                art = getCharmeleonArt(isPlayer);
                break;
            case "喷火龙":
                art = getCharizardArt(isPlayer);
                break;
            case "杰尼龟":
                art = getSquirtleArt(isPlayer);
                break;
            case "卡咪龟":
                art = getWartortleArt(isPlayer);
                break;
            case "水箭龟":
                art = getBlastoiseArt(isPlayer);
                break;
            case "妙蛙种子":
                art = getBulbasaurArt(isPlayer);
                break;
            case "妙蛙草":
                art = getIvysaurArt(isPlayer);
                break;
            case "妙蛙花":
                art = getVenusaurArt(isPlayer);
                break;
            case "胖丁":
                art = getJigglypuffArt(isPlayer);
                break;
            case "喵喵":
                art = getMeowthArt(isPlayer);
                break;
            case "可达鸭":
                art = getPsyduckArt(isPlayer);
                break;
            case "腕力":
                art = getMachopArt(isPlayer);
                break;
            case "鬼斯":
            case "鬼斯通":
            case "耿鬼":
                art = getGengarArt(isPlayer);
                break;
            case "大岩蛇":
                art = getOnixArt(isPlayer);
                break;
            case "迷你龙":
            case "哈克龙":
            case "快龙":
                art = getDragoniteArt(isPlayer);
                break;
            case "伊布":
                art = getEeveeArt(isPlayer);
                break;
            case "多边兽":
                art = getPorygonArt(isPlayer);
                break;
            case "由基拉":
            case "沙基拉":
            case "班基拉斯":
                art = getTyranitarArt(isPlayer);
                break;
            case "铁哑铃":
            case "金属怪":
            case "巨金怪":
                art = getMetagrossArt(isPlayer);
                break;
            default:
                art = getGenericPokemonArt(isPlayer);
                break;
        }
        
        return art;
    }

    private static List<String> getPikachuArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("              ,,-'''''\"\"\"\"\"\"\"\"\"\"\"\"\"\"'-.");
            art.add("            ,'    ,. - - - -.,          `.");
            art.add("          ,'     /             \\          `.");
            art.add("         /    ,'                 `.         \\");
            art.add("        /    /                     \\         \\");
            art.add("       /    |                       |         \\");
            art.add("      |     |      _         _      |         |");
            art.add("      |     |     | |       | |     |         |");
            art.add("      |     |     | |       | |     |         |");
            art.add("      |     |      \\\\       //      |         |");
            art.add("      |      \\      \\\\     //      /          |");
            art.add("       \\      \\      `._._.'      /          /");
            art.add("        \\      \\                  /          /");
            art.add("         \\      `-.            ,-'          /");
            art.add("          `.        `---------'          ,'");
            art.add("            `-.                      ,-'");
            art.add("               `-.              ,-'");
            art.add("                  `-.        ,-'");
            art.add("                     `------'");
        } else {
            art.add("                     `------'");
            art.add("                  ,-'        `-.");
            art.add("              ,-'              `-.");
            art.add("            ,-'                  `-.");
            art.add("          ,'                        `.");
            art.add("         /          `---------'          \\");
            art.add("        /      ,-'            `-.          \\");
            art.add("       /      /                  \\          \\");
            art.add("      |      /      `._._.'      \\          |");
            art.add("      |     |      //       \\\\      |         |");
            art.add("      |     |     //         \\\\     |         |");
            art.add("      |     |     | |       | |     |         |");
            art.add("      |     |     | |       | |     |         |");
            art.add("      |     |      ‾         ‾      |         |");
            art.add("       \\    |                       |         /");
            art.add("        \\    \\                     /         /");
            art.add("         \\    `.                 ,'         /");
            art.add("          `.     \\             /          ,'");
            art.add("            `.    `-, - - -.,-'         ,'");
            art.add("              `-.  ,. - - -.,        ,-'");
            art.add("                 ''-.,_______,.-''");
        }
        return art;
    }

    private static List<String> getCharmanderArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                      _");
            art.add("                     / \\");
            art.add("                    /   \\");
            art.add("                   /     \\");
            art.add("                  /       \\");
            art.add("                 /    _    \\");
            art.add("                /    / \\    \\");
            art.add("               /    /   \\    \\");
            art.add("              /    /     \\    \\");
            art.add("             |    |       |    |");
            art.add("             |    |   O   |    |");
            art.add("             |    |       |    |");
            art.add("             |     \\     /     |");
            art.add("              \\     \\   /     /");
            art.add("               \\     \\ /     /");
            art.add("                \\         /");
            art.add("                 \\       /");
            art.add("                  \\  _  /");
            art.add("                   \\./\\.");
            art.add("                    \\  /");
            art.add("                     \\/");
        } else {
            art.add("                     \\/");
            art.add("                    /  \\");
            art.add("                   /\\./\\");
            art.add("                  /  _  \\");
            art.add("                 /       \\");
            art.add("                /         \\");
            art.add("               /     \\ /     \\");
            art.add("              /     /   \\     \\");
            art.add("             |     /     \\     |");
            art.add("             |    |       |    |");
            art.add("             |    |   O   |    |");
            art.add("             |    |       |    |");
            art.add("              \\    \\     /    /");
            art.add("               \\    \\   /    /");
            art.add("                \\    \\ /    /");
            art.add("                 \\       /");
            art.add("                  \\     /");
            art.add("                   \\   /");
            art.add("                    \\ /");
            art.add("                     V");
        }
        return art;
    }

    private static List<String> getCharmeleonArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                        ___");
            art.add("                       /   \\");
            art.add("                      /     \\");
            art.add("                     /       \\");
            art.add("                    /         \\");
            art.add("                   /    _-_    \\");
            art.add("                  /   /   \\   \\");
            art.add("                 /   |     |   \\");
            art.add("                /    |  O  |    \\");
            art.add("               |     |     |     |");
            art.add("               |      \\   /      |");
            art.add("               |       \\ /       |");
            art.add("               |                 |");
            art.add("              /|    /\\_/\\    |\\");
            art.add("             / |   /     \\   | \\");
            art.add("            /  |  |       |  |  \\");
            art.add("           /   |  |       |  |   \\");
            art.add("          /    |  |       |  |    \\");
            art.add("         /      \\|       |/      \\");
            art.add("        /         \\     /         \\");
            art.add("       /           \\   /           \\");
            art.add("      /             \\ /             \\");
            art.add("     /                               \\");
            art.add("    /                                 \\");
        } else {
            art.add("    /                                 \\");
            art.add("     /                               \\");
            art.add("      \\             / \\             /");
            art.add("       \\           /   \\           /");
            art.add("        \\         /     \\         /");
            art.add("         \\      /|       |\\      /");
            art.add("          \\    | |       | |    /");
            art.add("           \\   | |       | |   /");
            art.add("            \\  | |       | |  /");
            art.add("             \\ |   \\     /   | /");
            art.add("              \\|    \\/_\\/    |/");
            art.add("               |                 |");
            art.add("               |       / \\       |");
            art.add("               |      /   \\      |");
            art.add("               |     |     |     |");
            art.add("                \\    |  O  |    /");
            art.add("                 \\   |     |   /");
            art.add("                  \\  \\   /  /");
            art.add("                   \\  -_-  /");
            art.add("                    \\     /");
            art.add("                     \\   /");
            art.add("                      \\ /");
            art.add("                       V");
        }
        return art;
    }

    private static List<String> getCharizardArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                           __");
            art.add("                          /  \\");
            art.add("                         /    \\");
            art.add("                        /      \\");
            art.add("                       /        \\");
            art.add("                      /    __    \\");
            art.add("                     /    /  \\    \\");
            art.add("                    /    /    \\    \\");
            art.add("                   /    |      |    \\");
            art.add("                  /     |  O   |     \\");
            art.add("                 /      |      |      \\");
            art.add("                /        \\  /        \\");
            art.add("               /          \\/          \\");
            art.add("              /                         \\");
            art.add("             /                           \\");
            art.add("            /                             \\");
            art.add("           /                               \\");
            art.add("          /                                 \\");
            art.add("         /                                   \\");
            art.add("        /                                     \\");
            art.add("       /                                       \\");
            art.add("      /                                         \\");
            art.add("     /                                           \\");
            art.add("    /                                             \\");
            art.add("   /                                               \\");
            art.add("  /                                                 \\");
            art.add(" /                                                   \\");
            art.add("/_____________________________________________________\\");
        } else {
            art.add("\\_____________________________________________________/");
            art.add(" \\                                                   /");
            art.add("  \\                                                 /");
            art.add("   \\                                               /");
            art.add("    \\                                             /");
            art.add("     \\                                           /");
            art.add("      \\                                         /");
            art.add("       \\                                       /");
            art.add("        \\                                     /");
            art.add("         \\                                   /");
            art.add("          \\                                 /");
            art.add("           \\                               /");
            art.add("            \\                             /");
            art.add("             \\                           /");
            art.add("              \\                         /");
            art.add("               \\          /\\          /");
            art.add("                \\        /  \\        /");
            art.add("                 \\      |      |      /");
            art.add("                  \\     |   O  |     /");
            art.add("                   \\    |      |    /");
            art.add("                    \\   \\    /   /");
            art.add("                     \\   \\  /   /");
            art.add("                      \\      /");
            art.add("                       \\    /");
            art.add("                        \\  /");
            art.add("                         \\/");
        }
        return art;
    }

    private static List<String> getSquirtleArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                    ________");
            art.add("                   /        \\");
            art.add("                  /          \\");
            art.add("                 /            \\");
            art.add("                /              \\");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /    \\     |");
            art.add("               |    |      |    |");
            art.add("               |    |      |    |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("              /|                |\\");
            art.add("             / |                | \\");
            art.add("            /  |                |  \\");
            art.add("           /   |________________|   \\");
            art.add("          /                          \\");
            art.add("         /                            \\");
            art.add("        /                              \\");
            art.add("       /                                \\");
            art.add("      /                                  \\");
            art.add("     /____________________________________\\");
        } else {
            art.add("     /____________________________________\\");
            art.add("      \\                                  /");
            art.add("       \\                                /");
            art.add("        \\                              /");
            art.add("         \\                            /");
            art.add("          \\                          /");
            art.add("           \\   |________________|   /");
            art.add("            \\  |                |  /");
            art.add("             \\ |                | /");
            art.add("              \\|                |/");
            art.add("               |                |");
            art.add("               |     /____\\     |");
            art.add("               |    |      |    |");
            art.add("               |    |      |    |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("                \\              /");
            art.add("                 \\            /");
            art.add("                  \\          /");
            art.add("                   \\________/");
        }
        return art;
    }

    private static List<String> getWartortleArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                         ______");
            art.add("                        /      \\");
            art.add("                       /        \\");
            art.add("                      /          \\");
            art.add("                     /            \\");
            art.add("                    /              \\");
            art.add("                   |                |");
            art.add("                   |    O      O    |");
            art.add("                   |                |");
            art.add("                   |       __       |");
            art.add("                   |      /  \\      |");
            art.add("                   |     |    |     |");
            art.add("                   |     |    |     |");
            art.add("                   |      \\__/      |");
            art.add("                   |                |");
            art.add("                  /|                |\\");
            art.add("                 / |                | \\");
            art.add("                /  |                |  \\");
            art.add("               /   |                |   \\");
            art.add("              /    |________________|    \\");
            art.add("             /                            \\");
            art.add("            /                              \\");
            art.add("           /                                \\");
            art.add("          /                                  \\");
            art.add("         /                                    \\");
            art.add("        /                                      \\");
            art.add("       /                                        \\");
            art.add("      /                                          \\");
            art.add("     /____________________________________________\\");
        } else {
            art.add("     /____________________________________________\\");
            art.add("      \\                                          /");
            art.add("       \\                                        /");
            art.add("        \\                                      /");
            art.add("         \\                                    /");
            art.add("          \\                                  /");
            art.add("           \\                                /");
            art.add("            \\                              /");
            art.add("             \\                            /");
            art.add("              \\    |________________|    /");
            art.add("               \\   |                |   /");
            art.add("                \\  |                |  /");
            art.add("                 \\ |                | /");
            art.add("                  \\|                |/");
            art.add("                   |                |");
            art.add("                   |      /__\\      |");
            art.add("                   |     |    |     |");
            art.add("                   |     |    |     |");
            art.add("                   |      \\  /      |");
            art.add("                   |       ‾‾       |");
            art.add("                   |                |");
            art.add("                   |    O      O    |");
            art.add("                   |                |");
            art.add("                    \\              /");
            art.add("                     \\            /");
            art.add("                      \\          /");
            art.add("                       \\        /");
            art.add("                        \\______/");
        }
        return art;
    }

    private static List<String> getBlastoiseArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                              ________");
            art.add("                             /        \\");
            art.add("                            /          \\");
            art.add("                           /            \\");
            art.add("                          /              \\");
            art.add("                         |                |");
            art.add("                         |    O      O    |");
            art.add("                         |                |");
            art.add("                         |       __       |");
            art.add("                         |      /  \\      |");
            art.add("                    _____ |     |    |     | _____");
            art.add("                   |     ||     |    |     ||     |");
            art.add("                   |     ||      \\__/      ||     |");
            art.add("                   |     ||                ||     |");
            art.add("                   |     |\\                /|     |");
            art.add("                   |      \\|            |/      |");
            art.add("                   |       |            |       |");
            art.add("                   |       |____________|       |");
            art.add("                   |                            |");
            art.add("                  /|                            |\\");
            art.add("                 / |                            | \\");
            art.add("                /  |                            |  \\");
            art.add("               /   |                            |   \\");
            art.add("              /    |____________________________|    \\");
            art.add("             /                                        \\");
            art.add("            /                                          \\");
            art.add("           /                                            \\");
            art.add("          /                                              \\");
            art.add("         /                                                \\");
            art.add("        /                                                  \\");
            art.add("       /                                                    \\");
            art.add("      /                                                      \\");
            art.add("     /________________________________________________________\\");
        } else {
            art.add("     /________________________________________________________\\");
            art.add("      \\                                                      /");
            art.add("       \\                                                    /");
            art.add("        \\                                                  /");
            art.add("         \\                                                /");
            art.add("          \\                                              /");
            art.add("           \\                                            /");
            art.add("            \\                                          /");
            art.add("             \\                                        /");
            art.add("              \\    |____________________________|    /");
            art.add("               \\   |                            |   /");
            art.add("                \\  |                            |  /");
            art.add("                 \\ |                            | /");
            art.add("                  \\|                            |/");
            art.add("                   |                            |");
            art.add("                   |       |____________|       |");
            art.add("                   |       |            |       |");
            art.add("                   |      /|            |\\      |");
            art.add("                   |     | \\            / |     |");
            art.add("                   |     ||                ||     |");
            art.add("                   |_____||      /\\__\\      ||_____|");
            art.add("                         |     |    |     |");
            art.add("                         |      \\  /      |");
            art.add("                         |       ‾‾       |");
            art.add("                         |                |");
            art.add("                         |    O      O    |");
            art.add("                         |                |");
            art.add("                          \\              /");
            art.add("                           \\            /");
            art.add("                            \\          /");
            art.add("                             \\________/");
        }
        return art;
    }

    private static List<String> getBulbasaurArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                        _______");
            art.add("                       /       \\");
            art.add("                      /         \\");
            art.add("                     /           \\");
            art.add("                    /             \\");
            art.add("                   /               \\");
            art.add("                  /        _        \\");
            art.add("                 /        / \\        \\");
            art.add("                /        /   \\        \\");
            art.add("               /        |     |        \\");
            art.add("              |         |  O  |         |");
            art.add("              |         |     |         |");
            art.add("              |          \\   /          |");
            art.add("              |           \\ /           |");
            art.add("              |                         |");
            art.add("              |    _______________    |");
            art.add("              |   /               \\   |");
            art.add("              |  |                 |  |");
            art.add("              |  |                 |  |");
            art.add("              |  |                 |  |");
            art.add("              |   \\_______________/   |");
            art.add("              |                         |");
            art.add("             /|                         |\\");
            art.add("            / |                         | \\");
            art.add("           /  |                         |  \\");
            art.add("          /   |_________________________|   \\");
            art.add("         /                                   \\");
            art.add("        /                                     \\");
            art.add("       /                                       \\");
            art.add("      /                                         \\");
            art.add("     /___________________________________________\\");
        } else {
            art.add("     /___________________________________________\\");
            art.add("      \\                                         /");
            art.add("       \\                                       /");
            art.add("        \\                                     /");
            art.add("         \\                                   /");
            art.add("          \\   |_________________________|   /");
            art.add("           \\  |                         |  /");
            art.add("            \\ |                         | /");
            art.add("             \\|                         |/");
            art.add("              |                         |");
            art.add("              |   /_______________\\   |");
            art.add("              |  |                 |  |");
            art.add("              |  |                 |  |");
            art.add("              |  |                 |  |");
            art.add("              |   \\_______________/   |");
            art.add("              |                         |");
            art.add("              |           / \\           |");
            art.add("              |          /   \\          |");
            art.add("              |         |     |         |");
            art.add("              |         |  O  |         |");
            art.add("               \\        |     |        /");
            art.add("                \\        \\   /        /");
            art.add("                 \\        \\ /        /");
            art.add("                  \\                 /");
            art.add("                   \\               /");
            art.add("                    \\             /");
            art.add("                     \\           /");
            art.add("                      \\         /");
            art.add("                       \\_______/");
        }
        return art;
    }

    private static List<String> getIvysaurArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                           ___");
            art.add("                          /   \\");
            art.add("                         /     \\");
            art.add("                        /       \\");
            art.add("                       /         \\");
            art.add("                      /           \\");
            art.add("                     /             \\");
            art.add("                    /               \\");
            art.add("                   /        _        \\");
            art.add("                  /        / \\        \\");
            art.add("                 /        /   \\        \\");
            art.add("                /        |     |        \\");
            art.add("               |         |  O  |         |");
            art.add("               |         |     |         |");
            art.add("               |          \\   /          |");
            art.add("               |           \\ /           |");
            art.add("               |                         |");
            art.add("               |    _________________    |");
            art.add("               |   /                 \\   |");
            art.add("               |  |                   |  |");
            art.add("               |  |                   |  |");
            art.add("               |  |                   |  |");
            art.add("               |   \\_________________/   |");
            art.add("               |                         |");
            art.add("              /|                         |\\");
            art.add("             / |                         | \\");
            art.add("            /  |                         |  \\");
            art.add("           /   |                         |   \\");
            art.add("          /    |_________________________|    \\");
            art.add("         /                                       \\");
            art.add("        /                                         \\");
            art.add("       /                                           \\");
            art.add("      /                                             \\");
            art.add("     /_______________________________________________\\");
        } else {
            art.add("     /_______________________________________________\\");
            art.add("      \\                                             /");
            art.add("       \\                                           /");
            art.add("        \\                                         /");
            art.add("         \\                                       /");
            art.add("          \\    |_________________________|    /");
            art.add("           \\   |                         |   /");
            art.add("            \\  |                         |  /");
            art.add("             \\ |                         | /");
            art.add("              \\|                         |/");
            art.add("               |                         |");
            art.add("               |   /_________________\\   |");
            art.add("               |  |                   |  |");
            art.add("               |  |                   |  |");
            art.add("               |  |                   |  |");
            art.add("               |   \\_________________/   |");
            art.add("               |                         |");
            art.add("               |           / \\           |");
            art.add("               |          /   \\          |");
            art.add("               |         |     |         |");
            art.add("               |         |  O  |         |");
            art.add("                \\        |     |        /");
            art.add("                 \\        \\   /        /");
            art.add("                  \\        \\ /        /");
            art.add("                   \\                 /");
            art.add("                    \\               /");
            art.add("                     \\             /");
            art.add("                      \\           /");
            art.add("                       \\         /");
            art.add("                        \\       /");
            art.add("                         \\     /");
            art.add("                          \\   /");
            art.add("                           \\_/");
        }
        return art;
    }

    private static List<String> getVenusaurArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                              ___");
            art.add("                             /   \\");
            art.add("                            /     \\");
            art.add("                           /       \\");
            art.add("                          /         \\");
            art.add("                         /           \\");
            art.add("                        /             \\");
            art.add("                       /               \\");
            art.add("                      /        _        \\");
            art.add("                     /        / \\        \\");
            art.add("                    /        /   \\        \\");
            art.add("                   /        |     |        \\");
            art.add("                  |         |  O  |         |");
            art.add("                  |         |     |         |");
            art.add("                  |          \\   /          |");
            art.add("                  |           \\ /           |");
            art.add("                  |                         |");
            art.add("            ______|    _________________    |______");
            art.add("           /      |   /                 \\   |      \\");
            art.add("          /       |  |                   |  |       \\");
            art.add("         /        |  |                   |  |        \\");
            art.add("        /         |  |                   |  |         \\");
            art.add("       /          |   \\_________________/   |          \\");
            art.add("      /           |                         |           \\");
            art.add("     /           /|                         |\\           \\");
            art.add("    /           / |                         | \\           \\");
            art.add("   /           /  |                         |  \\           \\");
            art.add("  /           /   |                         |   \\           \\");
            art.add(" /           /    |_________________________|    \\           \\");
            art.add("/           /                                       \\           \\");
            art.add("\\          /                                         \\          /");
            art.add(" \\        /                                           \\        /");
            art.add("  \\      /                                             \\      /");
            art.add("   \\____/                                               \\____/");
        } else {
            art.add("   \\____/                                               \\____/");
            art.add("  /      \\                                             /      \\");
            art.add(" /        \\                                           /        \\");
            art.add("/          \\                                         /          \\");
            art.add("\\           \\                                       /           /");
            art.add(" \\           \\    |_________________________|    /           /");
            art.add("  \\           \\   |                         |   /           /");
            art.add("   \\           \\  |                         |  /           /");
            art.add("    \\           \\ |                         | /           /");
            art.add("     \\           \\|                         |/           /");
            art.add("      \\           |                         |           /");
            art.add("       \\          |   /_________________\\   |          /");
            art.add("        \\         |  |                   |  |         /");
            art.add("         \\        |  |                   |  |        /");
            art.add("          \\       |  |                   |  |       /");
            art.add("           \\      |   \\_________________/   |      /");
            art.add("            ‾‾‾‾‾|                         |‾‾‾‾‾");
            art.add("                  |                         |");
            art.add("                  |           / \\           |");
            art.add("                  |          /   \\          |");
            art.add("                  |         |     |         |");
            art.add("                  |         |  O  |         |");
            art.add("                   \\        |     |        /");
            art.add("                    \\        \\   /        /");
            art.add("                     \\        \\ /        /");
            art.add("                      \\                 /");
            art.add("                       \\               /");
            art.add("                        \\             /");
            art.add("                         \\           /");
            art.add("                          \\         /");
            art.add("                           \\       /");
            art.add("                            \\     /");
            art.add("                             \\   /");
            art.add("                              \\_/");
        }
        return art;
    }

    private static List<String> getJigglypuffArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                      _________");
            art.add("                     /         \\");
            art.add("                    /           \\");
            art.add("                   /             \\");
            art.add("                  /               \\");
            art.add("                 /                 \\");
            art.add("                /                   \\");
            art.add("               |                     |");
            art.add("               |    O           O    |");
            art.add("               |                     |");
            art.add("               |          _          |");
            art.add("               |         / \\         |");
            art.add("               |        |   |        |");
            art.add("               |         \\_/         |");
            art.add("               |                     |");
            art.add("               |                     |");
            art.add("              /|                     |\\");
            art.add("             / |                     | \\");
            art.add("            /  |                     |  \\");
            art.add("           /   |                     |   \\");
            art.add("          /    |_____________________|    \\");
            art.add("         /                               \\");
            art.add("        /                                 \\");
            art.add("       /                                   \\");
            art.add("      /                                     \\");
            art.add("     /_______________________________________\\");
        } else {
            art.add("     /_______________________________________\\");
            art.add("      \\                                     /");
            art.add("       \\                                   /");
            art.add("        \\                                 /");
            art.add("         \\                               /");
            art.add("          \\    |_____________________|    /");
            art.add("           \\   |                     |   /");
            art.add("            \\  |                     |  /");
            art.add("             \\ |                     | /");
            art.add("              \\|                     |/");
            art.add("               |                     |");
            art.add("               |                     |");
            art.add("               |         /\\_         |");
            art.add("               |        |   |        |");
            art.add("               |         \\ /         |");
            art.add("               |          ‾          |");
            art.add("               |                     |");
            art.add("               |    O           O    |");
            art.add("               |                     |");
            art.add("                \\                   /");
            art.add("                 \\                 /");
            art.add("                  \\               /");
            art.add("                   \\             /");
            art.add("                    \\           /");
            art.add("                     \\_________/");
        }
        return art;
    }

    private static List<String> getMeowthArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                      ___");
            art.add("                     /   \\");
            art.add("                    /     \\");
            art.add("                   /       \\");
            art.add("                  /         \\");
            art.add("                 /    _-_    \\");
            art.add("                /    /   \\    \\");
            art.add("               /    |     |    \\");
            art.add("              /     |  O  |     \\");
            art.add("             |      |     |      |");
            art.add("             |       \\_/       |");
            art.add("             |                 |");
            art.add("             |        _        |");
            art.add("             |       / \\       |");
            art.add("             |      |   |      |");
            art.add("             |       \\_/       |");
            art.add("            /|                 |\\");
            art.add("           / |                 | \\");
            art.add("          /  |                 |  \\");
            art.add("         /   |                 |   \\");
            art.add("        /    |_________________|    \\");
            art.add("       /                             \\");
            art.add("      /                               \\");
            art.add("     /                                 \\");
            art.add("    /                                   \\");
            art.add("   /_____________________________________\\");
        } else {
            art.add("   /_____________________________________\\");
            art.add("    \\                                   /");
            art.add("     \\                                 /");
            art.add("      \\                               /");
            art.add("       \\                             /");
            art.add("        \\    |_________________|    /");
            art.add("         \\   |                 |   /");
            art.add("          \\  |                 |  /");
            art.add("           \\ |                 | /");
            art.add("            \\|                 |/");
            art.add("             |                 |");
            art.add("             |       /\\_       |");
            art.add("             |      |   |      |");
            art.add("             |       \\ /       |");
            art.add("             |        ‾        |");
            art.add("             |                 |");
            art.add("             |       /\\        |");
            art.add("             |      |  |       |");
            art.add("             |       \\/        |");
            art.add("              \\               /");
            art.add("               \\             /");
            art.add("                \\           /");
            art.add("                 \\         /");
            art.add("                  \\       /");
            art.add("                   \\     /");
            art.add("                    \\   /");
            art.add("                     \\_/");
        }
        return art;
    }

    private static List<String> getPsyduckArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                       ______");
            art.add("                      /      \\");
            art.add("                     /        \\");
            art.add("                    /          \\");
            art.add("                   /            \\");
            art.add("                  /              \\");
            art.add("                 /                \\");
            art.add("                /                  \\");
            art.add("               |                    |");
            art.add("               |    O    _    O    |");
            art.add("               |        / \\        |");
            art.add("               |       |   |       |");
            art.add("               |        \\_/        |");
            art.add("               |                    |");
            art.add("               |         _          |");
            art.add("               |        / \\         |");
            art.add("               |       |   |        |");
            art.add("               |        \\_/         |");
            art.add("               |                    |");
            art.add("              /|                    |\\");
            art.add("             / |                    | \\");
            art.add("            /  |                    |  \\");
            art.add("           /   |                    |   \\");
            art.add("          /    |____________________|    \\");
            art.add("         /                                \\");
            art.add("        /                                  \\");
            art.add("       /                                    \\");
            art.add("      /                                      \\");
            art.add("     /________________________________________\\");
        } else {
            art.add("     /________________________________________\\");
            art.add("      \\                                      /");
            art.add("       \\                                    /");
            art.add("        \\                                  /");
            art.add("         \\                                /");
            art.add("          \\    |____________________|    /");
            art.add("           \\   |                    |   /");
            art.add("            \\  |                    |  /");
            art.add("             \\ |                    | /");
            art.add("              \\|                    |/");
            art.add("               |                    |");
            art.add("               |         /\\_        |");
            art.add("               |        |   |       |");
            art.add("               |         \\ /        |");
            art.add("               |          ‾         |");
            art.add("               |                    |");
            art.add("               |         /\\         |");
            art.add("               |        |  |        |");
            art.add("               |         \\/         |");
            art.add("               |                    |");
            art.add("               |    O    ‾    O    |");
            art.add("               |                    |");
            art.add("                \\                  /");
            art.add("                 \\                /");
            art.add("                  \\              /");
            art.add("                   \\            /");
            art.add("                    \\          /");
            art.add("                     \\________/");
        }
        return art;
    }

    private static List<String> getMachopArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                       ____");
            art.add("                      /    \\");
            art.add("                     /      \\");
            art.add("                    /        \\");
            art.add("                   /          \\");
            art.add("                  /            \\");
            art.add("                 /              \\");
            art.add("                /                \\");
            art.add("               |                  |");
            art.add("               |      O    O      |");
            art.add("               |                  |");
            art.add("               |       ____       |");
            art.add("               |      /    \\      |");
            art.add("               |     |      |     |");
            art.add("               |      \\____/      |");
            art.add("               |                  |");
            art.add("               |      ______      |");
            art.add("              /|     /      \\     |\\");
            art.add("             / |    |        |    | \\");
            art.add("            /  |    |        |    |  \\");
            art.add("           /   |    |        |    |   \\");
            art.add("          /    |    |________|    |    \\");
            art.add("         /      |                  |      \\");
            art.add("        /       |                  |       \\");
            art.add("       /        |                  |        \\");
            art.add("      /         |                  |         \\");
            art.add("     /__________|                  |__________\\");
        } else {
            art.add("     /__________|                  |__________\\");
            art.add("      \\         |                  |         /");
            art.add("       \\        |                  |        /");
            art.add("        \\       |                  |       /");
            art.add("         \\      |                  |      /");
            art.add("          \\    |    |________|    |    /");
            art.add("           \\   |    |        |    |   /");
            art.add("            \\  |    |        |    |  /");
            art.add("             \\ |    |        |    | /");
            art.add("              \\|     \\______/     |/");
            art.add("               |                  |");
            art.add("               |      /____\\      |");
            art.add("               |     |      |     |");
            art.add("               |      \\____/      |");
            art.add("               |                  |");
            art.add("               |                  |");
            art.add("               |      O    O      |");
            art.add("               |                  |");
            art.add("                \\                /");
            art.add("                 \\              /");
            art.add("                  \\            /");
            art.add("                   \\          /");
            art.add("                    \\        /");
            art.add("                     \\      /");
            art.add("                      \\____/");
        }
        return art;
    }

    private static List<String> getGengarArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                       ______");
            art.add("                      /      \\");
            art.add("                     /        \\");
            art.add("                    /          \\");
            art.add("                   /            \\");
            art.add("                  /              \\");
            art.add("                 /                \\");
            art.add("                /                  \\");
            art.add("               |                    |");
            art.add("               |      O      O      |");
            art.add("               |                    |");
            art.add("               |       ______       |");
            art.add("               |      /      \\      |");
            art.add("               |     |        |     |");
            art.add("               |      \\______/      |");
            art.add("               |                    |");
            art.add("               |                    |");
            art.add("              /|                    |\\");
            art.add("             / |                    | \\");
            art.add("            /  |                    |  \\");
            art.add("           /   |                    |   \\");
            art.add("          /    |____________________|    \\");
            art.add("         /                                \\");
            art.add("        /                                  \\");
            art.add("       /                                    \\");
            art.add("      /                                      \\");
            art.add("     /________________________________________\\");
        } else {
            art.add("     /________________________________________\\");
            art.add("      \\                                      /");
            art.add("       \\                                    /");
            art.add("        \\                                  /");
            art.add("         \\                                /");
            art.add("          \\    |____________________|    /");
            art.add("           \\   |                    |   /");
            art.add("            \\  |                    |  /");
            art.add("             \\ |                    | /");
            art.add("              \\|                    |/");
            art.add("               |                    |");
            art.add("               |                    |");
            art.add("               |       /______\\     |");
            art.add("               |      |        |    |");
            art.add("               |       \\______/     |");
            art.add("               |                    |");
            art.add("               |                    |");
            art.add("               |      O      O      |");
            art.add("               |                    |");
            art.add("                \\                  /");
            art.add("                 \\                /");
            art.add("                  \\              /");
            art.add("                   \\            /");
            art.add("                    \\          /");
            art.add("                     \\________/");
        }
        return art;
    }

    private static List<String> getOnixArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                                    ___");
            art.add("                                   /   \\");
            art.add("                                  /     \\");
            art.add("                                 /       \\");
            art.add("                                /         \\");
            art.add("                               /           \\");
            art.add("                              /             \\");
            art.add("                             /               \\");
            art.add("                            /                 \\");
            art.add("                           /                   \\");
            art.add("                          /                     \\");
            art.add("                         /                       \\");
            art.add("                        /                         \\");
            art.add("                       /                           \\");
            art.add("                      /                             \\");
            art.add("                     /                               \\");
            art.add("                    /                                 \\");
            art.add("                   /                                   \\");
            art.add("                  /                                     \\");
            art.add("                 /                                       \\");
            art.add("                /                                         \\");
            art.add("               /                                           \\");
            art.add("              /                                             \\");
            art.add("             /                                               \\");
            art.add("            /                                                 \\");
            art.add("           /                                                   \\");
            art.add("          /                                                     \\");
            art.add("         /                                                       \\");
            art.add("        /_________________________________________________________\\");
        } else {
            art.add("        /_________________________________________________________\\");
            art.add("          \\                                                     /");
            art.add("           \\                                                   /");
            art.add("            \\                                                 /");
            art.add("             \\                                               /");
            art.add("              \\                                             /");
            art.add("               \\                                           /");
            art.add("                \\                                         /");
            art.add("                 \\                                       /");
            art.add("                  \\                                     /");
            art.add("                   \\                                   /");
            art.add("                    \\                                 /");
            art.add("                     \\                               /");
            art.add("                      \\                             /");
            art.add("                       \\                           /");
            art.add("                        \\                         /");
            art.add("                         \\                       /");
            art.add("                          \\                     /");
            art.add("                           \\                   /");
            art.add("                            \\                 /");
            art.add("                             \\               /");
            art.add("                              \\             /");
            art.add("                               \\           /");
            art.add("                                \\         /");
            art.add("                                 \\       /");
            art.add("                                  \\     /");
            art.add("                                   \\   /");
            art.add("                                    \\_/");
        }
        return art;
    }

    private static List<String> getDragoniteArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                               ______");
            art.add("                              /      \\");
            art.add("                             /        \\");
            art.add("                            /          \\");
            art.add("                           /            \\");
            art.add("                          /              \\");
            art.add("                         /                \\");
            art.add("                        /                  \\");
            art.add("                       /                    \\");
            art.add("                      /                      \\");
            art.add("                     /                        \\");
            art.add("                    /                          \\");
            art.add("                   /                            \\");
            art.add("                  /                              \\");
            art.add("                 /                                \\");
            art.add("                /                                  \\");
            art.add("               /                                    \\");
            art.add("              /                                      \\");
            art.add("             /                                        \\");
            art.add("            /                                          \\");
            art.add("           /                                            \\");
            art.add("          /                                              \\");
            art.add("         /                                                \\");
            art.add("        /                                                  \\");
            art.add("       /                                                    \\");
            art.add("      /                                                      \\");
            art.add("     /                                                        \\");
            art.add("    /                                                          \\");
            art.add("   /                                                            \\");
            art.add("  /                                                              \\");
            art.add(" /________________________________________________________________\\");
        } else {
            art.add(" /________________________________________________________________\\");
            art.add("  \\                                                              /");
            art.add("   \\                                                            /");
            art.add("    \\                                                          /");
            art.add("     \\                                                        /");
            art.add("      \\                                                      /");
            art.add("       \\                                                    /");
            art.add("        \\                                                  /");
            art.add("         \\                                                /");
            art.add("          \\                                              /");
            art.add("           \\                                            /");
            art.add("            \\                                          /");
            art.add("             \\                                        /");
            art.add("              \\                                      /");
            art.add("               \\                                    /");
            art.add("                \\                                  /");
            art.add("                 \\                                /");
            art.add("                  \\                              /");
            art.add("                   \\                            /");
            art.add("                    \\                          /");
            art.add("                     \\                        /");
            art.add("                      \\                      /");
            art.add("                       \\                    /");
            art.add("                        \\                  /");
            art.add("                         \\                /");
            art.add("                          \\              /");
            art.add("                           \\            /");
            art.add("                            \\          /");
            art.add("                             \\        /");
            art.add("                              \\      /");
            art.add("                               \\____/");
        }
        return art;
    }

    private static List<String> getEeveeArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                      _______");
            art.add("                     /       \\");
            art.add("                    /         \\");
            art.add("                   /           \\");
            art.add("                  /             \\");
            art.add("                 /               \\");
            art.add("                /                 \\");
            art.add("               /                   \\");
            art.add("              /                     \\");
            art.add("             |                       |");
            art.add("             |      O         O      |");
            art.add("             |                       |");
            art.add("             |           _           |");
            art.add("             |          / \\          |");
            art.add("             |         |   |         |");
            art.add("             |          \\_/          |");
            art.add("             |                       |");
            art.add("             |                       |");
            art.add("            /|                       |\\");
            art.add("           / |                       | \\");
            art.add("          /  |                       |  \\");
            art.add("         /   |                       |   \\");
            art.add("        /    |_______________________|    \\");
            art.add("       /                               \\");
            art.add("      /                                 \\");
            art.add("     /___________________________________\\");
        } else {
            art.add("     /___________________________________\\");
            art.add("      \\                                 /");
            art.add("       \\                               /");
            art.add("        \\    |_______________________|    /");
            art.add("         \\   |                       |   /");
            art.add("          \\  |                       |  /");
            art.add("           \\ |                       | /");
            art.add("            \\|                       |/");
            art.add("             |                       |");
            art.add("             |                       |");
            art.add("             |         /\\_           |");
            art.add("             |        |   |          |");
            art.add("             |         \\_/           |");
            art.add("             |          ‾            |");
            art.add("             |                       |");
            art.add("             |                       |");
            art.add("             |      O         O      |");
            art.add("             |                       |");
            art.add("              \\                     /");
            art.add("               \\                   /");
            art.add("                \\                 /");
            art.add("                 \\               /");
            art.add("                  \\             /");
            art.add("                   \\           /");
            art.add("                    \\_______/");
        }
        return art;
    }

    private static List<String> getPorygonArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                    ________");
            art.add("                   /        \\");
            art.add("                  /          \\");
            art.add("                 /            \\");
            art.add("                /              \\");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /    \\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    ________    |");
            art.add("               |   /        \\   |");
            art.add("               |  |          |  |");
            art.add("               |   \\________/   |");
            art.add("               |                |");
            art.add("              /|                |\\");
            art.add("             / |                | \\");
            art.add("            /  |                |  \\");
            art.add("           /   |________________|   \\");
            art.add("          /                          \\");
            art.add("         /                            \\");
            art.add("        /                              \\");
            art.add("       /________________________________\\");
        } else {
            art.add("       /________________________________\\");
            art.add("        \\                              /");
            art.add("         \\                            /");
            art.add("          \\                          /");
            art.add("           \\   |________________|   /");
            art.add("            \\  |                |  /");
            art.add("             \\ |                | /");
            art.add("              \\|                |/");
            art.add("               |                |");
            art.add("               |    ________    |");
            art.add("               |   /        \\   |");
            art.add("               |  |          |  |");
            art.add("               |   \\________/   |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /____\\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("                \\              /");
            art.add("                 \\            /");
            art.add("                  \\          /");
            art.add("                   \\________/");
        }
        return art;
    }

    private static List<String> getTyranitarArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                           ___");
            art.add("                          /   \\");
            art.add("                         /     \\");
            art.add("                        /       \\");
            art.add("                       /         \\");
            art.add("                      /           \\");
            art.add("                     /             \\");
            art.add("                    /               \\");
            art.add("                   /                 \\");
            art.add("                  /        _        \\");
            art.add("                 /        / \\        \\");
            art.add("                /        /   \\        \\");
            art.add("               /        |     |        \\");
            art.add("              |         |  O  |         |");
            art.add("              |         |     |         |");
            art.add("              |          \\   /          |");
            art.add("              |           \\ /           |");
            art.add("              |                         |");
            art.add("              |    _________________    |");
            art.add("              |   /                 \\   |");
            art.add("              |  |                   |  |");
            art.add("              |  |                   |  |");
            art.add("              |   \\_________________/   |");
            art.add("              |                         |");
            art.add("             /|                         |\\");
            art.add("            / |                         | \\");
            art.add("           /  |                         |  \\");
            art.add("          /   |_________________________|   \\");
            art.add("         /                                   \\");
            art.add("        /                                     \\");
            art.add("       /                                       \\");
            art.add("      /                                         \\");
            art.add("     /___________________________________________\\");
        } else {
            art.add("     /___________________________________________\\");
            art.add("      \\                                         /");
            art.add("       \\                                       /");
            art.add("        \\                                     /");
            art.add("         \\                                   /");
            art.add("          \\   |_________________________|   /");
            art.add("           \\  |                         |  /");
            art.add("            \\ |                         | /");
            art.add("             \\|                         |/");
            art.add("              |                         |");
            art.add("              |   /_________________\\   |");
            art.add("              |  |                   |  |");
            art.add("              |  |                   |  |");
            art.add("              |   \\_________________/   |");
            art.add("              |                         |");
            art.add("              |           / \\           |");
            art.add("              |          /   \\          |");
            art.add("              |         |     |         |");
            art.add("              |         |  O  |         |");
            art.add("               \\        |     |        /");
            art.add("                \\        \\   /        /");
            art.add("                 \\        \\ /        /");
            art.add("                  \\                 /");
            art.add("                   \\               /");
            art.add("                    \\             /");
            art.add("                     \\           /");
            art.add("                      \\         /");
            art.add("                       \\_______/");
        }
        return art;
    }

    private static List<String> getMetagrossArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                    ________");
            art.add("                   /        \\");
            art.add("                  /          \\");
            art.add("                 /            \\");
            art.add("                /              \\");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /    \\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    ________    |");
            art.add("               |   /        \\   |");
            art.add("               |  |          |  |");
            art.add("               |  |          |  |");
            art.add("               |   \\        /   |");
            art.add("               |    \\______/    |");
            art.add("               |                |");
            art.add("              /|                |\\");
            art.add("             / |                | \\");
            art.add("            /  |                |  \\");
            art.add("           /   |________________|   \\");
            art.add("          /                          \\");
            art.add("         /                            \\");
            art.add("        /                              \\");
            art.add("       /________________________________\\");
        } else {
            art.add("       /________________________________\\");
            art.add("        \\                              /");
            art.add("         \\                            /");
            art.add("          \\                          /");
            art.add("           \\   |________________|   /");
            art.add("            \\  |                |  /");
            art.add("             \\ |                | /");
            art.add("              \\|                |/");
            art.add("               |                |");
            art.add("               |    ________    |");
            art.add("               |   /        \\   |");
            art.add("               |  |          |  |");
            art.add("               |  |          |  |");
            art.add("               |   \\        /   |");
            art.add("               |    \\______/    |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /____\\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("                \\              /");
            art.add("                 \\            /");
            art.add("                  \\          /");
            art.add("                   \\________/");
        }
        return art;
    }

    private static List<String> getGenericPokemonArt(boolean isPlayer) {
        List<String> art = new ArrayList<>();
        if (isPlayer) {
            art.add("                    ________");
            art.add("                   /        \\");
            art.add("                  /          \\");
            art.add("                 /            \\");
            art.add("                /              \\");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /    \\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("              /|                |\\");
            art.add("             / |                | \\");
            art.add("            /  |                |  \\");
            art.add("           /   |________________|   \\");
            art.add("          /                          \\");
            art.add("         /                            \\");
            art.add("        /                              \\");
            art.add("       /________________________________\\");
        } else {
            art.add("       /________________________________\\");
            art.add("        \\                              /");
            art.add("         \\                            /");
            art.add("          \\                          /");
            art.add("           \\   |________________|   /");
            art.add("            \\  |                |  /");
            art.add("             \\ |                | /");
            art.add("              \\|                |/");
            art.add("               |                |");
            art.add("               |      ____      |");
            art.add("               |     /____\\     |");
            art.add("               |    |      |    |");
            art.add("               |     \\____/     |");
            art.add("               |                |");
            art.add("               |    O      O    |");
            art.add("               |                |");
            art.add("                \\              /");
            art.add("                 \\            /");
            art.add("                  \\          /");
            art.add("                   \\________/");
        }
        return art;
    }

    public static void printPokemonBattleStatus(Pokemon pokemon) {
        System.out.println();
        System.out.println("  ╔═══════════════════════════════════╗");
        System.out.println("  ║  " + padRight(pokemon.getName() + " (Lv." + pokemon.getLevel() + ")", 28) + "║");
        System.out.println("  ╠═══════════════════════════════════╣");
        System.out.println("  ║  属性: " + padRight(pokemon.getType(), 24) + "║");
        System.out.println("  ║                                   ║");
        
        String hpBar = createColorHpBar(pokemon.getCurrentHp(), pokemon.getMaxHp());
        System.out.println("  ║  HP: " + padRight(hpBar + " " + pokemon.getCurrentHp() + "/" + pokemon.getMaxHp(), 24) + "║");
        
        if (pokemon.getPrimaryStatus() != StatusEffect.NONE) {
            System.out.println("  ║  状态: " + padRight(pokemon.getPrimaryStatus().getChineseName(), 24) + "║");
        }
        
        System.out.println("  ╚═══════════════════════════════════╝");
        System.out.println();
    }

    private static String padRight(String s, int length) {
        if (s == null) s = "";
        while (s.length() < length) {
            s += " ";
        }
        return s;
    }

    public static void waitForEnter() {
        System.out.print("\n按回车键继续...");
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // 忽略异常
        }
    }

    public static void printPokemonArt(String pokemonName) {
        List<String> art = getPokemonArt(pokemonName, false);
        
        System.out.println();
        for (String line : art) {
            System.out.println(line);
        }
        System.out.println();
    }

    public static void printTrainerInfo(Trainer trainer) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                      训练师信息                            ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║  名称: " + padRight(trainer.getName(), 44) + "║");
        System.out.println("  ║  称号: " + padRight(trainer.getTitle(), 44) + "║");
        System.out.println("  ║  宝可梦数量: " + padRight(String.valueOf(trainer.getTeam().size()), 40) + "║");
        
        String difficultyStr = "未知";
        switch (trainer.getDifficulty()) {
            case 1: difficultyStr = "简单"; break;
            case 2: difficultyStr = "普通"; break;
            case 3: difficultyStr = "困难"; break;
            case 4: difficultyStr = "专家"; break;
        }
        System.out.println("  ║  难度: " + padRight(difficultyStr, 44) + "║");
        
        String aiTypeStr = trainer.getAiType();
        if (aiTypeStr != null) {
            switch (aiTypeStr) {
                case "random": aiTypeStr = "随机"; break;
                case "aggressive": aiTypeStr = "激进"; break;
                case "defensive": aiTypeStr = "防御"; break;
                case "smart": aiTypeStr = "智能"; break;
                case "expert": aiTypeStr = "专家"; break;
            }
        }
        System.out.println("  ║  策略: " + padRight(aiTypeStr != null ? aiTypeStr : "未知", 44) + "║");
        
        System.out.println("  ║                                                          ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║                      队伍成员                            ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        
        for (int i = 0; i < trainer.getTeam().size(); i++) {
            Pokemon pokemon = trainer.getTeam().get(i);
            String info = (i + 1) + ". " + pokemon.getName() + " (Lv." + pokemon.getLevel() + ") - " + pokemon.getType();
            System.out.println("  ║  " + padRight(info, 54) + "║");
        }
        
        System.out.println("  ╚══════════════════════════════════════════════════════════╝");
        System.out.println();
    }

    public static void printPokemonStats(Pokemon pokemon) {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════════════════╗");
        System.out.println("  ║                    宝可梦详细信息                          ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║                                                          ║");
        System.out.println("  ║  名称: " + padRight(pokemon.getName(), 48) + "║");
        System.out.println("  ║  等级: " + padRight(String.valueOf(pokemon.getLevel()), 48) + "║");
        System.out.println("  ║  属性: " + padRight(pokemon.getType().toString(), 48) + "║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║                      基础属性                            ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║  HP:     " + padRight(pokemon.getMaxHp() + " (" + pokemon.getCurrentHp() + ")", 44) + "║");
        System.out.println("  ║  攻击:   " + padRight(String.valueOf(pokemon.getAttack()), 48) + "║");
        System.out.println("  ║  防御:   " + padRight(String.valueOf(pokemon.getDefense()), 48) + "║");
        System.out.println("  ║  特攻:   " + padRight(String.valueOf(pokemon.getSpecialAttack()), 48) + "║");
        System.out.println("  ║  特防:   " + padRight(String.valueOf(pokemon.getSpecialDefense()), 48) + "║");
        System.out.println("  ║  速度:   " + padRight(String.valueOf(pokemon.getSpeed()), 48) + "║");
        System.out.println("  ║                                                          ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        System.out.println("  ║                        技能                              ║");
        System.out.println("  ╠══════════════════════════════════════════════════════════╣");
        
        for (int i = 0; i < pokemon.getMoves().size(); i++) {
            Move move = pokemon.getMoves().get(i);
            String moveInfo = (i + 1) + ". " + move.getName() + " (" + move.getType() + ") - 威力:" + move.getPower() + " 命中:" + move.getAccuracy() + "%";
            System.out.println("  ║  " + padRight(moveInfo, 54) + "║");
        }
        
        System.out.println("  ╚══════════════════════════════════════════════════════════╝");
        System.out.println();
    }
}
