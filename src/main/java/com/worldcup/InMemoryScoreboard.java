package com.worldcup;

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
          throw new IllegalArgumentException("One or both teams are already playing a match");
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
      throw new IllegalArgumentException("Match not found");
    } finally {
      lock.writeLock().unlock();
    }
  }

  @Override
  public void finishMatch(String homeTeam) {

  }

  @Override
  public List<Match> getSummary() {
    return null;
  }
}
