package com.worldcup;

import com.worldcup.exception.ScoreboardException;
import com.worldcup.exception.ScoreboardException.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class InMemoryScoreboard implements Scoreboard {

  private final List<Match> matches = new ArrayList<>();
  private final ReadWriteLock lock = new ReentrantReadWriteLock();

  /**
   * Starts a new match with the given teams.
   * @param homeTeam  the name of the home team.
   * @param awayTeam the name of the away team.
   * @throws ScoreboardException if one or both teams are already playing a match or if the team names are invalid.
   */
  @Override
  public void startMatch(String homeTeam, String awayTeam) {
    lock.writeLock().lock();
    try {
      for (Match match : matches) {
        if (match.isTeamPlaying(homeTeam) || match.isTeamPlaying(awayTeam)) {
          throw new ScoreboardException(ErrorCode.TEAM_ALREADY_PLAYING,
              "One or both teams are already playing a match");
        }
      }
      matches.add(new Match(homeTeam, awayTeam));
    } finally {
      lock.writeLock().unlock();
    }
  }

  /**
   * Updates the score of the match with the given home team.
   * @param homeTeam the name of the home team.
   * @param homeScore the new score for the home team.
   * @param awayScore the new score for the away team.
   * @throws ScoreboardException if match is not found or any of provided scores are invalid
   */
  @Override
  public void updateScore(String homeTeam, int homeScore, int awayScore) {
    lock.writeLock().lock();
    try {
      for (Match match : matches) {
        if (match.doesMatchExists(homeTeam)) {
          match.updateScore(homeScore, awayScore);
          return;
        }
      }
      throw new ScoreboardException(ErrorCode.MATCH_NOT_FOUND, "Match not found");
    } finally {
      lock.writeLock().unlock();
    }
  }

  /**
   * Removes the match with the given home team from the scoreboard (if match exists).
   * @param homeTeam the name of the home team.
   */
  @Override
  public void finishMatch(String homeTeam) {
    lock.writeLock().lock();
    try {
      matches.removeIf(match -> match.getHomeTeam().equals(homeTeam));
    } finally {
      lock.writeLock().unlock();
    }
  }

  /**
   * Returns list of ongoing games with their scores
   * @return List of ongoing games
   */
  @Override
  public List<Match> getSummary() {
    lock.readLock().lock();
    try {
      List<Match> sortedMatches = new ArrayList<>(matches);
      sortedMatches.sort((m1, m2) -> {
        int scoreComparison = Integer.compare(m2.getTotalScore(), m1.getTotalScore());
        if (scoreComparison != 0) {
          return scoreComparison;
        }
        return Long.compare(m2.getStartTime(), m1.getStartTime());
      });
      return sortedMatches;
    } finally {
      lock.readLock().unlock();
    }
  }
}
