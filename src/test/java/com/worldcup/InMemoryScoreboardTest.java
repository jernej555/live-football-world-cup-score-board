package com.worldcup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.worldcup.exception.ScoreboardException;
import com.worldcup.exception.ScoreboardException.ErrorCode;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InMemoryScoreboardTest {

  private InMemoryScoreboard scoreboard;

  @BeforeEach
  void setUp() {
    scoreboard = new InMemoryScoreboard();
  }

  @Test
  public void givenEmptyScoreboard_whenStartingMatch_thenMatchIsAdded() {
    scoreboard.startMatch("Slovenia", "Austria");
    List<Match> summary = scoreboard.getSummary();

    assertEquals(1, summary.size());
    Match match = summary.getFirst();
    assertEquals("Slovenia", match.getHomeTeam());
    assertEquals("Austria", match.getAwayTeam());
    assertEquals(0, match.getHomeScore());
    assertEquals(0, match.getAwayScore());
  }

  @Test
  public void givenMatchExists_whenUpdatingScore_thenScoreIsUpdated() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.updateScore("Slovenia", 3, 2);

    Match match = scoreboard.getSummary().getFirst();
    assertEquals(3, match.getHomeScore());
    assertEquals(2, match.getAwayScore());
  }

  @Test
  public void givenMatchExists_whenFinishingMatch_thenMatchIsRemoved() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.finishMatch("Slovenia");

    assertTrue(scoreboard.getSummary().isEmpty());
  }

  @Test
  public void givenEqualButDistinctStringInstances_whenFinishingMatch_thenMatchIsRemoved() {
    scoreboard.startMatch(new String("Slovenia"), new String("Austria"));
    scoreboard.finishMatch(new String("Slovenia"));

    assertTrue(scoreboard.getSummary().isEmpty());
  }

  @Test
  public void givenMultipleMatches_whenGettingSummary_thenMatchesAreSortedByScore() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.startMatch("San Marino", "Romania");

    scoreboard.updateScore("Slovenia", 3, 2);
    scoreboard.updateScore("San Marino", 1, 1);

    List<Match> summary = scoreboard.getSummary();
    assertEquals("Slovenia", summary.get(0).getHomeTeam());
    assertEquals("San Marino", summary.get(1).getHomeTeam());
  }

  @Test
  public void givenMultipleMatches_whenGettingSummary_thenMatchesAreSortedByScore_provided_example() {
    scoreboard.startMatch("Mexico", "Canada");
    scoreboard.startMatch("Spain", "Brazil");
    scoreboard.startMatch("Germany", "France");
    scoreboard.startMatch("Uruguay", "Italy");
    scoreboard.startMatch("Argentina", "Australia");

    scoreboard.updateScore("Mexico", 0, 5);
    scoreboard.updateScore("Spain", 10, 2);
    scoreboard.updateScore("Germany", 2, 2);
    scoreboard.updateScore("Uruguay", 6, 6);
    scoreboard.updateScore("Argentina", 3, 1);

    List<Match> summary = scoreboard.getSummary();
    assertEquals("Uruguay", summary.get(0).getHomeTeam());
    assertEquals("Spain", summary.get(1).getHomeTeam());
    assertEquals("Mexico", summary.get(2).getHomeTeam());
    assertEquals("Argentina", summary.get(3).getHomeTeam());
    assertEquals("Germany", summary.get(4).getHomeTeam());
  }

  @Test
  public void givenMatchesWithSameScore_whenGettingSummary_thenMatchesAreSortedByRecency() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.startMatch("San Marino", "Romania");

    scoreboard.updateScore("Slovenia", 2, 2);
    scoreboard.updateScore("San Marino", 2, 2);

    List<Match> summary = scoreboard.getSummary();
    assertEquals("San Marino", summary.get(0).getHomeTeam());
    assertEquals("Slovenia", summary.get(1).getHomeTeam());
  }

  @Test
  public void givenTeamAlreadyPlaying_whenStartingMatch_thenThrowsException() {
    scoreboard.startMatch("Slovenia", "Austria");

    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.startMatch("Slovenia", "San Marino"));
    assertEquals(ErrorCode.TEAM_ALREADY_PLAYING, exception.getErrorCode());
  }

  @Test
  public void givenHomeTeamAlreadyPlaying_whenStartingMatch_thenThrowsException() {
    scoreboard.startMatch("Slovenia", "Austria");

    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.startMatch("Austria", "Slovenia"));
    assertEquals(ErrorCode.TEAM_ALREADY_PLAYING, exception.getErrorCode());
  }

  @Test
  public void givenNonExistentMatch_whenUpdatingScore_thenThrowsException() {
    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.updateScore("Nonexistent Team", 2, 2));
    assertEquals(ErrorCode.MATCH_NOT_FOUND, exception.getErrorCode());
  }

  @Test
  public void givenNegativeScores_whenUpdatingScore_thenThrowsException() {
    scoreboard.startMatch("Slovenia", "Austria");

    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.updateScore("Slovenia", -1, -2));
    assertEquals(ErrorCode.ILLEGAL_SCORE, exception.getErrorCode());
  }

  @Test
  public void givenNegativeHomeScoreOnly_whenUpdatingScore_thenThrowsAndKeepsPreviousScore() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.updateScore("Slovenia", 1, 1);

    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.updateScore("Slovenia", -1, 2));
    assertEquals(ErrorCode.ILLEGAL_SCORE, exception.getErrorCode());

    Match match = scoreboard.getSummary().getFirst();
    assertEquals(1, match.getHomeScore());
    assertEquals(1, match.getAwayScore());
  }

  @Test
  public void givenNegativeAwayScoreOnly_whenUpdatingScore_thenThrowsAndKeepsPreviousScore() {
    scoreboard.startMatch("Slovenia", "Austria");
    scoreboard.updateScore("Slovenia", 1, 1);

    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.updateScore("Slovenia", 2, -1));
    assertEquals(ErrorCode.ILLEGAL_SCORE, exception.getErrorCode());

    Match match = scoreboard.getSummary().getFirst();
    assertEquals(1, match.getHomeScore());
    assertEquals(1, match.getAwayScore());
  }

  @Test
  public void givenEmptyTeamName_whenStartingMatch_thenThrowsException() {
    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.startMatch("", "Austria"));
    assertEquals(ErrorCode.ILLEGAL_TEAM_NAME, exception.getErrorCode());
  }

  @Test
  public void givenNullTeamName_whenStartingMatch_thenThrowsException() {
    ScoreboardException exception = assertThrows(ScoreboardException.class, () -> scoreboard.startMatch(null, "Austria"));
    assertEquals(ErrorCode.ILLEGAL_TEAM_NAME, exception.getErrorCode());
  }

  @Test
  public void givenNoMatches_whenGettingSummary_thenReturnsEmptyList() {
    List<Match> summary = scoreboard.getSummary();
    assertTrue(summary.isEmpty());
  }

}