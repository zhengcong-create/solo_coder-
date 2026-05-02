package com.pokemon.ui;

import com.pokemon.model.*;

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
        System.out.println("██████╗  ██████╗ ██╗  ██╗███████╗███╗   ███╗ ██████╗ ███╗   ██╗");
        System.out.println("██╔══██╗██╔═══██╗██║ ██╔╝██╔════╝████╗ ████║██╔═══██╗████╗  ██║");
        System.out.println("██████╔╝██║   ██║█████╔╝ █████╗  ██╔████╔██║██║   ██║██╔██╗ ██║");
        System.out.println("██╔═══╝ ██║   ██║██╔═██╗ ██╔══╝  ██║╚██╔╝██║██║   ██║██║╚██╗██║");
        System.out.println("██║     ╚██████╔╝██║  ██╗███████╗██║ ╚═╝ ██║╚██████╔╝██║ ╚████║");
        System.out.println("╚═╝      ╚═════╝ ╚═╝  ╚═╝╚══════╝╚═╝     ╚═╝ ╚═════╝ ╚═╝  ╚═══╝");
        System.out.println();
        System.out.println("                    终端版宝可梦战斗游戏");
        System.out.println("                    ======================");
        System.out.println();
    }

    public static void printMainMenu(Player player, Difficulty difficulty) {
        System.out.println();
        System.out.println("╔════════════════════════════════════════════╗");
        System.out.println("║              主菜单                          ║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  训练师: " + padRight(player.getName(), 30) + "║");
        System.out.println("║  金币: " + padRight(String.valueOf(player.getMoney()), 32) + "║");
        System.out.println("║  连胜: " + padRight(String.valueOf(player.getWinStreak()) + " 场", 32) + "║");
        System.out.println("║  难度: " + padRight(difficulty.getName(), 32) + "║");
        System.out.println("╠════════════════════════════════════════════╣");
        System.out.println("║  1. 野生宝可梦战斗                          ║");
        System.out.println("║  2. 训练师对战                              ║");
        System.out.println("║  3. 查看队伍                                ║");
        System.out.println("║  4. 调整难度                                ║");
        System.out.println("║  5. 游戏说明                                ║");
        System.out.println("║  6. 退出游戏                                ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }

    public static void printPokemonArt(String pokemonName) {
        String lowerName = pokemonName.toLowerCase();
        switch (lowerName) {
            case "皮卡丘":
                printPikachuArt();
                break;
            case "小火龙":
            case "火恐龙":
            case "喷火龙":
                printCharmanderArt();
                break;
            case "杰尼龟":
            case "卡咪龟":
            case "水箭龟":
                printSquirtleArt();
                break;
            case "妙蛙种子":
            case "妙蛙草":
            case "妙蛙花":
                printBulbasaurArt();
                break;
            case "胖丁":
                printJigglypuffArt();
                break;
            case "喵喵":
                printMeowthArt();
                break;
            case "可达鸭":
                printPsyduckArt();
                break;
            case "腕力":
                printMachopArt();
                break;
            case "鬼斯":
            case "鬼斯通":
            case "耿鬼":
                printGengarArt();
                break;
            case "大岩蛇":
                printOnixArt();
                break;
            case "迷你龙":
            case "哈克龙":
            case "快龙":
                printDragoniteArt();
                break;
            case "伊布":
                printEeveeArt();
                break;
            case "多边兽":
                printPorygonArt();
                break;
            case "由基拉":
            case "沙基拉":
            case "班基拉斯":
                printTyranitarArt();
                break;
            case "铁哑铃":
            case "金属怪":
            case "巨金怪":
                printMetagrossArt();
                break;
            default:
                printGenericPokemonArt();
                break;
        }
    }

    private static void printPikachuArt() {
        System.out.println();
        System.out.println("        ⢀⣀⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("    ⢀⡴⠚⠉⠉⠛⢦⡀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("   ⡰⠁⠀⠀⠀⠀⠀⠀⠈⢆⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("  ⡜⠀⠀⠀⠀⠀⠀⠀⠀⠀⠘⡄⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println(" ⢸⠀⠀⠀⣠⠴⠲⠤⣄⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀");
        System.out.println(" ⡇⠀⠀⢸⠀⠀⠀⠀⠀⡇⠀⠀⢸⠀⠀⠀⠀⠀⠀⠀");
        System.out.println(" ⡇⠀⠀⢸⣀⣀⣀⣀⣀⡇⠀⠀⢸⠀⠀⠀⠀⠀⠀⠀");
        System.out.println(" ⢸⠀⠀⠀⠉⠉⠉⠉⠉⠀⠀⠀⡇⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("  ⢇⠀⠀⣀⠤⠖⠒⠒⠢⢄⣀⠜⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("   ⠘⢶⣏⣀⣀⣀⣀⣀⣸⡶⠋⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("      ⠉⠛⠛⠛⠛⠛⠋⠁⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println();
    }

    private static void printCharmanderArt() {
        System.out.println();
        System.out.println("        ⢀⣀⣀⣀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("      ⢀⡴⠋⠉⠉⠉⠙⢦⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("     ⡰⠁⠀⠀⠀⠀⠀⠀⠈⢇⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("    ⢰⠁⠀⠀⠀⠀⠀⠀⠀⠈⢆⠀⠀⠀⠀⠀⠀");
        System.out.println("    ⡎⠀⠀⠀⢀⣠⣤⣄⡀⠀⠈⡆⠀⠀⠀⠀⠀");
        System.out.println("   ⢸⠀⠀⢀⡾⠋⠉⠉⠙⢷⡀⠀⡇⠀⠀⠀⠀");
        System.out.println("   ⡇⠀⠀⡞⠀⠀⢀⣀⡀⠀⢳⠀⢸⠀⠀⠀⠀");
        System.out.println("   ⡇⠀⢸⠀⠀⣴⣿⣿⣿⣦⠀⡇⠀⡇⠀⠀⠀");
        System.out.println("   ⢸⠀⡏⠀⠸⣿⣿⣿⣿⣿⠇⢸⠀⡇⠀⠀⠀");
        System.out.println("    ⣧⣇⠀⠀⠉⠛⠛⠛⠛⠉⠀⣸⣰⠁⠀⠀⠀");
        System.out.println("    ⠉⠛⢷⣤⣄⣀⣀⣀⣀⣠⡴⠛⠉⠀⠀⠀⠀");
        System.out.println("          ⠉⠉⠉⠉⠉⠉⠁⠀⠀⠀⠀⠀⠀");
        System.out.println();
    }

    private static void printSquirtleArt() {
        System.out.println();
        System.out.println("          ⣀⣤⣴⣶⣶⣶⣦⣤⣀⠀⠀⠀⠀");
        System.out.println("       ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡀⠀⠀");
        System.out.println("     ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣇⠀");
        System.out.println("    ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("    ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("   ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("  ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("  ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("  ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿");
        System.out.println("   ⠻⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠟⠀");
        System.out.println("     ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋⠀⠀");
        System.out.println("        ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁⠀⠀⠀");
        System.out.println("             ⠈⠙⠛⠛⠛⠋⠁⠀⠀⠀⠀");
        System.out.println();
    }

    private static void printBulbasaurArt() {
        System.out.println();
        System.out.println("              ⢀⣀⣀⣀⣀⡀⠀⠀⠀⠀");
        System.out.println("            ⢀⣴⠟⠉⠉⠉⠉⠛⢷⣄⠀⠀⠀");
        System.out.println("          ⢀⣴⠋⠀⠀⠀⠀⠀⠀⠀⠙⢷⡀⠀");
        System.out.println("         ⣠⠟⠀⠀⣀⣤⣤⣤⣤⣀⠀⠀⠙⣆⠀");
        System.out.println("       ⢠⡟⠀⠀⣾⣿⣿⣿⣿⣿⣿⣧⠀⠀⢹⡄");
        System.out.println("      ⢀⡟⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⢻⡀");
        System.out.println("      ⡾⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⢷");
        System.out.println("    ⢀⡏⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⢹⡀");
        System.out.println("    ⢸⠀⠀⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠀⠀⡇");
        System.out.println("    ⢸⠀⠀⠀⠀⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏⠀⠀⠀⠀⡇");
        System.out.println("     ⡇⠀⠀⠀⠀⠈⠛⢿⣿⣿⣿⣿⡿⠛⠁⠀⠀⠀⠀⢸");
        System.out.println("     ⢣⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⡜");
        System.out.println("      ⠳⣄⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣠⠞");
        System.out.println("        ⠙⠳⢤⣀⣀⣀⣀⣀⣀⣀⣀⣀⣤⠾⠋");
        System.out.println();
    }

    private static void printJigglypuffArt() {
        System.out.println();
        System.out.println("          ⢀⣀⣠⣤⣤⣤⣄⣀⡀⠀⠀⠀");
        System.out.println("       ⣠⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⣤⡀⠀");
        System.out.println("    ⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡀");
        System.out.println("   ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("  ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("  ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println(" ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println(" ⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println(" ⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("  ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("  ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("   ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("     ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("       ⠙⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠋");
        System.out.println("           ⠈⠙⠛⠛⠛⠛⠛⠛⠋⠁");
        System.out.println();
    }

    private static void printMeowthArt() {
        System.out.println();
        System.out.println("            ⢀⣀⣀⡀⠀⠀⠀⠀⠀⠀⠀");
        System.out.println("          ⣠⠟⠉⠀⠀⠉⠻⣄⠀⠀⠀⠀⠀");
        System.out.println("        ⢰⠃⠀⠀⢀⣀⡀⠀⠈⢧⠀⠀⠀⠀");
        System.out.println("       ⣸⠀⠀⠀⢀⣀⣀⣀⡀⠀⢸⡀⠀⠀⠀");
        System.out.println("      ⢠⠇⠀⠀⠘⠋⠉⠉⠙⠃⠀⠸⡄⠀⠀⠀");
        System.out.println("     ⢀⡏⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⢹⡀⠀⠀");
        System.out.println("     ⡾⠀⠀⠀⣀⣠⣤⣤⣄⣀⠀⠀⠀⢷⠀⠀");
        System.out.println("    ⣼⠀⠀⢠⣿⣿⣿⣿⣿⣿⣿⡄⠀⠀⣧⠀");
        System.out.println("   ⢠⡇⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⢸⡄");
        System.out.println("   ⡾⠀⠀⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇⠀⠀⢷");
        System.out.println("  ⢰⠁⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⠀⠈⢧");
        System.out.println("  ⡎⠀⠀⠀⠈⠛⢿⣿⣿⣿⣿⡿⠛⠁⠀⠀⠀⠘⣆");
        System.out.println(" ⢠⠃⠀⠀⠀⠀⠀⠀⠈⠉⠁⠀⠀⠀⠀⠀⠀⠀⠈⢣");
        System.out.println(" ⡞⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠈⢧");
        System.out.println();
    }

    private static void printPsyduckArt() {
        System.out.println();
        System.out.println("              ⣀⣤⣴⣶⣶⣦⣤⣀⠀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡆⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println("              ⠈⠙⠛⢿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠋⠁");
        System.out.println("                   ⠈⠉⠛⠛⠛⠛⠋⠁");
        System.out.println();
    }

    private static void printMachopArt() {
        System.out.println();
        System.out.println("              ⢀⣀⣠⣤⣤⣄⣀⡀⠀⠀⠀");
        System.out.println("            ⢀⣴⡿⠛⠉⠉⠉⠛⢿⣦⡀⠀⠀");
        System.out.println("          ⢀⣾⠟⠀⠀⠀⠀⠀⠀⠀⠻⣷⡀⠀");
        System.out.println("         ⢀⡿⠁⠀⠀⣀⣠⣤⣄⣀⠀⠈⢿⡀⠀");
        System.out.println("         ⣾⠀⠀⣠⣾⣿⣿⣿⣿⣿⣷⣄⠀⣷⠀");
        System.out.println("        ⢸⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡇⠀");
        System.out.println("        ⢸⠀⠀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠀⡇⠀");
        System.out.println("        ⢸⠀⠀⢿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠀⡇⠀");
        System.out.println("         ⣇⠀⠀⠈⠛⢿⣿⣿⣿⣿⡿⠛⠁⠀⣸⠀");
        System.out.println("         ⢸⡀⠀⠀⠀⠀⠈⠉⠉⠁⠀⠀⠀⢀⡇⠀");
        System.out.println("         ⠈⣧⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⠀⣼⠁⠀");
        System.out.println("          ⠘⣧⡀⠀⠀⠀⠀⠀⠀⠀⠀⢀⣼⠃⠀");
        System.out.println("           ⠈⢷⣄⠀⠀⠀⠀⠀⠀⣠⡾⠁⠀");
        System.out.println("             ⠈⠛⢷⣤⣀⣀⣤⡾⠛⠁⠀");
        System.out.println("                 ⠈⠉⠉⠉⠁");
        System.out.println();
    }

    private static void printGengarArt() {
        System.out.println();
        System.out.println("              ⣀⣠⣤⣤⣤⣤⣄⣀⠀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println("              ⠈⠙⠛⢿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠋⠁");
        System.out.println("                   ⠈⠉⠛⠛⠛⠛⠋⠁");
        System.out.println();
    }

    private static void printOnixArt() {
        System.out.println();
        System.out.println("                    ⣀⣀⣀⣀");
        System.out.println("                  ⣰⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("                ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("              ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("             ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("            ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("            ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("           ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("          ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("          ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("          ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("          ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("           ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("            ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("              ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printDragoniteArt() {
        System.out.println();
        System.out.println("              ⢀⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("            ⢀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⡀");
        System.out.println("          ⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡀");
        System.out.println("         ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printEeveeArt() {
        System.out.println();
        System.out.println("            ⢀⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("          ⢀⣴⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣦⡀");
        System.out.println("        ⢀⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡀");
        System.out.println("       ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("      ⢀⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡀");
        System.out.println("      ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("     ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("     ⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("     ⢸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡇");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("       ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("         ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printPorygonArt() {
        System.out.println();
        System.out.println("              ⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printTyranitarArt() {
        System.out.println();
        System.out.println("              ⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printMetagrossArt() {
        System.out.println();
        System.out.println("              ⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    private static void printGenericPokemonArt() {
        System.out.println();
        System.out.println("              ⣀⣠⣤⣤⣤⣤⣄⣀⡀⠀⠀");
        System.out.println("            ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⡄⠀");
        System.out.println("          ⢠⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷⠀");
        System.out.println("         ⣰⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡄");
        System.out.println("        ⣼⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("       ⣾⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣷");
        System.out.println("      ⣸⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣧");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("      ⢹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿");
        System.out.println("       ⠹⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⠏");
        System.out.println("        ⠙⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠋");
        System.out.println("          ⠈⠛⢿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⣿⡿⠛⠁");
        System.out.println();
    }

    public static void printPokemonBattleStatus(Pokemon pokemon) {
        System.out.println("  名称: " + pokemon.getName() + " (Lv." + pokemon.getLevel() + ")");
        System.out.println("  属性: " + pokemon.getType());
        
        int currentHp = pokemon.getCurrentHp();
        int maxHp = pokemon.getMaxHp();
        String hpBar = createHpBar(currentHp, maxHp);
        System.out.println("  HP: " + hpBar + " " + currentHp + "/" + maxHp);
        
        if (pokemon.getPrimaryStatus() != StatusEffect.NONE) {
            System.out.println("  状态: " + pokemon.getPrimaryStatus().getChineseName());
        }
    }

    private static String createHpBar(int current, int max) {
        int barLength = 20;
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

    public static void printPokemonStats(Pokemon pokemon) {
        System.out.println("  ╔════════════════════════════════╗");
        System.out.println("  ║  " + padRight(pokemon.getName(), 28) + "║");
        System.out.println("  ╠════════════════════════════════╣");
        System.out.println("  ║  等级: " + padRight(String.valueOf(pokemon.getLevel()), 24) + "║");
        System.out.println("  ║  属性: " + padRight(pokemon.getType(), 24) + "║");
        System.out.println("  ╠════════════════════════════════╣");
        System.out.println("  ║  HP:     " + padRight(pokemon.getMaxHp(), 22) + "║");
        System.out.println("  ║  攻击:   " + padRight(pokemon.getAttack(), 22) + "║");
        System.out.println("  ║  防御:   " + padRight(pokemon.getDefense(), 22) + "║");
        System.out.println("  ║  特攻:   " + padRight(pokemon.getSpecialAttack(), 22) + "║");
        System.out.println("  ║  特防:   " + padRight(pokemon.getSpecialDefense(), 22) + "║");
        System.out.println("  ║  速度:   " + padRight(pokemon.getSpeed(), 22) + "║");
        System.out.println("  ╠════════════════════════════════╣");
        System.out.println("  ║  技能:                          ║");
        for (Move move : pokemon.getMoves()) {
            System.out.println("  ║    " + padRight(move.toString(), 28) + "║");
        }
        System.out.println("  ╚════════════════════════════════╝");
    }

    public static void printTrainerInfo(Trainer trainer) {
        System.out.println();
        System.out.println("  ╔════════════════════════════════════════╗");
        System.out.println("  ║           训练师信息                     ║");
        System.out.println("  ╠════════════════════════════════════════╣");
        System.out.println("  ║  称号: " + padRight(trainer.getTitle(), 30) + "║");
        System.out.println("  ║  名字: " + padRight(trainer.getName(), 30) + "║");
        System.out.println("  ║  难度: " + padRight(getDifficultyName(trainer.getDifficulty()), 30) + "║");
        System.out.println("  ║  宝可梦数量: " + padRight(String.valueOf(trainer.getTeam().size()), 26) + "║");
        System.out.println("  ║  奖金: " + padRight(String.valueOf(trainer.getMoney()) + " 金币", 28) + "║");
        System.out.println("  ╚════════════════════════════════════════╝");
    }

    private static String getDifficultyName(int difficulty) {
        switch (difficulty) {
            case 1: return "简单";
            case 2: return "普通";
            case 3: return "困难";
            case 4: return "专家";
            default: return "未知";
        }
    }

    private static String padRight(String s, int length) {
        if (s == null) s = "";
        while (s.length() < length) {
            s += " ";
        }
        return s;
    }

    private static String padRight(int num, int length) {
        return padRight(String.valueOf(num), length);
    }

    public static void waitForEnter() {
        System.out.print("\n按回车键继续...");
        try {
            scanner.nextLine();
        } catch (Exception e) {
            // 忽略异常
        }
    }
}