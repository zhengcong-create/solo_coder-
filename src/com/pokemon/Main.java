package com.pokemon;

import com.pokemon.model.*;
import com.pokemon.battle.*;
import com.pokemon.ui.*;

import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static Player player;
    private static Difficulty difficulty = Difficulty.NORMAL;

    public static void main(String[] args) {
        ConsoleUI.clearScreen();
        ConsoleUI.printTitle();
        
        System.out.println("欢迎来到宝可梦战斗游戏！");
        System.out.println("==============================");
        
        setupGame();
        mainMenu();
    }

    private static void setupGame() {
        System.out.print("\n请输入你的名字：");
        String playerName = scanner.nextLine().trim();
        if (playerName.isEmpty()) {
            playerName = "训练师";
        }
        
        player = new Player(playerName);
        
        System.out.println("\n选择你的初始宝可梦：");
        Pokemon[] starters = PokemonFactory.getStarterPokemon();
        for (int i = 0; i < starters.length; i++) {
            System.out.println((i + 1) + ". " + starters[i].getName() + " (" + starters[i].getType() + ")");
        }
        
        int choice = getValidChoice(1, starters.length);
        Pokemon chosenPokemon = starters[choice - 1];
        player.addPokemon(chosenPokemon);
        
        System.out.println("\n恭喜！你获得了 " + chosenPokemon.getName() + "！");
        ConsoleUI.waitForEnter();
    }

    private static void mainMenu() {
        boolean running = true;
        while (running) {
            ConsoleUI.clearScreen();
            ConsoleUI.printMainMenu(player, difficulty);
            
            System.out.print("\n请选择：");
            int choice = getValidChoice(1, 6);
            
            switch (choice) {
                case 1:
                    startWildBattle();
                    break;
                case 2:
                    startTrainerBattle();
                    break;
                case 3:
                    viewPokemonTeam();
                    break;
                case 4:
                    changeDifficulty();
                    break;
                case 5:
                    viewInstructions();
                    break;
                case 6:
                    running = false;
                    System.out.println("\n感谢游玩！再见！");
                    break;
            }
        }
        scanner.close();
    }

    private static void startWildBattle() {
        ConsoleUI.clearScreen();
        System.out.println("野生宝可梦出现了！");
        
        Pokemon wildPokemon = PokemonFactory.generateWildPokemon(player.getTeam(), difficulty);
        ConsoleUI.printPokemonArt(wildPokemon.getName());
        
        System.out.println("\n野生的 " + wildPokemon.getName() + " 出现了！");
        ConsoleUI.waitForEnter();
        
        Battle battle = new Battle(player.getTeam().get(0), wildPokemon, player, null, difficulty);
        battle.startWildBattle();
        
        player.healAllPokemon();
        ConsoleUI.waitForEnter();
    }

    private static void startTrainerBattle() {
        ConsoleUI.clearScreen();
        System.out.println("训练师对战！");
        
        Trainer opponent = TrainerFactory.generateTrainer(player.getTeam(), difficulty);
        ConsoleUI.printTrainerInfo(opponent);
        
        System.out.println("\n训练师 " + opponent.getName() + " 向你发起挑战！");
        ConsoleUI.waitForEnter();
        
        Battle battle = new Battle(player.getTeam().get(0), opponent.getTeam().get(0), player, opponent, difficulty);
        battle.startTrainerBattle();
        
        player.healAllPokemon();
        ConsoleUI.waitForEnter();
    }

    private static void viewPokemonTeam() {
        ConsoleUI.clearScreen();
        System.out.println("你的宝可梦队伍：");
        System.out.println("==============================");
        
        for (int i = 0; i < player.getTeam().size(); i++) {
            Pokemon pokemon = player.getTeam().get(i);
            System.out.println("\n位置 " + (i + 1) + ":");
            ConsoleUI.printPokemonStats(pokemon);
        }
        
        if (player.getTeam().isEmpty()) {
            System.out.println("你还没有宝可梦！");
        }
        
        ConsoleUI.waitForEnter();
    }

    private static void changeDifficulty() {
        ConsoleUI.clearScreen();
        System.out.println("选择难度：");
        System.out.println("==============================");
        System.out.println("1. 简单 - 敌人较弱，经验更多");
        System.out.println("2. 普通 - 平衡难度");
        System.out.println("3. 困难 - 敌人较强，经验更少");
        System.out.println("4. 专家 - 极具挑战性");
        
        System.out.print("\n当前难度：" + difficulty.getName());
        System.out.print("\n请选择新难度：");
        
        int choice = getValidChoice(1, 4);
        switch (choice) {
            case 1:
                difficulty = Difficulty.EASY;
                break;
            case 2:
                difficulty = Difficulty.NORMAL;
                break;
            case 3:
                difficulty = Difficulty.HARD;
                break;
            case 4:
                difficulty = Difficulty.EXPERT;
                break;
        }
        
        System.out.println("\n难度已更改为：" + difficulty.getName());
        ConsoleUI.waitForEnter();
    }

    private static void viewInstructions() {
        ConsoleUI.clearScreen();
        System.out.println("游戏说明：");
        System.out.println("==============================");
        System.out.println("1. 回合制战斗：你和敌人轮流行动");
        System.out.println("2. 属性克制：不同属性有不同的克制关系");
        System.out.println("   - 火克草，草克水，水克火");
        System.out.println("   - 电克水，超能力克格斗，等等");
        System.out.println("3. 捕捉宝可梦：在野外战斗中可以尝试捕捉");
        System.out.println("4. 升级：战斗胜利获得经验值，升级提升能力");
        System.out.println("5. 难度：可以调整游戏难度");
        System.out.println("\n操作提示：");
        System.out.println("1. 战斗中选择：攻击、技能、道具、逃跑");
        System.out.println("2. 使用技能会消耗PP值");
        System.out.println("3. 宝可梦HP归0时无法战斗");
        
        ConsoleUI.waitForEnter();
    }

    private static int getValidChoice(int min, int max) {
        while (true) {
            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                if (choice >= min && choice <= max) {
                    return choice;
                }
                System.out.print("无效选择，请输入 " + min + "-" + max + " 之间的数字：");
            } catch (NumberFormatException e) {
                System.out.print("请输入有效数字：");
            }
        }
    }
}