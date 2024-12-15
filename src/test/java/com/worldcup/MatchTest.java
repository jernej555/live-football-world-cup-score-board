package com.worldcup;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MatchTest {

  @Test
  void getHomeTeam() {
    Match match = new Match("Slovenia", "Austria");
    String homeTeam = match.getHomeTeam();

    assertEquals("Slovenia", homeTeam);
  }

  @Test
  void getAwayTeam() {
    Match match = new Match("Slovenia", "Austria");
    String homeTeam = match.getAwayTeam();

    assertEquals("Austria", homeTeam);
  }

  @Test
  void getHomeScore() {
    Match match = new Match("Slovenia", "Austria");
    final int homeScore = match.getHomeScore();

    assertEquals(0, homeScore);
  }

  @Test
  void getAwayScore() {
    Match match = new Match("Slovenia", "Austria");
    final int awayScore = match.getAwayScore();

    assertEquals(0, awayScore);
  }


  @Test
  void getTotalScore() {
    Match match = new Match("Slovenia", "Austria");

    match.updateScore(1, 0);

    assertEquals(1, match.getTotalScore());
  }

  @Test
  void updateScore() {
    Match match = new Match("Slovenia", "Austria");

    match.updateScore(1, 0);

    assertEquals(1, match.getHomeScore());
    assertEquals(0, match.getAwayScore());
  }
}