package com.worldcup;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MatchTest {

  @Test
  void givenMatch_whenFetchingHomeTeam_thenHomeTeamIsReturned() {
    Match match = new Match("Slovenia", "Austria");
    String homeTeam = match.getHomeTeam();

    assertEquals("Slovenia", homeTeam);
  }

  @Test
  void givenMatch_whenFetchingAwayTeam_thenAwayTeamIsReturned() {
    Match match = new Match("Slovenia", "Austria");
    String homeTeam = match.getAwayTeam();

    assertEquals("Austria", homeTeam);
  }

  @Test
  void givenMatch_whenFetchingHomeScore_thenHomeScoreIsReturned() {
    Match match = new Match("Slovenia", "Austria");
    final int homeScore = match.getHomeScore();

    assertEquals(0, homeScore);
  }

  @Test
  void givenMatch_whenFetchingAwayScore_thenAwayScoreIsReturned() {
    Match match = new Match("Slovenia", "Austria");
    final int awayScore = match.getAwayScore();

    assertEquals(0, awayScore);
  }

  @Test
  void givenMatch_whenFetchingTotalScore_thenTotalScoreIsReturned() {
    Match match = new Match("Slovenia", "Austria");

    match.updateScore(1, 0);

    assertEquals(1, match.getTotalScore());
  }

  @Test
  void givenMatch_whenUpdatingHomeScore_thenHomeScoreIsUpdated() {
    Match match = new Match("Slovenia", "Austria");

    match.updateScore(1, 0);

    assertEquals(1, match.getHomeScore());
    assertEquals(0, match.getAwayScore());
  }

  @Test
  void givenMatch_whenUpdatingAwayScore_thenAwayScoreIsUpdated() {
    Match match = new Match("Slovenia", "Austria");

    match.updateScore(0, 1);

    assertEquals(0, match.getHomeScore());
    assertEquals(1, match.getAwayScore());
  }

  @Test
  void givenHomeTeam_whenCheckingIfTeamIsPlaying_thenMatchIsFound() {
    Match match = new Match("Slovenia", "Austria");

    final boolean isTeamPlaying = match.isTeamPlaying("Slovenia");

    assertTrue(isTeamPlaying);
  }

  @Test
  void givenAwayTeam_whenCheckingIfTeamIsPlaying_thenMatchIsFound() {
    Match match = new Match("Slovenia", "Austria");

    final boolean isTeamPlaying = match.isTeamPlaying("Austria");

    assertTrue(isTeamPlaying);
  }

  @Test
  void givenHomeTeam_whenCheckingIfMatchExists_thenMatchIsFound() {
    Match match = new Match("Slovenia", "Austria");

    final boolean doesMatchExists = match.doesMatchExists("Slovenia");

    assertTrue(doesMatchExists);
  }

  @Test
  void givenAwayTeam_whenCheckingIfMatchExists_thenMatchIsNotFound() {
    Match match = new Match("Slovenia", "Austria");

    final boolean doesMatchExists = match.doesMatchExists("Austria");

    assertFalse(doesMatchExists);
  }
}