package com.pokemon.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class PokemonFactory {
    private static Random random = new Random();

    public static Pokemon[] getStarterPokemon() {
        Pokemon[] starters = new Pokemon[3];
        
        starters[0] = createBulbasaur(5);
        starters[1] = createCharmander(5);
        starters[2] = createSquirtle(5);
        
        return starters;
    }

    public static Pokemon generateWildPokemon(List<Pokemon> playerTeam, Difficulty difficulty) {
        int avgLevel = getAverageLevel(playerTeam);
        int levelModifier = difficulty.getWildLevelModifier();
        int wildLevel = Math.max(1, avgLevel + levelModifier + random.nextInt(3) - 1);
        
        List<Pokemon> wildPool = getWildPokemonPool();
        Pokemon wildPokemon = wildPool.get(random.nextInt(wildPool.size()));
        
        Pokemon generatedPokemon = createPokemonByName(wildPokemon.getName(), wildLevel);
        
        return generatedPokemon;
    }

    public static List<Pokemon> getWildPokemonPool() {
        List<Pokemon> pool = new ArrayList<>();
        pool.add(createPikachu(1));
        pool.add(createCharmander(1));
        pool.add(createSquirtle(1));
        pool.add(createBulbasaur(1));
        pool.add(createJigglypuff(1));
        pool.add(createMeowth(1));
        pool.add(createPsyduck(1));
        pool.add(createMachop(1));
        pool.add(createGastly(1));
        pool.add(createOnix(1));
        pool.add(createDratini(1));
        pool.add(createEevee(1));
        pool.add(createPorygon(1));
        pool.add(createLarvitar(1));
        pool.add(createBeldum(1));
        return pool;
    }

    private static int getAverageLevel(List<Pokemon> team) {
        if (team == null || team.isEmpty()) {
            return 5;
        }
        int total = 0;
        for (Pokemon p : team) {
            total += p.getLevel();
        }
        return total / team.size();
    }

    public static Pokemon createPokemonByName(String name, int level) {
        switch (name.toLowerCase()) {
            case "pikachu":
                return createPikachu(level);
            case "charmander":
                return createCharmander(level);
            case "charmeleon":
                return createCharmeleon(level);
            case "charizard":
                return createCharizard(level);
            case "squirtle":
                return createSquirtle(level);
            case "wartortle":
                return createWartortle(level);
            case "blastoise":
                return createBlastoise(level);
            case "bulbasaur":
                return createBulbasaur(level);
            case "ivysaur":
                return createIvysaur(level);
            case "venusaur":
                return createVenusaur(level);
            case "jigglypuff":
                return createJigglypuff(level);
            case "meowth":
                return createMeowth(level);
            case "psyduck":
                return createPsyduck(level);
            case "machop":
                return createMachop(level);
            case "gastly":
                return createGastly(level);
            case "haunter":
                return createHaunter(level);
            case "gengar":
                return createGengar(level);
            case "onix":
                return createOnix(level);
            case "dratini":
                return createDratini(level);
            case "dragonair":
                return createDragonair(level);
            case "dragonite":
                return createDragonite(level);
            case "eevee":
                return createEevee(level);
            case "porygon":
                return createPorygon(level);
            case "larvitar":
                return createLarvitar(level);
            case "pupitar":
                return createPupitar(level);
            case "tyranitar":
                return createTyranitar(level);
            case "beldum":
                return createBeldum(level);
            case "metang":
                return createMetang(level);
            case "metagross":
                return createMetagross(level);
            default:
                return createPikachu(level);
        }
    }

    public static Pokemon createPikachu(int level) {
        Pokemon pikachu = new Pokemon("皮卡丘", Type.ELECTRIC, null, level,
                35, 55, 40, 50, 50, 90);
        pikachu.addMove(new Move("电击", Type.ELECTRIC, 40, 100, 30, "用电击攻击对手", true, false, null));
        pikachu.addMove(new Move("快速攻击", Type.NORMAL, 40, 100, 30, "以极快的速度攻击", false, false, null));
        pikachu.addMove(new Move("十万伏特", Type.ELECTRIC, 90, 100, 15, "用强力电击攻击对手", true, false, null));
        pikachu.addMove(new Move("电光一闪", Type.NORMAL, 40, 100, 30, "先制攻击，必定先出手", false, false, null));
        return pikachu;
    }

    public static Pokemon createCharmander(int level) {
        Pokemon charmander = new Pokemon("小火龙", Type.FIRE, null, level,
                39, 52, 43, 60, 50, 65);
        charmander.addMove(new Move("火花", Type.FIRE, 40, 100, 25, "喷出小火焰攻击", true, false, null));
        charmander.addMove(new Move("抓", Type.NORMAL, 40, 100, 35, "用爪子攻击", false, false, null));
        charmander.addMove(new Move("龙息", Type.DRAGON, 60, 100, 20, "喷出强力龙息", true, false, null));
        charmander.addMove(new Move("火焰漩涡", Type.FIRE, 35, 85, 15, "将对手卷入火焰漩涡", true, false, null));
        return charmander;
    }

    public static Pokemon createCharmeleon(int level) {
        Pokemon charmeleon = new Pokemon("火恐龙", Type.FIRE, null, level,
                58, 64, 58, 80, 65, 80);
        charmeleon.addMove(new Move("火焰喷射", Type.FIRE, 90, 100, 15, "喷出强力火焰", true, false, null));
        charmeleon.addMove(new Move("劈开", Type.NORMAL, 70, 100, 20, "用利爪劈开对手", false, false, null));
        charmeleon.addMove(new Move("龙之怒", Type.DRAGON, 0, 100, 10, "造成固定伤害", true, false, null));
        charmeleon.addMove(new Move("火焰旋涡", Type.FIRE, 35, 85, 15, "将对手卷入火焰漩涡", true, false, null));
        return charmeleon;
    }

    public static Pokemon createCharizard(int level) {
        Pokemon charizard = new Pokemon("喷火龙", Type.FIRE, Type.FLYING, level,
                78, 84, 78, 109, 85, 100);
        charizard.addMove(new Move("火焰喷射", Type.FIRE, 90, 100, 15, "喷出强力火焰", true, false, null));
        charizard.addMove(new Move("空气斩", Type.FLYING, 75, 95, 15, "用空气之刃攻击", true, false, null));
        charizard.addMove(new Move("龙之波动", Type.DRAGON, 85, 100, 10, "释放强力龙波", true, false, null));
        charizard.addMove(new Move("爆炎电击", Type.FIRE, 120, 100, 15, "全力撞击，自身也会受伤", false, false, null));
        return charizard;
    }

    public static Pokemon createSquirtle(int level) {
        Pokemon squirtle = new Pokemon("杰尼龟", Type.WATER, null, level,
                44, 48, 65, 50, 64, 43);
        squirtle.addMove(new Move("水枪", Type.WATER, 40, 100, 25, "喷射水柱攻击", true, false, null));
        squirtle.addMove(new Move("撞击", Type.NORMAL, 35, 100, 35, "全身撞击对手", false, false, null));
        squirtle.addMove(new Move("泡沫光线", Type.WATER, 65, 100, 20, "发射泡沫光线", true, false, null));
        squirtle.addMove(new Move("缩壳", Type.NORMAL, 0, 100, 40, "缩入壳中提高防御", false, true, null));
        return squirtle;
    }

    public static Pokemon createWartortle(int level) {
        Pokemon wartortle = new Pokemon("卡咪龟", Type.WATER, null, level,
                59, 63, 80, 65, 80, 58);
        wartortle.addMove(new Move("水炮", Type.WATER, 110, 80, 5, "发射强力水炮", true, false, null));
        wartortle.addMove(new Move("咬碎", Type.DARK, 80, 100, 15, "用力咬住对手", false, false, null));
        wartortle.addMove(new Move("高速旋转", Type.NORMAL, 50, 100, 40, "高速旋转攻击", false, false, null));
        wartortle.addMove(new Move("缩壳", Type.NORMAL, 0, 100, 40, "缩入壳中提高防御", false, true, null));
        return wartortle;
    }

    public static Pokemon createBlastoise(int level) {
        Pokemon blastoise = new Pokemon("水箭龟", Type.WATER, null, level,
                79, 83, 100, 85, 105, 78);
        blastoise.addMove(new Move("水炮", Type.WATER, 110, 80, 5, "发射强力水炮", true, false, null));
        blastoise.addMove(new Move("咬碎", Type.DARK, 80, 100, 15, "用力咬住对手", false, false, null));
        blastoise.addMove(new Move("加农水炮", Type.WATER, 150, 90, 5, "超强力水炮攻击", true, false, null));
        blastoise.addMove(new Move("铁壁", Type.STEEL, 0, 100, 15, "大幅提高防御", false, true, null));
        return blastoise;
    }

    public static Pokemon createBulbasaur(int level) {
        Pokemon bulbasaur = new Pokemon("妙蛙种子", Type.GRASS, Type.POISON, level,
                45, 49, 49, 65, 65, 45);
        bulbasaur.addMove(new Move("藤鞭", Type.GRASS, 45, 100, 25, "用藤蔓抽打对手", false, false, null));
        bulbasaur.addMove(new Move("撞击", Type.NORMAL, 35, 100, 35, "全身撞击对手", false, false, null));
        bulbasaur.addMove(new Move("飞叶快刀", Type.GRASS, 55, 95, 25, "发射锋利的叶片", false, false, null));
        bulbasaur.addMove(new Move("毒粉", Type.POISON, 0, 75, 35, "撒出毒粉使对手中毒", false, true, null));
        return bulbasaur;
    }

    public static Pokemon createIvysaur(int level) {
        Pokemon ivysaur = new Pokemon("妙蛙草", Type.GRASS, Type.POISON, level,
                60, 62, 63, 80, 80, 60);
        ivysaur.addMove(new Move("飞叶快刀", Type.GRASS, 55, 95, 25, "发射锋利的叶片", false, false, null));
        ivysaur.addMove(new Move("污泥炸弹", Type.POISON, 90, 100, 10, "投掷污泥攻击", true, false, null));
        ivysaur.addMove(new Move("光合作用", Type.GRASS, 0, 100, 5, "恢复自身HP", false, true, null));
        ivysaur.addMove(new Move("毒粉", Type.POISON, 0, 75, 35, "撒出毒粉使对手中毒", false, true, null));
        return ivysaur;
    }

    public static Pokemon createVenusaur(int level) {
        Pokemon venusaur = new Pokemon("妙蛙花", Type.GRASS, Type.POISON, level,
                80, 82, 83, 100, 100, 80);
        venusaur.addMove(new Move("飞叶风暴", Type.GRASS, 130, 90, 5, "掀起风暴攻击", true, false, null));
        venusaur.addMove(new Move("污泥炸弹", Type.POISON, 90, 100, 10, "投掷污泥攻击", true, false, null));
        venusaur.addMove(new Move("光合作用", Type.GRASS, 0, 100, 5, "恢复自身HP", false, true, null));
        venusaur.addMove(new Move("催眠粉", Type.GRASS, 0, 75, 15, "使对手陷入睡眠", false, true, null));
        return venusaur;
    }

    public static Pokemon createJigglypuff(int level) {
        Pokemon jigglypuff = new Pokemon("胖丁", Type.NORMAL, Type.FAIRY, level,
                115, 45, 20, 45, 25, 20);
        jigglypuff.addMove(new Move("拍击", Type.NORMAL, 40, 100, 35, "用手掌拍击对手", false, false, null));
        jigglypuff.addMove(new Move("唱歌", Type.NORMAL, 0, 55, 15, "使对手陷入睡眠", false, true, null));
        jigglypuff.addMove(new Move("嬉闹", Type.FAIRY, 90, 90, 10, "和对手嬉闹攻击", false, false, null));
        jigglypuff.addMove(new Move("十万马力", Type.NORMAL, 95, 95, 10, "全力冲撞对手", false, false, null));
        return jigglypuff;
    }

    public static Pokemon createMeowth(int level) {
        Pokemon meowth = new Pokemon("喵喵", Type.NORMAL, null, level,
                40, 45, 35, 40, 40, 90);
        meowth.addMove(new Move("抓", Type.NORMAL, 40, 100, 35, "用爪子攻击", false, false, null));
        meowth.addMove(new Move("咬住", Type.NORMAL, 60, 100, 25, "用力咬住对手", false, false, null));
        meowth.addMove(new Move("聚宝功", Type.NORMAL, 40, 100, 20, "投掷金币攻击", false, false, null));
        meowth.addMove(new Move("暗影爪", Type.GHOST, 70, 100, 15, "用暗影之爪攻击", false, false, null));
        return meowth;
    }

    public static Pokemon createPsyduck(int level) {
        Pokemon psyduck = new Pokemon("可达鸭", Type.WATER, null, level,
                50, 52, 48, 65, 50, 55);
        psyduck.addMove(new Move("水枪", Type.WATER, 40, 100, 25, "喷射水柱攻击", true, false, null));
        psyduck.addMove(new Move("念力", Type.PSYCHIC, 50, 100, 25, "用念力攻击", true, false, null));
        psyduck.addMove(new Move("水之波动", Type.WATER, 60, 100, 20, "发射水之波动", true, false, null));
        psyduck.addMove(new Move("精神强念", Type.PSYCHIC, 90, 100, 10, "强力精神攻击", true, false, null));
        return psyduck;
    }

    public static Pokemon createMachop(int level) {
        Pokemon machop = new Pokemon("腕力", Type.FIGHTING, null, level,
                70, 80, 50, 35, 35, 35);
        machop.addMove(new Move("空手劈", Type.FIGHTING, 50, 100, 25, "用手刀劈击对手", false, false, null));
        machop.addMove(new Move("低踢", Type.FIGHTING, 60, 100, 20, "踢击对手下部", false, false, null));
        machop.addMove(new Move("地球上投", Type.FIGHTING, 0, 100, 20, "造成等级伤害", false, false, null));
        machop.addMove(new Move("十字剪", Type.BUG, 80, 100, 15, "用十字剪攻击", false, false, null));
        return machop;
    }

    public static Pokemon createGastly(int level) {
        Pokemon gastly = new Pokemon("鬼斯", Type.GHOST, Type.POISON, level,
                30, 35, 30, 100, 35, 80);
        gastly.addMove(new Move("舌舔", Type.GHOST, 30, 100, 30, "用舌头舔击对手", false, false, null));
        gastly.addMove(new Move("咒语", Type.GHOST, 0, 100, 10, "对自己施加诅咒", false, true, null));
        gastly.addMove(new Move("影子球", Type.GHOST, 80, 100, 15, "发射影子球", true, false, null));
        gastly.addMove(new Move("毒粉", Type.POISON, 0, 75, 35, "撒出毒粉使对手中毒", false, true, null));
        return gastly;
    }

    public static Pokemon createHaunter(int level) {
        Pokemon haunter = new Pokemon("鬼斯通", Type.GHOST, Type.POISON, level,
                45, 50, 45, 115, 55, 95);
        haunter.addMove(new Move("影子球", Type.GHOST, 80, 100, 15, "发射影子球", true, false, null));
        haunter.addMove(new Move("污泥炸弹", Type.POISON, 90, 100, 10, "投掷污泥攻击", true, false, null));
        haunter.addMove(new Move("催眠术", Type.PSYCHIC, 0, 60, 20, "使对手陷入睡眠", false, true, null));
        haunter.addMove(new Move("食梦", Type.PSYCHIC, 100, 100, 15, "吃掉睡眠对手的梦", true, false, null));
        return haunter;
    }

    public static Pokemon createGengar(int level) {
        Pokemon gengar = new Pokemon("耿鬼", Type.GHOST, Type.POISON, level,
                60, 65, 60, 130, 75, 110);
        gengar.addMove(new Move("影子球", Type.GHOST, 80, 100, 15, "发射影子球", true, false, null));
        gengar.addMove(new Move("污泥炸弹", Type.POISON, 90, 100, 10, "投掷污泥攻击", true, false, null));
        gengar.addMove(new Move("暗影球", Type.GHOST, 80, 100, 15, "强力暗影攻击", true, false, null));
        gengar.addMove(new Move("诡计", Type.DARK, 0, 100, 20, "大幅提高特攻", false, true, null));
        return gengar;
    }

    public static Pokemon createOnix(int level) {
        Pokemon onix = new Pokemon("大岩蛇", Type.ROCK, Type.GROUND, level,
                35, 45, 160, 30, 45, 70);
        onix.addMove(new Move("岩崩", Type.ROCK, 75, 90, 10, "落下岩石攻击", false, false, null));
        onix.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        onix.addMove(new Move("龙息", Type.DRAGON, 60, 100, 20, "喷出强力龙息", true, false, null));
        onix.addMove(new Move("铁壁", Type.STEEL, 0, 100, 15, "大幅提高防御", false, true, null));
        return onix;
    }

    public static Pokemon createDratini(int level) {
        Pokemon dratini = new Pokemon("迷你龙", Type.DRAGON, null, level,
                41, 64, 45, 50, 50, 50);
        dratini.addMove(new Move("龙息", Type.DRAGON, 60, 100, 20, "喷出强力龙息", true, false, null));
        dratini.addMove(new Move("龙卷风", Type.DRAGON, 40, 100, 20, "卷起龙卷风", true, false, null));
        dratini.addMove(new Move("龙之波动", Type.DRAGON, 85, 100, 10, "释放强力龙波", true, false, null));
        dratini.addMove(new Move("神速", Type.NORMAL, 80, 100, 5, "极快的速度攻击", false, false, null));
        return dratini;
    }

    public static Pokemon createDragonair(int level) {
        Pokemon dragonair = new Pokemon("哈克龙", Type.DRAGON, null, level,
                61, 84, 65, 70, 70, 70);
        dragonair.addMove(new Move("龙之波动", Type.DRAGON, 85, 100, 10, "释放强力龙波", true, false, null));
        dragonair.addMove(new Move("龙爪", Type.DRAGON, 80, 100, 15, "用龙爪攻击", false, false, null));
        dragonair.addMove(new Move("神速", Type.NORMAL, 80, 100, 5, "极快的速度攻击", false, false, null));
        dragonair.addMove(new Move("龙舞", Type.DRAGON, 0, 100, 20, "提高攻击和速度", false, true, null));
        return dragonair;
    }

    public static Pokemon createDragonite(int level) {
        Pokemon dragonite = new Pokemon("快龙", Type.DRAGON, Type.FLYING, level,
                91, 134, 95, 100, 100, 80);
        dragonite.addMove(new Move("龙之波动", Type.DRAGON, 85, 100, 10, "释放强力龙波", true, false, null));
        dragonite.addMove(new Move("龙爪", Type.DRAGON, 80, 100, 15, "用龙爪攻击", false, false, null));
        dragonite.addMove(new Move("逆鳞", Type.DRAGON, 120, 100, 10, "狂暴攻击，可能混乱", false, false, null));
        dragonite.addMove(new Move("神速", Type.NORMAL, 80, 100, 5, "极快的速度攻击", false, false, null));
        return dragonite;
    }

    public static Pokemon createEevee(int level) {
        Pokemon eevee = new Pokemon("伊布", Type.NORMAL, null, level,
                55, 55, 50, 45, 65, 55);
        eevee.addMove(new Move("撞击", Type.NORMAL, 35, 100, 35, "全身撞击对手", false, false, null));
        eevee.addMove(new Move("摇尾巴", Type.NORMAL, 0, 100, 30, "降低对手防御", false, true, null));
        eevee.addMove(new Move("快速攻击", Type.NORMAL, 40, 100, 30, "以极快的速度攻击", false, false, null));
        eevee.addMove(new Move("珍藏", Type.NORMAL, 140, 100, 5, "强力攻击，需要准备", false, false, null));
        return eevee;
    }

    public static Pokemon createPorygon(int level) {
        Pokemon porygon = new Pokemon("多边兽", Type.NORMAL, null, level,
                65, 60, 70, 85, 75, 40);
        porygon.addMove(new Move("撞击", Type.NORMAL, 35, 100, 35, "全身撞击对手", false, false, null));
        porygon.addMove(new Move("精神强念", Type.PSYCHIC, 90, 100, 10, "强力精神攻击", true, false, null));
        porygon.addMove(new Move("三角攻击", Type.NORMAL, 80, 100, 10, "发射三角光线", true, false, null));
        porygon.addMove(new Move("放电", Type.ELECTRIC, 80, 100, 15, "释放电流攻击", true, false, null));
        return porygon;
    }

    public static Pokemon createLarvitar(int level) {
        Pokemon larvitar = new Pokemon("由基拉", Type.ROCK, Type.GROUND, level,
                50, 64, 50, 45, 50, 41);
        larvitar.addMove(new Move("岩崩", Type.ROCK, 75, 90, 10, "落下岩石攻击", false, false, null));
        larvitar.addMove(new Move("咬碎", Type.DARK, 80, 100, 15, "用力咬住对手", false, false, null));
        larvitar.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        larvitar.addMove(new Move("龙之舞", Type.DRAGON, 0, 100, 20, "提高攻击和速度", false, true, null));
        return larvitar;
    }

    public static Pokemon createPupitar(int level) {
        Pokemon pupitar = new Pokemon("沙基拉", Type.ROCK, Type.GROUND, level,
                70, 84, 70, 65, 70, 51);
        pupitar.addMove(new Move("岩崩", Type.ROCK, 75, 90, 10, "落下岩石攻击", false, false, null));
        pupitar.addMove(new Move("咬碎", Type.DARK, 80, 100, 15, "用力咬住对手", false, false, null));
        pupitar.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        pupitar.addMove(new Move("尖石攻击", Type.ROCK, 100, 80, 5, "发射尖锐岩石", false, false, null));
        return pupitar;
    }

    public static Pokemon createTyranitar(int level) {
        Pokemon tyranitar = new Pokemon("班基拉斯", Type.ROCK, Type.DARK, level,
                100, 134, 110, 95, 100, 61);
        tyranitar.addMove(new Move("咬碎", Type.DARK, 80, 100, 15, "用力咬住对手", false, false, null));
        tyranitar.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        tyranitar.addMove(new Move("尖石攻击", Type.ROCK, 100, 80, 5, "发射尖锐岩石", false, false, null));
        tyranitar.addMove(new Move("逆鳞", Type.DRAGON, 120, 100, 10, "狂暴攻击，可能混乱", false, false, null));
        return tyranitar;
    }

    public static Pokemon createBeldum(int level) {
        Pokemon beldum = new Pokemon("铁哑铃", Type.STEEL, Type.PSYCHIC, level,
                40, 55, 80, 35, 60, 30);
        beldum.addMove(new Move("撞击", Type.NORMAL, 35, 100, 35, "全身撞击对手", false, false, null));
        beldum.addMove(new Move("念力", Type.PSYCHIC, 50, 100, 25, "用念力攻击", true, false, null));
        beldum.addMove(new Move("铁头", Type.STEEL, 80, 100, 15, "用铁头攻击", false, false, null));
        beldum.addMove(new Move("精神强念", Type.PSYCHIC, 90, 100, 10, "强力精神攻击", true, false, null));
        return beldum;
    }

    public static Pokemon createMetang(int level) {
        Pokemon metang = new Pokemon("金属怪", Type.STEEL, Type.PSYCHIC, level,
                60, 75, 100, 55, 80, 50);
        metang.addMove(new Move("铁头", Type.STEEL, 80, 100, 15, "用铁头攻击", false, false, null));
        metang.addMove(new Move("精神强念", Type.PSYCHIC, 90, 100, 10, "强力精神攻击", true, false, null));
        metang.addMove(new Move("彗星拳", Type.STEEL, 90, 90, 10, "强力钢系攻击", false, false, null));
        metang.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        return metang;
    }

    public static Pokemon createMetagross(int level) {
        Pokemon metagross = new Pokemon("巨金怪", Type.STEEL, Type.PSYCHIC, level,
                80, 135, 130, 95, 90, 70);
        metagross.addMove(new Move("彗星拳", Type.STEEL, 90, 90, 10, "强力钢系攻击", false, false, null));
        metagross.addMove(new Move("精神强念", Type.PSYCHIC, 90, 100, 10, "强力精神攻击", true, false, null));
        metagross.addMove(new Move("地震", Type.GROUND, 100, 100, 10, "引发地震攻击", false, false, null));
        metagross.addMove(new Move("子弹拳", Type.STEEL, 40, 100, 30, "先制钢系攻击", false, false, null));
        return metagross;
    }
}