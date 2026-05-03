package com.pokemon.model;

import java.util.ArrayList;
import java.util.List;

public class Trainer {
    private String name;
    private String title;
    private List<Pokemon> team;
    private int money;
    private int difficulty;
    private String aiType;

    public Trainer(String name, String title, int difficulty, String aiType) {
        this.name = name;
        this.title = title;
        this.team = new ArrayList<>();
        this.difficulty = difficulty;
        this.aiType = aiType;
        this.money = calculatePrizeMoney();
    }

    private int calculatePrizeMoney() {
        switch (difficulty) {
            case 1: return 500;
            case 2: return 1000;
            case 3: return 2000;
            case 4: return 5000;
            default: return 1000;
        }
    }

    public void addPokemon(Pokemon pokemon) {
        if (team.size() < 6) {
            team.add(pokemon);
        }
    }

    public void removePokemon(int index) {
        if (index >= 0 && index < team.size()) {
            team.remove(index);
        }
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

    public Move chooseMove(Pokemon attacker, Pokemon defender) {
        List<Move> moves = attacker.getMoves();
        if (moves.isEmpty()) {
            return null;
        }

        List<Move> availableMoves = new ArrayList<>();
        for (Move move : moves) {
            if (move.getPp() > 0) {
                availableMoves.add(move);
            }
        }

        if (availableMoves.isEmpty()) {
            return null;
        }

        switch (aiType) {
            case "random":
                return chooseRandomMove(availableMoves);
            case "aggressive":
                return chooseAggressiveMove(availableMoves, attacker, defender);
            case "defensive":
                return chooseDefensiveMove(availableMoves, attacker, defender);
            case "smart":
                return chooseSmartMove(availableMoves, attacker, defender);
            case "expert":
                return chooseExpertMove(availableMoves, attacker, defender);
            default:
                return chooseRandomMove(availableMoves);
        }
    }

    private Move chooseRandomMove(List<Move> moves) {
        return moves.get((int) (Math.random() * moves.size()));
    }

    private Move chooseAggressiveMove(List<Move> moves, Pokemon attacker, Pokemon defender) {
        Move bestMove = null;
        int bestScore = -1;

        for (Move move : moves) {
            if (move.isStatus()) continue;

            int score = move.getPower();
            if (move.getType() == attacker.getType1() || move.getType() == attacker.getType2()) {
                score *= 1.5;
            }

            double effectiveness = Type.getEffectiveness(move.getType(), defender.getType1());
            if (defender.getType2() != null) {
                effectiveness *= Type.getEffectiveness(move.getType(), defender.getType2());
            }
            score *= effectiveness;

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }

        return bestMove != null ? bestMove : chooseRandomMove(moves);
    }

    private Move chooseDefensiveMove(List<Move> moves, Pokemon attacker, Pokemon defender) {
        for (Move move : moves) {
            if (move.isStatus()) {
                return move;
            }
        }
        return chooseAggressiveMove(moves, attacker, defender);
    }

    private Move chooseSmartMove(List<Move> moves, Pokemon attacker, Pokemon defender) {
        if (attacker.getCurrentHp() < attacker.getMaxHp() * 0.3) {
            return chooseDefensiveMove(moves, attacker, defender);
        }
        
        double hpRatio = (double) defender.getCurrentHp() / defender.getMaxHp();
        if (hpRatio < 0.3) {
            return chooseAggressiveMove(moves, attacker, defender);
        }

        if (Math.random() < 0.3) {
            return chooseRandomMove(moves);
        }
        
        return chooseAggressiveMove(moves, attacker, defender);
    }

    private Move chooseExpertMove(List<Move> moves, Pokemon attacker, Pokemon defender) {
        Move bestMove = null;
        double bestScore = -1;

        for (Move move : moves) {
            if (move.getPp() <= 0) continue;

            double score = 0;
            
            if (move.isStatus()) {
                if (attacker.getCurrentHp() < attacker.getMaxHp() * 0.5) {
                    score = 50;
                } else {
                    score = 10;
                }
            } else {
                score = move.getPower() * (move.getAccuracy() / 100.0);
                
                if (move.getType() == attacker.getType1() || move.getType() == attacker.getType2()) {
                    score *= 1.5;
                }

                double effectiveness = Type.getEffectiveness(move.getType(), defender.getType1());
                if (defender.getType2() != null) {
                    effectiveness *= Type.getEffectiveness(move.getType(), defender.getType2());
                }
                score *= effectiveness;

                if (move.isSpecial()) {
                    double atkRatio = (double) attacker.getSpecialAttack() / defender.getSpecialDefense();
                    score *= Math.max(0.5, atkRatio);
                } else {
                    double atkRatio = (double) attacker.getAttack() / defender.getDefense();
                    score *= Math.max(0.5, atkRatio);
                }
            }

            if (score > bestScore) {
                bestScore = score;
                bestMove = move;
            }
        }

        if (Math.random() < 0.1 && moves.size() > 1) {
            List<Move> otherMoves = new ArrayList<>(moves);
            otherMoves.remove(bestMove);
            return otherMoves.get((int) (Math.random() * otherMoves.size()));
        }

        return bestMove != null ? bestMove : moves.get(0);
    }

    public String getName() {
        return name;
    }

    public String getTitle() {
        return title;
    }

    public List<Pokemon> getTeam() {
        return team;
    }

    public int getMoney() {
        return money;
    }

    public int getDifficulty() {
        return difficulty;
    }

    public String getAiType() {
        return aiType;
    }

    public void setMoney(int money) {
        this.money = money;
    }
}