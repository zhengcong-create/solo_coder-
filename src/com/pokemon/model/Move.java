package com.pokemon.model;

public class Move {
    private String name;
    private Type type;
    private int power;
    private int accuracy;
    private int pp;
    private int maxPp;
    private String description;
    private boolean isSpecial;
    private boolean isStatus;
    private StatusEffect statusEffect;

    public Move(String name, Type type, int power, int accuracy, int pp, 
                String description, boolean isSpecial, boolean isStatus, StatusEffect statusEffect) {
        this.name = name;
        this.type = type;
        this.power = power;
        this.accuracy = accuracy;
        this.pp = pp;
        this.maxPp = pp;
        this.description = description;
        this.isSpecial = isSpecial;
        this.isStatus = isStatus;
        this.statusEffect = statusEffect;
    }

    public String getName() {
        return name;
    }

    public Type getType() {
        return type;
    }

    public int getPower() {
        return power;
    }

    public int getAccuracy() {
        return accuracy;
    }

    public int getPp() {
        return pp;
    }

    public int getMaxPp() {
        return maxPp;
    }

    public String getDescription() {
        return description;
    }

    public boolean isSpecial() {
        return isSpecial;
    }

    public boolean isStatus() {
        return isStatus;
    }

    public StatusEffect getStatusEffect() {
        return statusEffect;
    }

    public void usePp() {
        if (pp > 0) {
            pp--;
        }
    }

    public void restorePp() {
        pp = maxPp;
    }

    public void restorePp(int amount) {
        pp = Math.min(pp + amount, maxPp);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(name).append(" (");
        sb.append(type.getChineseName()).append(") ");
        if (!isStatus) {
            sb.append("威力: ").append(power).append(" ");
            sb.append(isSpecial ? "特殊" : "物理").append(" ");
        }
        sb.append("命中: ").append(accuracy).append("% ");
        sb.append("PP: ").append(pp).append("/").append(maxPp);
        return sb.toString();
    }
}