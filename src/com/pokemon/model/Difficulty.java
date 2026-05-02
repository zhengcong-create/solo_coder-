package com.pokemon.model;

public enum Difficulty {
    EASY("简单", 
         0.8, 1.5, 1.3, 
         -2, -1, 0.7, 
         0.6, 0.4, 1.5),
    
    NORMAL("普通", 
           1.0, 1.0, 1.0, 
           0, 0, 1.0, 
           0.5, 0.5, 1.0),
    
    HARD("困难", 
         1.3, 0.7, 0.8, 
         2, 1, 1.3, 
         0.4, 0.6, 0.8),
    
    EXPERT("专家", 
           1.6, 0.5, 0.6, 
           4, 2, 1.6, 
           0.3, 0.8, 0.5);

    private final String name;
    private final double enemyStatMultiplier;
    private final double playerStatMultiplier;
    private final double expMultiplier;
    private final int wildLevelModifier;
    private final int trainerLevelModifier;
    private final double aiAccuracyMultiplier;
    private final double catchRateMultiplier;
    private final double statusEffectChanceMultiplier;
    private final double moneyMultiplier;

    Difficulty(String name, 
               double enemyStatMultiplier, 
               double playerStatMultiplier,
               double expMultiplier,
               int wildLevelModifier,
               int trainerLevelModifier,
               double aiAccuracyMultiplier,
               double catchRateMultiplier,
               double statusEffectChanceMultiplier,
               double moneyMultiplier) {
        this.name = name;
        this.enemyStatMultiplier = enemyStatMultiplier;
        this.playerStatMultiplier = playerStatMultiplier;
        this.expMultiplier = expMultiplier;
        this.wildLevelModifier = wildLevelModifier;
        this.trainerLevelModifier = trainerLevelModifier;
        this.aiAccuracyMultiplier = aiAccuracyMultiplier;
        this.catchRateMultiplier = catchRateMultiplier;
        this.statusEffectChanceMultiplier = statusEffectChanceMultiplier;
        this.moneyMultiplier = moneyMultiplier;
    }

    public String getName() {
        return name;
    }

    public double getEnemyStatMultiplier() {
        return enemyStatMultiplier;
    }

    public double getPlayerStatMultiplier() {
        return playerStatMultiplier;
    }

    public double getExpMultiplier() {
        return expMultiplier;
    }

    public int getWildLevelModifier() {
        return wildLevelModifier;
    }

    public int getTrainerLevelModifier() {
        return trainerLevelModifier;
    }

    public double getAiAccuracyMultiplier() {
        return aiAccuracyMultiplier;
    }

    public double getCatchRateMultiplier() {
        return catchRateMultiplier;
    }

    public double getStatusEffectChanceMultiplier() {
        return statusEffectChanceMultiplier;
    }

    public double getMoneyMultiplier() {
        return moneyMultiplier;
    }

    public int calculateDamage(int baseDamage, boolean isPlayer) {
        double multiplier = isPlayer ? playerStatMultiplier : enemyStatMultiplier;
        return (int) (baseDamage * multiplier);
    }

    public int calculateExp(int baseExp) {
        return (int) (baseExp * expMultiplier);
    }

    public int calculateMoney(int baseMoney) {
        return (int) (baseMoney * moneyMultiplier);
    }

    public boolean checkAccuracy(int baseAccuracy, boolean isPlayer) {
        double actualAccuracy = baseAccuracy;
        if (!isPlayer) {
            actualAccuracy *= aiAccuracyMultiplier;
        }
        return Math.random() * 100 < actualAccuracy;
    }

    public boolean checkCatch(double baseCatchRate) {
        double actualCatchRate = baseCatchRate * catchRateMultiplier;
        return Math.random() * 100 < actualCatchRate;
    }

    public boolean checkStatusEffect(double baseChance) {
        double actualChance = baseChance * statusEffectChanceMultiplier;
        return Math.random() < actualChance;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("难度: ").append(name).append("\n");
        sb.append("  敌人属性倍率: ").append(String.format("%.1f", enemyStatMultiplier)).append("x\n");
        sb.append("  玩家属性倍率: ").append(String.format("%.1f", playerStatMultiplier)).append("x\n");
        sb.append("  经验倍率: ").append(String.format("%.1f", expMultiplier)).append("x\n");
        sb.append("  野生宝可梦等级调整: ").append(wildLevelModifier > 0 ? "+" : "").append(wildLevelModifier).append("\n");
        sb.append("  训练师等级调整: ").append(trainerLevelModifier > 0 ? "+" : "").append(trainerLevelModifier).append("\n");
        sb.append("  捕捉率倍率: ").append(String.format("%.1f", catchRateMultiplier)).append("x\n");
        sb.append("  金钱倍率: ").append(String.format("%.1f", moneyMultiplier)).append("x");
        return sb.toString();
    }
}