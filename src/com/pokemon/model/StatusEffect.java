package com.pokemon.model;

public enum StatusEffect {
    NONE("无"),
    BURN("灼伤", 0.0625, false, false),
    PARALYSIS("麻痹", 0.25, true, false),
    FREEZE("冰冻", 0.2, false, true),
    POISON("中毒", 0.0625, false, false),
    BADLY_POISON("剧毒", 0.0625, false, false),
    SLEEP("睡眠", 0.33, false, true),
    CONFUSION("混乱", 0.33, false, false),
    FLINCH("畏缩", 0.0, true, false);

    private final String chineseName;
    private final double damagePercent;
    private final boolean preventsMove;
    private final boolean healsOverTime;

    StatusEffect(String chineseName) {
        this(chineseName, 0.0, false, false);
    }

    StatusEffect(String chineseName, double damagePercent, boolean preventsMove, boolean healsOverTime) {
        this.chineseName = chineseName;
        this.damagePercent = damagePercent;
        this.preventsMove = preventsMove;
        this.healsOverTime = healsOverTime;
    }

    public String getChineseName() {
        return chineseName;
    }

    public double getDamagePercent() {
        return damagePercent;
    }

    public boolean preventsMove() {
        return preventsMove;
    }

    public boolean healsOverTime() {
        return healsOverTime;
    }

    public int calculateDamage(int maxHp, int turnCount) {
        if (this == BADLY_POISON) {
            return (int) (maxHp * 0.0625 * turnCount);
        }
        return (int) (maxHp * damagePercent);
    }

    public boolean shouldPreventMove() {
        if (!preventsMove) return false;
        return Math.random() < damagePercent;
    }

    public boolean shouldHealStatus() {
        if (!healsOverTime) return false;
        return Math.random() < damagePercent;
    }
}