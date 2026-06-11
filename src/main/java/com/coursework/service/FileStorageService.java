package com.coursework.service;

import com.coursework.model.*;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.time.LocalDate;
import java.util.*;

public class FileStorageService {

    private static final String DATA_DIR = "data";

    public FileStorageService() {
        try {
            Files.createDirectories(Paths.get(DATA_DIR));
        } catch (IOException e) {
            System.err.println("Warning: Could not create data directory: " + e.getMessage());
        }
    }

    public void savePlayers(List<Player> players) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,name,email,teamId,level,matchesPlayed,winRate,heroIds");
        for (Player p : players) {
            lines.add(p.toDataString());
        }
        Files.write(Paths.get(DATA_DIR, "players.txt"), lines, StandardCharsets.UTF_8);
    }

    public List<String[]> loadPlayers() throws IOException {
        return loadFile("players.txt");
    }

    public void saveHeroes(List<Hero> heroes) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,name,heroType,attack,defense,hp,speed,equipmentIds");
        for (Hero h : heroes) {
            lines.add(h.toDataString());
        }
        Files.write(Paths.get(DATA_DIR, "heroes.txt"), lines, StandardCharsets.UTF_8);
    }

    public List<String[]> loadHeroes() throws IOException {
        return loadFile("heroes.txt");
    }

    public void saveEquipment(List<Equipment> equipment) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,name,equipmentType,attackBonus,defenseBonus,hpBonus,speedBonus,usageCount,winRateContribution");
        for (Equipment e : equipment) {
            lines.add(e.toDataString());
        }
        Files.write(Paths.get(DATA_DIR, "equipment.txt"), lines, StandardCharsets.UTF_8);
    }

    public List<String[]> loadEquipment() throws IOException {
        return loadFile("equipment.txt");
    }

    public void saveTeams(List<Team> teams) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,name,totalMatches,wins,playerIds");
        for (Team t : teams) {
            lines.add(t.toDataString());
        }
        Files.write(Paths.get(DATA_DIR, "teams.txt"), lines, StandardCharsets.UTF_8);
    }

    public List<String[]> loadTeams() throws IOException {
        return loadFile("teams.txt");
    }

    public void saveMatches(List<MatchRecord> matches) throws IOException {
        List<String> lines = new ArrayList<>();
        lines.add("id,date,team1Id,team2Id,result,winningTeamId,mvpPlayerId,team1Heroes,team2Heroes");
        for (MatchRecord m : matches) {
            lines.add(m.toDataString());
        }
        Files.write(Paths.get(DATA_DIR, "matches.txt"), lines, StandardCharsets.UTF_8);
    }

    public List<String[]> loadMatches() throws IOException {
        return loadFile("matches.txt");
    }

    private List<String[]> loadFile(String fileName) throws IOException {
        Path path = Paths.get(DATA_DIR, fileName);
        if (!Files.exists(path)) return new ArrayList<>();
        List<String> allLines = Files.readAllLines(path, StandardCharsets.UTF_8);
        List<String[]> result = new ArrayList<>();
        for (int i = 1; i < allLines.size(); i++) {  // skip header
            String line = allLines.get(i).trim();
            if (!line.isEmpty()) {
                result.add(line.split(",", -1));
            }
        }
        return result;
    }
}
