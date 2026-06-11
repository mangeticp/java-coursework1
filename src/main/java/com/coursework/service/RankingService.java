package com.coursework.service;

import com.coursework.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class RankingService {

    private final GameDataManager dataManager;

    public RankingService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    /** Top X players by win rate (minimum 5 matches). Ties broken by level. */
    public List<Player> getTopPlayersByWinRate(int topX) {
        return dataManager.getAllPlayers().stream()
                .filter(p -> p.getMatchesPlayed() >= 5)
                .sorted((a, b) -> {
                    int cmp = Double.compare(b.getWinRate(), a.getWinRate());
                    if (cmp != 0) return cmp;
                    return Integer.compare(b.getLevel(), a.getLevel());
                })
                .limit(topX)
                .collect(Collectors.toList());
    }

    /** Top X players by level. Ties broken by name alphabetically. */
    public List<Player> getTopPlayersByLevel(int topX) {
        return dataManager.getAllPlayers().stream()
                .sorted((a, b) -> {
                    int cmp = Integer.compare(b.getLevel(), a.getLevel());
                    if (cmp != 0) return cmp;
                    return a.getName().compareTo(b.getName());
                })
                .limit(topX)
                .collect(Collectors.toList());
    }

    /** Top X players by number of matches. Ties broken by win rate. */
    public List<Player> getTopPlayersByMatches(int topX) {
        return dataManager.getAllPlayers().stream()
                .sorted((a, b) -> {
                    int cmp = Integer.compare(b.getMatchesPlayed(), a.getMatchesPlayed());
                    if (cmp != 0) return cmp;
                    return Double.compare(b.getWinRate(), a.getWinRate());
                })
                .limit(topX)
                .collect(Collectors.toList());
    }

    /**
     * Custom score ranking: winRate * 0.5 + level * 10 + matchesPlayed * 2
     * Ties broken by name alphabetically.
     */
    public List<Player> getTopPlayersByCustomScore(int topX) {
        return dataManager.getAllPlayers().stream()
                .sorted((a, b) -> {
                    double scoreA = a.getWinRate() * 0.5 + a.getLevel() * 10 + a.getMatchesPlayed() * 2;
                    double scoreB = b.getWinRate() * 0.5 + b.getLevel() * 10 + b.getMatchesPlayed() * 2;
                    int cmp = Double.compare(scoreB, scoreA);
                    if (cmp != 0) return cmp;
                    return a.getName().compareTo(b.getName());
                })
                .limit(topX)
                .collect(Collectors.toList());
    }

    /**
     * Equipment ranking by custom score.
     * Formula: usageCount * 0.4 + totalStatBonus * 0.3 + winRateContribution * 0.3
     */
    public List<Equipment> getEquipmentRanking() {
        return dataManager.getAllEquipment().stream()
                .sorted((a, b) -> Double.compare(b.calculateScore(), a.calculateScore()))
                .collect(Collectors.toList());
    }

    /** Equipment ranking by usage count only. */
    public List<Equipment> getEquipmentByUsage() {
        return dataManager.getAllEquipment().stream()
                .sorted((a, b) -> Integer.compare(b.getUsageCount(), a.getUsageCount()))
                .collect(Collectors.toList());
    }
}
