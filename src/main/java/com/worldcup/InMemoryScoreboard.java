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

  @Override
  public void startMatch(String homeTeam, String awayTeam) {
    lock.writeLock().lock();
    try {
      for (Match match : matches) {
        if (match.getHomeTeam().equals(homeTeam) || match.getAwayTeam().equals(homeTeam) ||
            match.getHomeTeam().equals(awayTeam) || match.getAwayTeam().equals(awayTeam)) {
          throw new ScoreboardException(ErrorCode.TEAM_ALREADY_PLAYING,
              "One or both teams are already playing a match");
        }
      }
      matches.add(new Match(homeTeam, awayTeam));
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public void updateScore(String homeTeam, int homeScore, int awayScore) {
    lock.writeLock().lock();
    try {
      for (Match match : matches) {
        if (match.getHomeTeam().equals(homeTeam)) {
          match.updateScore(homeScore, awayScore);
          return;
        }
      }
      throw new ScoreboardException(ErrorCode.MATCH_NOT_FOUND, "Match not found");
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public void finishMatch(String homeTeam) {
    lock.writeLock().lock();
    try {
      matches.removeIf(match -> match.getHomeTeam().equals(homeTeam));
    } finally {
      lock.writeLock().unlock();
    }
  }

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
