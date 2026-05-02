package com.pokemon.model;

public enum Type {
    NORMAL("普通"),
    FIRE("火"),
    WATER("水"),
    GRASS("草"),
    ELECTRIC("电"),
    PSYCHIC("超能力"),
    FIGHTING("格斗"),
    DARK("恶"),
    GHOST("幽灵"),
    DRAGON("龙"),
    FLYING("飞行"),
    POISON("毒"),
    GROUND("地面"),
    ROCK("岩石"),
    BUG("虫"),
    STEEL("钢"),
    ICE("冰"),
    FAIRY("妖精");

    private final String chineseName;

    Type(String chineseName) {
        this.chineseName = chineseName;
    }

    public String getChineseName() {
        return chineseName;
    }

    public static double getEffectiveness(Type attackType, Type defenseType) {
        if (attackType == null || defenseType == null) {
            return 1.0;
        }

        switch (attackType) {
            case NORMAL:
                if (defenseType == ROCK) return 0.5;
                if (defenseType == GHOST) return 0.0;
                break;
            case FIRE:
                if (defenseType == GRASS || defenseType == BUG || defenseType == ICE || defenseType == STEEL)
                    return 2.0;
                if (defenseType == FIRE || defenseType == WATER || defenseType == ROCK || defenseType == DRAGON)
                    return 0.5;
                break;
            case WATER:
                if (defenseType == FIRE || defenseType == GROUND || defenseType == ROCK)
                    return 2.0;
                if (defenseType == WATER || defenseType == GRASS || defenseType == DRAGON)
                    return 0.5;
                break;
            case GRASS:
                if (defenseType == WATER || defenseType == GROUND || defenseType == ROCK)
                    return 2.0;
                if (defenseType == FIRE || defenseType == GRASS || defenseType == POISON || 
                    defenseType == FLYING || defenseType == BUG || defenseType == DRAGON || defenseType == STEEL)
                    return 0.5;
                break;
            case ELECTRIC:
                if (defenseType == WATER || defenseType == FLYING)
                    return 2.0;
                if (defenseType == GRASS || defenseType == DRAGON)
                    return 0.5;
                if (defenseType == GROUND)
                    return 0.0;
                break;
            case PSYCHIC:
                if (defenseType == FIGHTING || defenseType == POISON)
                    return 2.0;
                if (defenseType == PSYCHIC || defenseType == STEEL)
                    return 0.5;
                if (defenseType == DARK)
                    return 0.0;
                break;
            case FIGHTING:
                if (defenseType == NORMAL || defenseType == ROCK || defenseType == ICE || 
                    defenseType == DARK || defenseType == STEEL)
                    return 2.0;
                if (defenseType == POISON || defenseType == FLYING || defenseType == PSYCHIC || 
                    defenseType == BUG || defenseType == FAIRY)
                    return 0.5;
                if (defenseType == GHOST)
                    return 0.0;
                break;
            case DARK:
                if (defenseType == PSYCHIC || defenseType == GHOST)
                    return 2.0;
                if (defenseType == FIGHTING || defenseType == DARK || defenseType == FAIRY)
                    return 0.5;
                break;
            case GHOST:
                if (defenseType == PSYCHIC || defenseType == GHOST)
                    return 2.0;
                if (defenseType == DARK)
                    return 0.5;
                if (defenseType == NORMAL)
                    return 0.0;
                break;
            case DRAGON:
                if (defenseType == DRAGON)
                    return 2.0;
                if (defenseType == STEEL)
                    return 0.5;
                if (defenseType == FAIRY)
                    return 0.0;
                break;
            case FLYING:
                if (defenseType == GRASS || defenseType == FIGHTING || defenseType == BUG)
                    return 2.0;
                if (defenseType == ELECTRIC || defenseType == ROCK || defenseType == STEEL)
                    return 0.5;
                break;
            case POISON:
                if (defenseType == GRASS || defenseType == FAIRY)
                    return 2.0;
                if (defenseType == POISON || defenseType == GROUND || defenseType == ROCK || defenseType == GHOST)
                    return 0.5;
                if (defenseType == STEEL)
                    return 0.0;
                break;
            case GROUND:
                if (defenseType == FIRE || defenseType == ELECTRIC || defenseType == POISON || 
                    defenseType == ROCK || defenseType == STEEL)
                    return 2.0;
                if (defenseType == GRASS || defenseType == BUG)
                    return 0.5;
                if (defenseType == FLYING)
                    return 0.0;
                break;
            case ROCK:
                if (defenseType == FIRE || defenseType == ICE || defenseType == FLYING || defenseType == BUG)
                    return 2.0;
                if (defenseType == FIGHTING || defenseType == GROUND || defenseType == STEEL)
                    return 0.5;
                break;
            case BUG:
                if (defenseType == GRASS || defenseType == PSYCHIC || defenseType == DARK)
                    return 2.0;
                if (defenseType == FIRE || defenseType == FIGHTING || defenseType == POISON || 
                    defenseType == FLYING || defenseType == GHOST || defenseType == STEEL || defenseType == FAIRY)
                    return 0.5;
                break;
            case STEEL:
                if (defenseType == ICE || defenseType == ROCK || defenseType == FAIRY)
                    return 2.0;
                if (defenseType == FIRE || defenseType == WATER || defenseType == ELECTRIC || defenseType == STEEL)
                    return 0.5;
                break;
            case ICE:
                if (defenseType == GRASS || defenseType == GROUND || defenseType == FLYING || defenseType == DRAGON)
                    return 2.0;
                if (defenseType == FIRE || defenseType == WATER || defenseType == ICE || defenseType == STEEL)
                    return 0.5;
                break;
            case FAIRY:
                if (defenseType == FIGHTING || defenseType == DRAGON || defenseType == DARK)
                    return 2.0;
                if (defenseType == FIRE || defenseType == POISON || defenseType == STEEL)
                    return 0.5;
                break;
        }
        return 1.0;
    }
}