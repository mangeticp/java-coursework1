package com.coursework.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class MatchRecord implements Reportable, Persistable {

    private String id;
    private LocalDate date;
    private String team1Id;
    private String team2Id;
    private List<String> team1HeroIds;
    private List<String> team2HeroIds;
    private MatchResult result;
    private String winningTeamId;
    private String mvpPlayerId;

    public MatchRecord() {
        this.team1HeroIds = new ArrayList<>();
        this.team2HeroIds = new ArrayList<>();
    }

    public MatchRecord(String id, LocalDate date, String team1Id, String team2Id,
                       List<String> team1HeroIds, List<String> team2HeroIds,
                       MatchResult result, String winningTeamId, String mvpPlayerId) {
        this.id = id;
        this.date = date;
        this.team1Id = team1Id;
        this.team2Id = team2Id;
        this.team1HeroIds = new ArrayList<>(team1HeroIds);
        this.team2HeroIds = new ArrayList<>(team2HeroIds);
        this.result = result;
        this.winningTeamId = winningTeamId;
        this.mvpPlayerId = mvpPlayerId;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }
    public String getTeam1Id() { return team1Id; }
    public void setTeam1Id(String team1Id) { this.team1Id = team1Id; }
    public String getTeam2Id() { return team2Id; }
    public void setTeam2Id(String team2Id) { this.team2Id = team2Id; }
    public List<String> getTeam1HeroIds() { return team1HeroIds; }
    public void setTeam1HeroIds(List<String> team1HeroIds) { this.team1HeroIds = team1HeroIds; }
    public List<String> getTeam2HeroIds() { return team2HeroIds; }
    public void setTeam2HeroIds(List<String> team2HeroIds) { this.team2HeroIds = team2HeroIds; }
    public MatchResult getResult() { return result; }
    public void setResult(MatchResult result) { this.result = result; }
    public String getWinningTeamId() { return winningTeamId; }
    public void setWinningTeamId(String winningTeamId) { this.winningTeamId = winningTeamId; }
    public String getMvpPlayerId() { return mvpPlayerId; }
    public void setMvpPlayerId(String mvpPlayerId) { this.mvpPlayerId = mvpPlayerId; }

    public String getFormattedDate() {
        return date.format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));
    }

    @Override
    public String generateReport() {
        String winner = winningTeamId != null ? winningTeamId : "Draw";
        return String.format("Match %s | %s | %s vs %s | Result: %s | MVP: %s",
                id, getFormattedDate(), team1Id, team2Id, result, mvpPlayerId != null ? mvpPlayerId : "N/A");
    }

    @Override
    public String toDataString() {
        return String.join(",",
                id, getFormattedDate(), team1Id, team2Id, result.name(),
                winningTeamId != null ? winningTeamId : "",
                mvpPlayerId != null ? mvpPlayerId : "",
                String.join(";", team1HeroIds),
                String.join(";", team2HeroIds));
    }

    @Override
    public String getFileName() { return "matches"; }
}
