package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

public class LeaderboardEntryDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 143219036888658980L;
    private String teamId;
    private String teamName;
    private List<PlayerDetails> players;
    private Integer totalPoints;


    public LeaderboardEntryDetails(String teamId, String teamName, List<PlayerDetails> players, Integer totalPoints) {
        this.teamId = teamId;
        this.teamName = teamName;
        this.players = players;
        this.totalPoints = totalPoints;
    }

    public String getTeamId() {
        return teamId;
    }

    public String getTeamName() {
        return teamName;
    }

    public List<PlayerDetails> getPlayers() {
        return players;
    }

    public Integer getTotalPoints() {
        return totalPoints;
    }

    @Override
    public String toString() {
        return teamName + " (" + teamId + ") - Points: " + totalPoints + ", Players: " + players;
    }
}
