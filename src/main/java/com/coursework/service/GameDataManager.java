
package com.coursework.service;

import com.coursework.model.*;
import java.util.*;
import java.util.stream.Collectors;

public class GameDataManager {

    private final Map<String, Player> players = new LinkedHashMap<>();
    private final Map<String, Hero> heroes = new LinkedHashMap<>();
    private final Map<String, Equipment> equipment = new LinkedHashMap<>();
    private final Map<String, Team> teams = new LinkedHashMap<>();
    private final Map<String, MatchRecord> matches = new LinkedHashMap<>();

    private final AuthenticationService authService;
    private final SearchService searchService;
    private final RankingService rankingService;
    private final FileStorageService fileStorageService;

    public GameDataManager() {
        this.authService = new AuthenticationService();
        this.searchService = new SearchService(this);
        this.rankingService = new RankingService(this);
        this.fileStorageService = new FileStorageService();
    }

    // ??? Getters for services ???
    public AuthenticationService getAuthService() { return authService; }
    public SearchService getSearchService() { return searchService; }
    public RankingService getRankingService() { return rankingService; }
    public FileStorageService getFileStorageService() { return fileStorageService; }

    // ??? Player CRUD ???
    public void addPlayer(Player player) {
        players.put(player.getId(), player);
    }

    public Player getPlayerById(String id) {
        return players.get(id);
    }

    public List<Player> getAllPlayers() {
        return new ArrayList<>(players.values());
    }

    public boolean updatePlayer(String id, Player updated) {
        if (players.containsKey(id)) {
            updated.setId(id);
            players.put(id, updated);
            return true;
        }
        return false;
    }

    public boolean deletePlayer(String id) {
        Player p = players.remove(id);
        if (p != null) {
            // Remove from team
            for (Team t : teams.values()) {
                t.removeMember(id);
            }
            return true;
        }
        return false;
    }

    // ??? Hero CRUD ???
    public void addHero(Hero hero) {
        heroes.put(hero.getId(), hero);
    }

    public Hero getHeroById(String id) {
        return heroes.get(id);
    }

    public List<Hero> getAllHeroes() {
        return new ArrayList<>(heroes.values());
    }

    public boolean updateHero(String id, Hero updated) {
        if (heroes.containsKey(id)) {
            updated.setId(id);
            heroes.put(id, updated);
            return true;
        }
        return false;
    }

    public boolean deleteHero(String id) {
        Hero removed = heroes.remove(id);
        if (removed != null) {
            // Remove from all players
            for (Player p : players.values()) {
                p.removeHero(id);
            }
            return true;
        }
        return false;
    }

    // ??? Equipment CRUD ???
    public void addEquipment(Equipment eq) {
        equipment.put(eq.getId(), eq);
    }

    public Equipment getEquipmentById(String id) {
        return equipment.get(id);
    }

    public List<Equipment> getAllEquipment() {
        return new ArrayList<>(equipment.values());
    }

    public boolean updateEquipment(String id, Equipment updated) {
        if (equipment.containsKey(id)) {
            updated.setId(id);
            equipment.put(id, updated);
            return true;
        }
        return false;
    }

    public boolean deleteEquipment(String id) {
        return equipment.remove(id) != null;
    }

    // ??? Team CRUD ???
    public void addTeam(Team team) {
        teams.put(team.getId(), team);
    }

    public Team getTeamById(String id) {
        return teams.get(id);
    }

    public List<Team> getAllTeams() {
        return new ArrayList<>(teams.values());
    }

    public boolean updateTeam(String id, Team updated) {
        if (teams.containsKey(id)) {
            updated.setId(id);
            teams.put(id, updated);
            return true;
        }
        return false;
    }

    public boolean deleteTeam(String id) {
        Team removed = teams.remove(id);
        if (removed != null) {
            // Clear teamId from members
            for (Player p : removed.getMembers()) {
                p.setTeamId(null);
            }
            return true;
        }
        return false;
    }

    // ??? MatchRecord CRUD ???
    public void addMatch(MatchRecord match) {
        matches.put(match.getId(), match);
    }

    public MatchRecord getMatchById(String id) {
        return matches.get(id);
    }

    public List<MatchRecord> getAllMatches() {
        return new ArrayList<>(matches.values());
    }

    public List<MatchRecord> getRecentMatches(int n) {
        List<MatchRecord> list = new ArrayList<>(matches.values());
        Collections.reverse(list);
        return list.stream().limit(n).collect(Collectors.toList());
    }

    public boolean deleteMatch(String id) {
        return matches.remove(id) != null;
    }

    // ??? Save / Load ???
    public void saveToFile() {
        try {
            fileStorageService.savePlayers(getAllPlayers());
            fileStorageService.saveHeroes(getAllHeroes());
            fileStorageService.saveEquipment(getAllEquipment());
            fileStorageService.saveTeams(getAllTeams());
            fileStorageService.saveMatches(getAllMatches());
            System.out.println("Data saved successfully.");
        } catch (Exception e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public boolean loadFromFile() {
        try {
            List<String[]> playerData = fileStorageService.loadPlayers();
            if (!playerData.isEmpty()) {
                // Clear existing and reload
                players.clear();
                heroes.clear();
                equipment.clear();
                teams.clear();
                matches.clear();

                // Load equipment first
                for (String[] row : fileStorageService.loadEquipment()) {
                    Equipment eq = new Equipment(row[0], row[1], EquipmentType.valueOf(row[2]),
                            Integer.parseInt(row[3]), Integer.parseInt(row[4]),
                            Integer.parseInt(row[5]), Integer.parseInt(row[6]));
                    eq.setUsageCount(Integer.parseInt(row[7]));
                    eq.setWinRateContribution(Double.parseDouble(row[8]));
                    equipment.put(eq.getId(), eq);
                }

                // Load heroes
                for (String[] row : fileStorageService.loadHeroes()) {
                    Hero h = new Hero(row[0], row[1], HeroType.valueOf(row[2]),
                            Integer.parseInt(row[3]), Integer.parseInt(row[4]),
                            Integer.parseInt(row[5]), Integer.parseInt(row[6]));
                    // Link equipment
                    for (int i = 7; i < row.length && !row[i].isEmpty(); i++) {
                        Equipment eq = equipment.get(row[i]);
                        if (eq != null) h.addCompatibleEquipment(eq);
                    }
                    heroes.put(h.getId(), h);
                }

                // Load teams
                for (String[] row : fileStorageService.loadTeams()) {
                    Team t = new Team(row[0], row[1]);
                    t.setTotalMatches(Integer.parseInt(row[2]));
                    t.setWins(Integer.parseInt(row[3]));
                    teams.put(t.getId(), t);
                }

                // Load players
                for (String[] row : playerData) {
                    Player p = new Player(row[0], row[1], row[2], row[3],
                            Integer.parseInt(row[4]), Integer.parseInt(row[5]),
                            Double.parseDouble(row[6]));
                    // Link heroes
                    for (int i = 7; i < row.length && !row[i].isEmpty(); i++) {
                        Hero h = heroes.get(row[i]);
                        if (h != null) p.addHero(h);
                    }
                    players.put(p.getId(), p);

                    // Add to team
                    Team team = teams.get(p.getTeamId());
                    if (team != null) team.addMember(p);
                }

                // Load matches
                for (String[] row : fileStorageService.loadMatches()) {
                    MatchRecord m = new MatchRecord(
                            row[0],
                            java.time.LocalDate.parse(row[1]),
                            row[2],
                            row[3],
                            Arrays.asList(row.length > 7 ? row[7].split(";") : new String[0]),
                            Arrays.asList(row.length > 8 ? row[8].split(";") : new String[0]),
                            MatchResult.valueOf(row[4]),
                            row[5].isEmpty() ? null : row[5],
                            row[6].isEmpty() ? null : row[6]);
                    matches.put(m.getId(), m);
                }

                // Restore accounts
                setupAccounts();
                System.out.println("Data loaded successfully.");
                return true;
            }
        } catch (Exception e) {
            System.out.println("No saved data found or error loading: " + e.getMessage());
        }
        return false;
    }

    private void setupAccounts() {
        authService.setupDefaultAccounts();
        for (Player p : players.values()) {
            authService.registerPlayerUser(p, "pass123");
        }
    }
}
