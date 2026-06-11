package com.coursework.model;

import java.util.ArrayList;
import java.util.List;

public class Player extends Person {

    private int level;
    private double winRate;
    private int matchesPlayed;
    private List<Hero> ownedHeroes;
    private String teamId;

    public Player() {
        super();
        this.ownedHeroes = new ArrayList<>();
        this.level = 1;
        this.matchesPlayed = 0;
        this.winRate = 0.0;
    }

    public Player(String id, String name, String email, String teamId) {
        super(id, name, email);
        this.teamId = teamId;
        this.ownedHeroes = new ArrayList<>();
        this.level = 1;
        this.matchesPlayed = 0;
        this.winRate = 0.0;
    }

    public Player(String id, String name, String email, String teamId, int level, int matchesPlayed, double winRate) {
        super(id, name, email);
        this.teamId = teamId;
        this.ownedHeroes = new ArrayList<>();
        this.level = level;
        this.matchesPlayed = matchesPlayed;
        this.winRate = winRate;
    }

    public int getLevel() { return level; }
    public void setLevel(int level) { this.level = level; }
    public double getWinRate() { return winRate; }
    public void setWinRate(double winRate) { this.winRate = winRate; }
    public int getMatchesPlayed() { return matchesPlayed; }
    public void setMatchesPlayed(int matchesPlayed) { this.matchesPlayed = matchesPlayed; }
    public List<Hero> getOwnedHeroes() { return ownedHeroes; }
    public void setOwnedHeroes(List<Hero> ownedHeroes) { this.ownedHeroes = ownedHeroes; }
    public String getTeamId() { return teamId; }
    public void setTeamId(String teamId) { this.teamId = teamId; }

    public void addHero(Hero hero) {
        if (!ownedHeroes.contains(hero)) {
            ownedHeroes.add(hero);
        }
    }

    public void removeHero(String heroId) {
        ownedHeroes.removeIf(h -> h.getId().equals(heroId));
    }

    public void recordMatch(boolean won) {
        matchesPlayed++;
        if (won) {
            winRate = ((winRate * (matchesPlayed - 1)) + 100.0) / matchesPlayed;
        } else {
            winRate = (winRate * (matchesPlayed - 1)) / matchesPlayed;
        }
    }

    @Override
    public String getRole() { return "Player"; }

    @Override
    public String getPermissionLevel() { return "VIEW_OWN"; }

    @Override
    public String generateReport() {
        return String.format("Player %s (Lv.%d) | Win Rate: %.1f%% | Matches: %d | Heroes: %d | Team: %s",
                getName(), level, winRate, matchesPlayed, ownedHeroes.size(), teamId);
    }

    @Override
    public String toString() {
        return getName() + " (Lv." + level + ") WinRate:" + String.format("%.1f%%", winRate);
    }

    public String toDataString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getId()).append(",").append(getName()).append(",").append(getEmail()).append(",")
          .append(teamId).append(",").append(level).append(",").append(matchesPlayed).append(",")
          .append(String.format("%.2f", winRate));
        for (Hero h : ownedHeroes) {
            sb.append(",").append(h.getId());
        }
        return sb.toString();
    }
}
