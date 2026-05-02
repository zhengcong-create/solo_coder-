package com.pokemon.model;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private List<Pokemon> team;
    private int money;
    private int badges;
    private int winStreak;
    private int totalWins;
    private int totalLosses;

    public Player(String name) {
        this.name = name;
        this.team = new ArrayList<>();
        this.money = 1000;
        this.badges = 0;
        this.winStreak = 0;
        this.totalWins = 0;
        this.totalLosses = 0;
    }

    public boolean addPokemon(Pokemon pokemon) {
        if (team.size() < 6) {
            team.add(pokemon);
            return true;
        }
        return false;
    }

    public boolean removePokemon(int index) {
        if (index >= 0 && index < team.size() && team.size() > 1) {
            team.remove(index);
            return true;
        }
        return false;
    }

    public Pokemon getPokemon(int index) {
        if (index >= 0 && index < team.size()) {
            return team.get(index);
        }
        return null;
    }

    public void healAllPokemon() {
        for (Pokemon pokemon : team) {
            pokemon.fullHeal();
        }
    }

    public boolean hasAlivePokemon() {
        for (Pokemon pokemon : team) {
            if (!pokemon.isFainted()) {
                return true;
            }
        }
        return false;
    }

    public Pokemon getFirstAlivePokemon() {
        for (Pokemon pokemon : team) {
            if (!pokemon.isFainted()) {
                return pokemon;
            }
        }
        return null;
    }

    public void addMoney(int amount) {
        money += amount;
    }

    public boolean spendMoney(int amount) {
        if (money >= amount) {
            money -= amount;
            return true;
        }
        return false;
    }

    public void recordWin(int moneyWon) {
        winStreak++;
        totalWins++;
        addMoney(moneyWon);
    }

    public void recordLoss() {
        winStreak = 0;
        totalLosses++;
    }

    public String getName() {
        return name;
    }

    public List<Pokemon> getTeam() {
        return team;
    }

    public int getMoney() {
        return money;
    }

    public int getBadges() {
        return badges;
    }

    public int getWinStreak() {
        return winStreak;
    }

    public int getTotalWins() {
        return totalWins;
    }

    public int getTotalLosses() {
        return totalLosses;
    }

    public void setBadges(int badges) {
        this.badges = badges;
    }

    public void setTeam(List<Pokemon> team) {
        this.team = team;
    }
}