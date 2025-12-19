// java
package org.rosterleague.common;

import java.io.Serial;
import java.io.Serializable;

public class MatchDetails implements Serializable {
    @Serial
    private static final long serialVersionUID = 4873920157261943721L;

    private final String id;
    private final String homeTeamId;
    private final String awayTeamId;
    private final int homeScore;
    private final int awayScore;

    public MatchDetails(String id, String homeTeamId, String awayTeamId, int homeScore, int awayScore) {
        this.id = id;
        this.homeTeamId = homeTeamId;
        this.awayTeamId = awayTeamId;
        this.homeScore = homeScore;
        this.awayScore = awayScore;
    }

    public String getId() {
        return id;
    }

    public String getHomeTeamId() {
        return homeTeamId;
    }

    public String getAwayTeamId() {
        return awayTeamId;
    }

    public Integer getHomeScore() {
        return homeScore;
    }

    public Integer getAwayScore() {
        return awayScore;
    }

    @Override
    public String toString() {
        return id + " " + homeTeamId + " vs " + awayTeamId + " " + homeScore + "-" + awayScore;
    }
}
