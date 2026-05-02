package com.pokemon.battle;

import com.pokemon.model.*;
import com.pokemon.ui.*;

import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Battle {
    private Pokemon playerPokemon;
    private Pokemon enemyPokemon;
    private Player player;
    private Trainer opponent;
    private Difficulty difficulty;
    private Random random;
    private Scanner scanner;
    private boolean isWildBattle;
    private int turnCount;
    private List<Pokemon> playerTeam;
    private List<Pokemon> enemyTeam;
    private int currentPlayerIndex;
    private int currentEnemyIndex;

    public Battle(Pokemon playerPokemon, Pokemon enemyPokemon, Player player, 
                  Trainer opponent, Difficulty difficulty) {
        this.playerPokemon = playerPokemon;
        this.enemyPokemon = enemyPokemon;
        this.player = player;
        this.opponent = opponent;
        this.difficulty = difficulty;
        this.random = new Random();
        this.scanner = new Scanner(System.in);
        this.isWildBattle = (opponent == null);
        this.turnCount = 0;
        
        if (player != null) {
            this.playerTeam = player.getTeam();
            this.currentPlayerIndex = playerTeam.indexOf(playerPokemon);
        }
        
        if (opponent != null) {
            this.enemyTeam = opponent.getTeam();
            this.currentEnemyIndex = enemyTeam.indexOf(enemyPokemon);
        }
    }

    public void startWildBattle() {
        ConsoleUI.clearScreen();
        System.out.println("===== 野生宝可梦战斗 =====");
        System.out.println("\n野生的 " + enemyPokemon.getName() + " 出现了！");
        ConsoleUI.waitForEnter();

        while (!isBattleOver()) {
            turnCount++;
            ConsoleUI.clearScreen();
            printBattleStatus();
            
            if (!playerPokemon.canAttack()) {
                processStatusEffects(playerPokemon);
                if (playerPokemon.isFainted()) {
                    if (!handlePlayerPokemonFaint()) {
                        break;
                    }
                }
                continue;
            }

            int choice = showBattleMenu();
            
            switch (choice) {
                case 1:
                    handlePlayerMove();
                    break;
                case 2:
                    if (tryCapture()) {
                        return;
                    }
                    break;
                case 3:
                    if (tryEscape()) {
                        return;
                    }
                    break;
            }

            if (!enemyPokemon.isFainted() && !isBattleOver()) {
                enemyTurn();
            }

            processStatusEffects(playerPokemon);
            processStatusEffects(enemyPokemon);

            if (playerPokemon.isFainted()) {
                if (!handlePlayerPokemonFaint()) {
                    break;
                }
            }
            
            if (enemyPokemon.isFainted()) {
                handleWildVictory();
                return;
            }
            
            ConsoleUI.waitForEnter();
        }
    }

    public void startTrainerBattle() {
        ConsoleUI.clearScreen();
        System.out.println("===== 训练师对战 =====");
        System.out.println("\n训练师 " + opponent.getName() + " 向你发起挑战！");
        ConsoleUI.waitForEnter();

        while (!isBattleOver()) {
            turnCount++;
            ConsoleUI.clearScreen();
            printBattleStatus();
            
            if (!playerPokemon.canAttack()) {
                processStatusEffects(playerPokemon);
                if (playerPokemon.isFainted()) {
                    if (!handlePlayerPokemonFaint()) {
                        break;
                    }
                }
                ConsoleUI.waitForEnter();
                continue;
            }

            int choice = showTrainerBattleMenu();
            
            if (choice == 1) {
                handlePlayerMove();
            } else if (choice == 2) {
                if (switchPokemon()) {
                    // 切换宝可梦后，敌人可以行动
                    if (!enemyPokemon.isFainted()) {
                        enemyTurn();
                    }
                }
            }

            if (!enemyPokemon.isFainted() && !isBattleOver()) {
                if (!playerPokemon.isFainted() || handlePlayerPokemonFaint()) {
                    enemyTurn();
                }
            }

            processStatusEffects(playerPokemon);
            processStatusEffects(enemyPokemon);

            if (playerPokemon.isFainted()) {
                if (!handlePlayerPokemonFaint()) {
                    break;
                }
            }
            
            if (enemyPokemon.isFainted()) {
                if (!handleEnemyPokemonFaint()) {
                    handleTrainerVictory();
                    return;
                }
            }
            
            ConsoleUI.waitForEnter();
        }
    }

    private void printBattleStatus() {
        System.out.println("回合 " + turnCount);
        System.out.println("==============================");
        
        if (isWildBattle) {
            System.out.println("\n野生宝可梦:");
        } else {
            System.out.println("\n" + opponent.getName() + " 的宝可梦:");
        }
        ConsoleUI.printPokemonBattleStatus(enemyPokemon);
        
        System.out.println("\n------------------------------");
        
        System.out.println("\n你的宝可梦:");
        ConsoleUI.printPokemonBattleStatus(playerPokemon);
        
        System.out.println("\n==============================");
    }

    private int showBattleMenu() {
        System.out.println("\n选择行动：");
        System.out.println("1. 战斗");
        System.out.println("2. 捕捉");
        System.out.println("3. 逃跑");
        System.out.print("请选择：");
        
        return getValidChoice(1, 3);
    }

    private int showTrainerBattleMenu() {
        System.out.println("\n选择行动：");
        System.out.println("1. 战斗");
        System.out.println("2. 换人");
        System.out.print("请选择：");
        
        return getValidChoice(1, 2);
    }

    private void handlePlayerMove() {
        List<Move> moves = playerPokemon.getMoves();
        
        System.out.println("\n选择技能：");
        for (int i = 0; i < moves.size(); i++) {
            Move move = moves.get(i);
            System.out.println((i + 1) + ". " + move);
        }
        System.out.print("请选择：");
        
        int choice = getValidChoice(1, moves.size());
        Move selectedMove = moves.get(choice - 1);
        
        if (selectedMove.getPp() <= 0) {
            System.out.println("这个技能的PP已经用完了！");
            return;
        }

        executeMove(playerPokemon, enemyPokemon, selectedMove, true);
    }

    private void enemyTurn() {
        if (!enemyPokemon.canAttack()) {
            System.out.println("\n" + enemyPokemon.getName() + " 无法行动！");
            processStatusEffects(enemyPokemon);
            return;
        }

        Move enemyMove;
        if (isWildBattle) {
            List<Move> moves = enemyPokemon.getMoves();
            List<Move> availableMoves = new java.util.ArrayList<>();
            for (Move move : moves) {
                if (move.getPp() > 0) {
                    availableMoves.add(move);
                }
            }
            if (availableMoves.isEmpty()) {
                System.out.println(enemyPokemon.getName() + " 没有可用的技能了！");
                return;
            }
            enemyMove = availableMoves.get(random.nextInt(availableMoves.size()));
        } else {
            enemyMove = opponent.chooseMove(enemyPokemon, playerPokemon);
            if (enemyMove == null) {
                System.out.println(enemyPokemon.getName() + " 没有可用的技能了！");
                return;
            }
        }

        executeMove(enemyPokemon, playerPokemon, enemyMove, false);
    }

    private void executeMove(Pokemon attacker, Pokemon defender, Move move, boolean isPlayer) {
        System.out.println("\n" + attacker.getName() + " 使用了 " + move.getName() + "！");
        move.usePp();

        if (move.isStatus()) {
            handleStatusMove(attacker, defender, move);
            return;
        }

        if (!difficulty.checkAccuracy(move.getAccuracy(), isPlayer)) {
            System.out.println("但是没有命中！");
            return;
        }

        int baseDamage = attacker.calculateDamage(move, defender);
        int actualDamage = difficulty.calculateDamage(baseDamage, isPlayer);
        
        double effectiveness = Type.getEffectiveness(move.getType(), defender.getType1());
        if (defender.getType2() != null) {
            effectiveness *= Type.getEffectiveness(move.getType(), defender.getType2());
        }

        if (effectiveness > 1.0) {
            System.out.println("效果拔群！");
            actualDamage = (int) (actualDamage * effectiveness);
        } else if (effectiveness < 1.0 && effectiveness > 0.0) {
            System.out.println("效果不佳...");
            actualDamage = (int) (actualDamage * effectiveness);
        } else if (effectiveness == 0.0) {
            System.out.println("对 " + defender.getName() + " 没有效果！");
            return;
        }

        boolean isCritical = random.nextDouble() < 0.0625;
        if (isCritical) {
            System.out.println("命中要害！");
            actualDamage = (int) (actualDamage * 1.5);
        }

        actualDamage = Math.max(1, actualDamage);
        defender.takeDamage(actualDamage);
        
        System.out.println(defender.getName() + " 受到了 " + actualDamage + " 点伤害！");

        if (defender.isFainted()) {
            System.out.println(defender.getName() + " 倒下了！");
        }
    }

    private void handleStatusMove(Pokemon attacker, Pokemon defender, Move move) {
        String moveName = move.getName().toLowerCase();
        
        switch (moveName) {
            case "缩壳":
            case "铁壁":
                System.out.println(attacker.getName() + " 的防御提高了！");
                break;
            case "龙舞":
                System.out.println(attacker.getName() + " 的攻击和速度提高了！");
                break;
            case "诡计":
                System.out.println(attacker.getName() + " 的特攻大幅提高了！");
                break;
            case "摇尾巴":
                System.out.println(defender.getName() + " 的防御降低了！");
                break;
            case "毒粉":
                if (defender.getPrimaryStatus() == StatusEffect.NONE) {
                    if (difficulty.checkStatusEffect(0.8)) {
                        defender.setPrimaryStatus(StatusEffect.POISON);
                    } else {
                        System.out.println("但是没有效果！");
                    }
                } else {
                    System.out.println(defender.getName() + " 已经处于异常状态了！");
                }
                break;
            case "催眠粉":
            case "唱歌":
            case "催眠术":
                if (defender.getPrimaryStatus() == StatusEffect.NONE) {
                    if (difficulty.checkStatusEffect(0.6)) {
                        defender.setPrimaryStatus(StatusEffect.SLEEP);
                    } else {
                        System.out.println("但是没有效果！");
                    }
                } else {
                    System.out.println(defender.getName() + " 已经处于异常状态了！");
                }
                break;
            case "光合作用":
                int healAmount = (int) (attacker.getMaxHp() * 0.5);
                attacker.heal(healAmount);
                System.out.println(attacker.getName() + " 恢复了 " + healAmount + " 点HP！");
                break;
            case "咒语":
                attacker.takeDamage((int) (attacker.getMaxHp() * 0.25));
                if (defender.getPrimaryStatus() == StatusEffect.NONE) {
                    defender.setPrimaryStatus(StatusEffect.BADLY_POISON);
                }
                System.out.println(attacker.getName() + " 使用了咒语！");
                break;
            case "食梦":
                if (defender.getPrimaryStatus() == StatusEffect.SLEEP) {
                    int damage = attacker.calculateDamage(move, defender);
                    defender.takeDamage(damage);
                    attacker.heal(damage / 2);
                    System.out.println(defender.getName() + " 受到了 " + damage + " 点伤害！");
                    System.out.println(attacker.getName() + " 恢复了HP！");
                } else {
                    System.out.println("但是 " + defender.getName() + " 没有在睡觉！");
                }
                break;
            default:
                System.out.println("使用了状态技能！");
        }
    }

    private void processStatusEffects(Pokemon pokemon) {
        pokemon.applyStatusDamage();
    }

    private boolean tryCapture() {
        double hpRatio = (double) enemyPokemon.getCurrentHp() / enemyPokemon.getMaxHp();
        double baseCatchRate = 50 * (1 - hpRatio * 0.5);
        
        if (enemyPokemon.getPrimaryStatus() != StatusEffect.NONE) {
            baseCatchRate *= 1.5;
        }

        if (difficulty.checkCatch(baseCatchRate)) {
            System.out.println("\n太棒了！成功捕捉了 " + enemyPokemon.getName() + "！");
            
            if (player.addPokemon(enemyPokemon)) {
                System.out.println(enemyPokemon.getName() + " 加入了你的队伍！");
            } else {
                System.out.println("你的队伍已满！" + enemyPokemon.getName() + " 逃跑了...");
            }
            return true;
        } else {
            System.out.println("\n差一点就捕捉成功了！");
            return false;
        }
    }

    private boolean tryEscape() {
        double escapeChance = 0.5;
        
        if (playerPokemon.getSpeed() > enemyPokemon.getSpeed()) {
            escapeChance = 0.7;
        }
        
        if (random.nextDouble() < escapeChance) {
            System.out.println("\n成功逃跑了！");
            return true;
        } else {
            System.out.println("\n逃跑失败！");
            enemyTurn();
            return false;
        }
    }

    private boolean switchPokemon() {
        List<Pokemon> alivePokemon = new java.util.ArrayList<>();
        for (int i = 0; i < playerTeam.size(); i++) {
            Pokemon p = playerTeam.get(i);
            if (!p.isFainted() && i != currentPlayerIndex) {
                alivePokemon.add(p);
            }
        }
        
        if (alivePokemon.isEmpty()) {
            System.out.println("没有其他可用的宝可梦了！");
            return false;
        }

        System.out.println("\n选择要换上场的宝可梦：");
        for (int i = 0; i < playerTeam.size(); i++) {
            Pokemon p = playerTeam.get(i);
            String status = p.isFainted() ? " (已倒下)" : "";
            System.out.println((i + 1) + ". " + p.getName() + status);
        }
        System.out.print("请选择：");
        
        int choice = getValidChoice(1, playerTeam.size()) - 1;
        Pokemon selectedPokemon = playerTeam.get(choice);
        
        if (selectedPokemon.isFainted()) {
            System.out.println("这只宝可梦已经倒下了！");
            return false;
        }
        
        if (choice == currentPlayerIndex) {
            System.out.println("不能选择当前出场的宝可梦！");
            return false;
        }

        System.out.println("\n回来吧，" + playerPokemon.getName() + "！");
        currentPlayerIndex = choice;
        playerPokemon = selectedPokemon;
        System.out.println("去吧，" + playerPokemon.getName() + "！");
        
        return true;
    }

    private boolean handlePlayerPokemonFaint() {
        System.out.println("\n" + playerPokemon.getName() + " 倒下了！");
        
        List<Pokemon> alivePokemon = new java.util.ArrayList<>();
        for (int i = 0; i < playerTeam.size(); i++) {
            Pokemon p = playerTeam.get(i);
            if (!p.isFainted() && i != currentPlayerIndex) {
                alivePokemon.add(p);
            }
        }
        
        if (alivePokemon.isEmpty()) {
            handleDefeat();
            return false;
        }

        System.out.println("是否要换另一只宝可梦上场？");
        System.out.println("1. 是");
        System.out.println("2. 否（认输）");
        System.out.print("请选择：");
        
        int choice = getValidChoice(1, 2);
        if (choice == 2) {
            handleDefeat();
            return false;
        }

        return switchPokemon();
    }

    private boolean handleEnemyPokemonFaint() {
        System.out.println("\n" + enemyPokemon.getName() + " 倒下了！");
        
        List<Pokemon> alivePokemon = new java.util.ArrayList<>();
        for (int i = 0; i < enemyTeam.size(); i++) {
            Pokemon p = enemyTeam.get(i);
            if (!p.isFainted() && i != currentEnemyIndex) {
                alivePokemon.add(p);
            }
        }
        
        if (alivePokemon.isEmpty()) {
            return false;
        }

        for (int i = 0; i < enemyTeam.size(); i++) {
            Pokemon p = enemyTeam.get(i);
            if (!p.isFainted() && i != currentEnemyIndex) {
                currentEnemyIndex = i;
                enemyPokemon = p;
                System.out.println("\n" + opponent.getName() + " 派出了 " + enemyPokemon.getName() + "！");
                return true;
            }
        }
        
        return false;
    }

    private void handleWildVictory() {
        System.out.println("\n===== 胜利！ =====");
        
        int baseExp = enemyPokemon.getLevel() * 50;
        int earnedExp = difficulty.calculateExp(baseExp);
        
        System.out.println(playerPokemon.getName() + " 获得了 " + earnedExp + " 点经验值！");
        
        if (playerPokemon.addExp(earnedExp)) {
            System.out.println(playerPokemon.getName() + " 升级了！现在等级是 " + playerPokemon.getLevel() + "！");
        }
        
        int baseMoney = enemyPokemon.getLevel() * 20;
        int earnedMoney = difficulty.calculateMoney(baseMoney);
        player.addMoney(earnedMoney);
        System.out.println("获得了 " + earnedMoney + " 金币！");
    }

    private void handleTrainerVictory() {
        System.out.println("\n===== 胜利！ =====");
        System.out.println("你打败了训练师 " + opponent.getName() + "！");
        
        int baseMoney = opponent.getMoney();
        int earnedMoney = difficulty.calculateMoney(baseMoney);
        player.recordWin(earnedMoney);
        
        for (Pokemon pokemon : playerTeam) {
            if (!pokemon.isFainted()) {
                int baseExp = enemyPokemon.getLevel() * 80;
                int earnedExp = difficulty.calculateExp(baseExp);
                
                System.out.println(pokemon.getName() + " 获得了 " + earnedExp + " 点经验值！");
                
                if (pokemon.addExp(earnedExp)) {
                    System.out.println(pokemon.getName() + " 升级了！现在等级是 " + pokemon.getLevel() + "！");
                }
            }
        }
        
        System.out.println("获得了 " + earnedMoney + " 金币！");
        System.out.println("当前连胜：" + player.getWinStreak() + " 场");
    }

    private void handleDefeat() {
        System.out.println("\n===== 失败... =====");
        System.out.println("你的所有宝可梦都倒下了...");
        
        player.recordLoss();
        
        int lostMoney = player.getMoney() / 2;
        player.spendMoney(lostMoney);
        
        System.out.println("损失了 " + lostMoney + " 金币...");
        System.out.println("连胜记录被中断了...");
    }

    private boolean isBattleOver() {
        if (playerPokemon.isFainted() && !player.hasAlivePokemon()) {
            return true;
        }
        
        if (isWildBattle) {
            return enemyPokemon.isFainted();
        } else {
            return enemyPokemon.isFainted() && !opponent.hasAlivePokemon();
        }
    }

    private int getValidChoice(int min, int max) {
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