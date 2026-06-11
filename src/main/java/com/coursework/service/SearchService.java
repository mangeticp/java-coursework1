package com.coursework.service;

import com.coursework.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class SearchService {

    private final GameDataManager dataManager;

    public SearchService(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public List<Player> searchPlayersByKeyword(String keyword) {
        String kw = keyword.toLowerCase().trim();
        return dataManager.getAllPlayers().stream()
                .filter(p -> p.getId().toLowerCase().contains(kw)
                        || p.getName().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    public Player searchPlayerById(String id) {
        return dataManager.getAllPlayers().stream()
                .filter(p -> p.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public List<Hero> searchHeroesByKeyword(String keyword) {
        String kw = keyword.toLowerCase().trim();
        return dataManager.getAllHeroes().stream()
                .filter(h -> h.getId().toLowerCase().contains(kw)
                        || h.getName().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    public Hero searchHeroByName(String name) {
        return dataManager.getAllHeroes().stream()
                .filter(h -> h.getName().equalsIgnoreCase(name))
                .findFirst()
                .orElse(null);
    }

    public List<Team> searchTeamsByKeyword(String keyword) {
        String kw = keyword.toLowerCase().trim();
        return dataManager.getAllTeams().stream()
                .filter(t -> t.getId().toLowerCase().contains(kw)
                        || t.getName().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }

    public Team searchTeamById(String id) {
        return dataManager.getAllTeams().stream()
                .filter(t -> t.getId().equalsIgnoreCase(id))
                .findFirst()
                .orElse(null);
    }

    public List<MatchRecord> searchMatchesByPlayer(String playerId) {
        return dataManager.getAllMatches().stream()
                .filter(m -> m.getMvpPlayerId() != null && m.getMvpPlayerId().equals(playerId))
                .collect(Collectors.toList());
    }

    public List<MatchRecord> searchMatchesByTeam(String teamId) {
        return dataManager.getAllMatches().stream()
                .filter(m -> m.getTeam1Id().equals(teamId) || m.getTeam2Id().equals(teamId))
                .collect(Collectors.toList());
    }
}
