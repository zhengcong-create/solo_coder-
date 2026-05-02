package com.pokemon.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Pokemon {
    private String name;
    private Type type1;
    private Type type2;
    private int level;
    private int exp;
    private int expToNextLevel;
    
    private int maxHp;
    private int currentHp;
    private int attack;
    private int defense;
    private int specialAttack;
    private int specialDefense;
    private int speed;
    
    private int baseHp;
    private int baseAttack;
    private int baseDefense;
    private int baseSpecialAttack;
    private int baseSpecialDefense;
    private int baseSpeed;
    
    private List<Move> moves;
    private StatusEffect primaryStatus;
    private StatusEffect secondaryStatus;
    private int statusTurn;
    private int confusionTurn;
    
    private Random random;

    public Pokemon(String name, Type type1, Type type2, int level,
                   int baseHp, int baseAttack, int baseDefense,
                   int baseSpecialAttack, int baseSpecialDefense, int baseSpeed) {
        this.name = name;
        this.type1 = type1;
        this.type2 = type2;
        this.level = level;
        this.baseHp = baseHp;
        this.baseAttack = baseAttack;
        this.baseDefense = baseDefense;
        this.baseSpecialAttack = baseSpecialAttack;
        this.baseSpecialDefense = baseSpecialDefense;
        this.baseSpeed = baseSpeed;
        
        this.moves = new ArrayList<>();
        this.primaryStatus = StatusEffect.NONE;
        this.secondaryStatus = StatusEffect.NONE;
        this.statusTurn = 0;
        this.confusionTurn = 0;
        this.random = new Random();
        
        calculateStats();
        this.currentHp = maxHp;
        this.exp = 0;
        calculateExpToNextLevel();
    }

    private void calculateStats() {
        this.maxHp = (int) ((2 * baseHp + 31 + 255 / 4) * level / 100 + level + 10);
        this.attack = (int) ((2 * baseAttack + 31 + 255 / 4) * level / 100 + 5);
        this.defense = (int) ((2 * baseDefense + 31 + 255 / 4) * level / 100 + 5);
        this.specialAttack = (int) ((2 * baseSpecialAttack + 31 + 255 / 4) * level / 100 + 5);
        this.specialDefense = (int) ((2 * baseSpecialDefense + 31 + 255 / 4) * level / 100 + 5);
        this.speed = (int) ((2 * baseSpeed + 31 + 255 / 4) * level / 100 + 5);
    }

    private void calculateExpToNextLevel() {
        this.expToNextLevel = (int) (Math.pow(level, 3));
    }

    public void addMove(Move move) {
        if (moves.size() < 4) {
            moves.add(move);
        }
    }

    public void removeMove(int index) {
        if (index >= 0 && index < moves.size()) {
            moves.remove(index);
        }
    }

    public void takeDamage(int damage) {
        currentHp = Math.max(0, currentHp - damage);
    }

    public void heal(int amount) {
        currentHp = Math.min(maxHp, currentHp + amount);
    }

    public void fullHeal() {
        currentHp = maxHp;
        primaryStatus = StatusEffect.NONE;
        secondaryStatus = StatusEffect.NONE;
        statusTurn = 0;
        confusionTurn = 0;
        for (Move move : moves) {
            move.restorePp();
        }
    }

    public boolean addExp(int expGained) {
        this.exp += expGained;
        boolean leveledUp = false;
        
        while (exp >= expToNextLevel && level < 100) {
            exp -= expToNextLevel;
            level++;
            calculateStats();
            currentHp = maxHp;
            calculateExpToNextLevel();
            leveledUp = true;
        }
        
        return leveledUp;
    }

    public boolean isFainted() {
        return currentHp <= 0;
    }

    public boolean canAttack() {
        if (primaryStatus == StatusEffect.FREEZE && primaryStatus.shouldHealStatus()) {
            primaryStatus = StatusEffect.NONE;
            System.out.println(name + " 从冰冻中解冻了！");
            return true;
        }
        
        if (primaryStatus == StatusEffect.SLEEP && primaryStatus.shouldHealStatus()) {
            primaryStatus = StatusEffect.NONE;
            System.out.println(name + " 醒过来了！");
            return true;
        }
        
        if (primaryStatus == StatusEffect.PARALYSIS && primaryStatus.shouldPreventMove()) {
            System.out.println(name + " 因为麻痹而无法行动！");
            return false;
        }
        
        if (primaryStatus == StatusEffect.FREEZE) {
            System.out.println(name + " 被冻住了，无法行动！");
            return false;
        }
        
        if (primaryStatus == StatusEffect.SLEEP) {
            System.out.println(name + " 正在睡觉，无法行动！");
            return false;
        }
        
        if (secondaryStatus == StatusEffect.CONFUSION) {
            confusionTurn++;
            if (secondaryStatus.shouldPreventMove()) {
                int selfDamage = (int) (maxHp * 0.125);
                takeDamage(selfDamage);
                System.out.println(name + " 混乱了，攻击了自己！");
                return false;
            }
            if (confusionTurn >= 3 && random.nextDouble() < 0.5) {
                secondaryStatus = StatusEffect.NONE;
                confusionTurn = 0;
                System.out.println(name + " 恢复了神智！");
            }
        }
        
        if (secondaryStatus == StatusEffect.FLINCH) {
            secondaryStatus = StatusEffect.NONE;
            System.out.println(name + " 畏缩了，无法行动！");
            return false;
        }
        
        return true;
    }

    public void applyStatusDamage() {
        if (primaryStatus == StatusEffect.BURN || primaryStatus == StatusEffect.POISON || 
            primaryStatus == StatusEffect.BADLY_POISON) {
            statusTurn++;
            int damage = primaryStatus.calculateDamage(maxHp, statusTurn);
            takeDamage(damage);
            System.out.println(name + " 受到了" + primaryStatus.getChineseName() + "的伤害！");
        }
    }

    public void setPrimaryStatus(StatusEffect status) {
        if (primaryStatus == StatusEffect.NONE || status == StatusEffect.NONE) {
            this.primaryStatus = status;
            this.statusTurn = 0;
            if (status != StatusEffect.NONE) {
                System.out.println(name + " 陷入了" + status.getChineseName() + "状态！");
            }
        }
    }

    public void setSecondaryStatus(StatusEffect status) {
        this.secondaryStatus = status;
        if (status == StatusEffect.CONFUSION) {
            confusionTurn = 0;
        }
    }

    public int calculateDamage(Move move, Pokemon defender) {
        if (move.isStatus()) return 0;
        
        int attackStat = move.isSpecial() ? specialAttack : attack;
        int defenseStat = move.isSpecial() ? defender.getSpecialDefense() : defender.getDefense();
        
        double stab = (move.getType() == type1 || move.getType() == type2) ? 1.5 : 1.0;
        
        double effectiveness1 = Type.getEffectiveness(move.getType(), defender.getType1());
        double effectiveness2 = (defender.getType2() != null) ? 
                                 Type.getEffectiveness(move.getType(), defender.getType2()) : 1.0;
        double effectiveness = effectiveness1 * effectiveness2;
        
        double randomFactor = 0.85 + (0.15 * random.nextDouble());
        
        double damage = ((2 * level / 5 + 2) * move.getPower() * attackStat / defenseStat / 50 + 2) * 
                        stab * effectiveness * randomFactor;
        
        return (int) Math.max(1, damage);
    }

    public String getName() {
        return name;
    }

    public Type getType1() {
        return type1;
    }

    public Type getType2() {
        return type2;
    }

    public String getType() {
        if (type2 == null) {
            return type1.getChineseName();
        }
        return type1.getChineseName() + "/" + type2.getChineseName();
    }

    public int getLevel() {
        return level;
    }

    public int getExp() {
        return exp;
    }

    public int getExpToNextLevel() {
        return expToNextLevel;
    }

    public int getMaxHp() {
        return maxHp;
    }

    public int getCurrentHp() {
        return currentHp;
    }

    public int getAttack() {
        return attack;
    }

    public int getDefense() {
        return defense;
    }

    public int getSpecialAttack() {
        return specialAttack;
    }

    public int getSpecialDefense() {
        return specialDefense;
    }

    public int getSpeed() {
        return speed;
    }

    public List<Move> getMoves() {
        return moves;
    }

    public StatusEffect getPrimaryStatus() {
        return primaryStatus;
    }

    public StatusEffect getSecondaryStatus() {
        return secondaryStatus;
    }

    public void setLevel(int level) {
        this.level = level;
        calculateStats();
        this.currentHp = maxHp;
        calculateExpToNextLevel();
    }

    public void setCurrentHp(int currentHp) {
        this.currentHp = Math.max(0, Math.min(maxHp, currentHp));
    }
}