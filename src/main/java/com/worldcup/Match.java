package com.worldcup;

import com.worldcup.exception.ScoreboardException;
import com.worldcup.exception.ScoreboardException.ErrorCode;

public class Match {

  private final String homeTeam;
  private final String awayTeam;
  private int homeScore;
  private int awayScore;
  private final long startTime;

  public Match(String homeTeam, String awayTeam) {
    if (homeTeam == null || awayTeam == null || homeTeam.isEmpty() || awayTeam.isEmpty()) {
      throw new ScoreboardException(ErrorCode.ILLEGAL_TEAM_NAME,
          "One or both teams are already playing a match");
    }
    this.homeTeam = homeTeam;
    this.awayTeam = awayTeam;
    this.homeScore = 0;
    this.awayScore = 0;
    this.startTime = System.nanoTime();
  }

  public String getHomeTeam() {
    return homeTeam;
  }

  public String getAwayTeam() {
    return awayTeam;
  }

  public int getHomeScore() {
    return homeScore;
  }

  public int getAwayScore() {
    return awayScore;
  }

  public long getStartTime() {
    return startTime;
  }

  public int getTotalScore() {
    return homeScore + awayScore;
  }

  public void updateScore(int homeScore, int awayScore) {
    if (homeScore < 0 || awayScore < 0) {
      throw new ScoreboardException(ErrorCode.ILLEGAL_SCORE, "Scores cannot be negative");
    }
    this.homeScore = homeScore;
    this.awayScore = awayScore;
  }

  public boolean isTeamPlaying(String team) {
    return homeTeam.equals(team) || awayTeam.equals(team);
  }

  public boolean doesMatchExists(String team) {
    return homeTeam.equals(team);
  }

}
