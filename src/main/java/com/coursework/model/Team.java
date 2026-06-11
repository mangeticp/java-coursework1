package com.coursework.model;

import java.util.ArrayList;
import java.util.List;

public class Team implements Reportable, Persistable {

    private String id;
    private String name;
    private List<Player> members;
    private int totalMatches;
    private int wins;

    public Team() {
        this.members = new ArrayList<>();
    }

    public Team(String id, String name) {
        this.id = id;
        this.name = name;
        this.members = new ArrayList<>();
        this.totalMatches = 0;
        this.wins = 0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public List<Player> getMembers() { return members; }
    public void setMembers(List<Player> members) { this.members = members; }
    public int getTotalMatches() { return totalMatches; }
    public void setTotalMatches(int totalMatches) { this.totalMatches = totalMatches; }
    public int getWins() { return wins; }
    public void setWins(int wins) { this.wins = wins; }

    public double getWinRate() {
        return totalMatches > 0 ? (double) wins / totalMatches * 100.0 : 0.0;
    }

    public double getAverageLevel() {
        return members.stream().mapToInt(Player::getLevel).average().orElse(0.0);
    }

    public void addMember(Player player) {
        if (!members.contains(player)) {
            members.add(player);
            player.setTeamId(this.id);
        }
    }

    public boolean removeMember(String playerId) {
        return members.removeIf(p -> p.getId().equals(playerId));
    }

    public Player getTopPlayer() {
        return members.stream()
                .max((a, b) -> {
                    int cmp = Double.compare(a.getWinRate(), b.getWinRate());
                    if (cmp != 0) return cmp;
                    return Integer.compare(a.getLevel(), b.getLevel());
                })
                .orElse(null);
    }

    @Override
    public String generateReport() {
        return String.format("Team %s (%s) | Members: %d | Avg Lv: %.1f | Matches: %d | Win Rate: %.1f%% | Top: %s",
                name, id, members.size(), getAverageLevel(), totalMatches, getWinRate(),
                getTopPlayer() != null ? getTopPlayer().getName() : "N/A");
    }

    @Override
    public String toDataString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",").append(name).append(",").append(totalMatches).append(",").append(wins);
        for (Player p : members) {
            sb.append(",").append(p.getId());
        }
        return sb.toString();
    }

    @Override
    public String getFileName() { return "teams"; }

    @Override
    public String toString() { return name; }
}
