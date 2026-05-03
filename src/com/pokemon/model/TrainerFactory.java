package com.pokemon.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class TrainerFactory {
    private static Random random = new Random();

    private static final String[] TRAINER_TITLES = {
        "新手训练师", "虫系专家", "火系专家", "水系专家", "草系专家",
        "电系专家", "超能力专家", "格斗专家", "幽灵专家", "龙系专家",
        "岩石专家", "地面专家", "飞行专家", "毒系专家", "钢系专家",
        "冰系专家", "恶系专家", "妖精专家", "全能训练师", "道馆馆主",
        "四天王", "冠军"
    };

    private static final String[] TRAINER_NAMES = {
        "小智", "小霞", "小刚", "小茂", "小遥", "小光", "艾莉丝", "瑟蕾娜",
        "赤红", "青绿", "碧蓝", "渡", "希罗娜", "阿戴克", "艾莉丝",
        "卡露妮", "大吾", "米可利", "竹兰", "丹帝", "奇巴纳", "彼特",
        "玛俐", "赫普", "玛丽", "露璃娜", "彩豆", "欧尼奥", "波普菈",
        "聂梓", "奇巴纳", "阿塞萝拉", "卡希丽", "哈拉", "丽姿",
        "默丹", "哈普乌", "库库伊博士", "成也·大木", "芭内特博士"
    };

    public static Trainer generateTrainer(List<Pokemon> playerTeam, Difficulty difficulty) {
        int trainerDifficulty = calculateTrainerDifficulty(playerTeam, difficulty);
        String aiType = getAiType(difficulty);
        String title = getTrainerTitle(trainerDifficulty);
        String name = TRAINER_NAMES[random.nextInt(TRAINER_NAMES.length)];

        Trainer trainer = new Trainer(name, title, trainerDifficulty, aiType);
        
        int pokemonCount = calculatePokemonCount(trainerDifficulty);
        int avgLevel = getAverageLevel(playerTeam);
        int levelModifier = difficulty.getTrainerLevelModifier();

        for (int i = 0; i < pokemonCount; i++) {
            Pokemon pokemon = generateTrainerPokemon(trainerDifficulty, avgLevel, levelModifier);
            trainer.addPokemon(pokemon);
        }

        return trainer;
    }

    private static int calculateTrainerDifficulty(List<Pokemon> playerTeam, Difficulty difficulty) {
        int avgLevel = getAverageLevel(playerTeam);
        int baseDifficulty;
        
        if (avgLevel <= 10) {
            baseDifficulty = 1;
        } else if (avgLevel <= 20) {
            baseDifficulty = 2;
        } else if (avgLevel <= 35) {
            baseDifficulty = 3;
        } else {
            baseDifficulty = 4;
        }

        switch (difficulty) {
            case EASY:
                return Math.max(1, baseDifficulty - 1);
            case NORMAL:
                return baseDifficulty;
            case HARD:
                return Math.min(4, baseDifficulty + 1);
            case EXPERT:
                return 4;
            default:
                return baseDifficulty;
        }
    }

    private static String getAiType(Difficulty difficulty) {
        switch (difficulty) {
            case EASY:
                return "random";
            case NORMAL:
                return "smart";
            case HARD:
                return "aggressive";
            case EXPERT:
                return "expert";
            default:
                return "smart";
        }
    }

    private static String getTrainerTitle(int difficulty) {
        switch (difficulty) {
            case 1:
                String[] easyTitles = {"新手训练师", "路人", "小学生", "初学者"};
                return easyTitles[random.nextInt(easyTitles.length)];
            case 2:
                String[] normalTitles = {"虫系专家", "火系专家", "水系专家", "草系专家",
                                          "电系专家", "全能训练师"};
                return normalTitles[random.nextInt(normalTitles.length)];
            case 3:
                String[] hardTitles = {"超能力专家", "格斗专家", "幽灵专家", "龙系专家",
                                        "道馆馆主", "精英训练师"};
                return hardTitles[random.nextInt(hardTitles.length)];
            case 4:
                String[] expertTitles = {"四天王", "冠军", "传说训练师", "大师训练师"};
                return expertTitles[random.nextInt(expertTitles.length)];
            default:
                return "训练师";
        }
    }

    private static int calculatePokemonCount(int difficulty) {
        switch (difficulty) {
            case 1:
                return 1 + random.nextInt(2);
            case 2:
                return 2 + random.nextInt(2);
            case 3:
                return 3 + random.nextInt(2);
            case 4:
                return 4 + random.nextInt(3);
            default:
                return 2;
        }
    }

    private static int getAverageLevel(List<Pokemon> team) {
        if (team == null || team.isEmpty()) {
            return 10;
        }
        int total = 0;
        for (Pokemon p : team) {
            total += p.getLevel();
        }
        return total / team.size();
    }

    private static Pokemon generateTrainerPokemon(int trainerDifficulty, int avgLevel, int levelModifier) {
        List<Pokemon> pool = getTrainerPokemonPool(trainerDifficulty);
        Pokemon basePokemon = pool.get(random.nextInt(pool.size()));
        
        int level = avgLevel + levelModifier + random.nextInt(3) - 1;
        level = Math.max(1, Math.min(100, level));
        
        return PokemonFactory.createPokemonByName(basePokemon.getName(), level);
    }

    private static List<Pokemon> getTrainerPokemonPool(int difficulty) {
        List<Pokemon> pool = new ArrayList<>();
        
        switch (difficulty) {
            case 1:
                pool.add(PokemonFactory.createPikachu(1));
                pool.add(PokemonFactory.createCharmander(1));
                pool.add(PokemonFactory.createSquirtle(1));
                pool.add(PokemonFactory.createBulbasaur(1));
                pool.add(PokemonFactory.createJigglypuff(1));
                pool.add(PokemonFactory.createMeowth(1));
                pool.add(PokemonFactory.createPsyduck(1));
                pool.add(PokemonFactory.createMachop(1));
                pool.add(PokemonFactory.createEevee(1));
                break;
            case 2:
                pool.add(PokemonFactory.createCharmeleon(1));
                pool.add(PokemonFactory.createWartortle(1));
                pool.add(PokemonFactory.createIvysaur(1));
                pool.add(PokemonFactory.createGastly(1));
                pool.add(PokemonFactory.createOnix(1));
                pool.add(PokemonFactory.createDratini(1));
                pool.add(PokemonFactory.createPorygon(1));
                pool.add(PokemonFactory.createLarvitar(1));
                pool.add(PokemonFactory.createBeldum(1));
                break;
            case 3:
                pool.add(PokemonFactory.createCharizard(1));
                pool.add(PokemonFactory.createBlastoise(1));
                pool.add(PokemonFactory.createVenusaur(1));
                pool.add(PokemonFactory.createHaunter(1));
                pool.add(PokemonFactory.createDragonair(1));
                pool.add(PokemonFactory.createPupitar(1));
                pool.add(PokemonFactory.createMetang(1));
                pool.add(PokemonFactory.createGengar(1));
                break;
            case 4:
                pool.add(PokemonFactory.createCharizard(1));
                pool.add(PokemonFactory.createBlastoise(1));
                pool.add(PokemonFactory.createVenusaur(1));
                pool.add(PokemonFactory.createDragonite(1));
                pool.add(PokemonFactory.createGengar(1));
                pool.add(PokemonFactory.createTyranitar(1));
                pool.add(PokemonFactory.createMetagross(1));
                break;
        }
        
        return pool;
    }
}