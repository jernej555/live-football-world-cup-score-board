package com.worldcup;

import java.util.List;

public interface Scoreboard {
  void startMatch(String homeTeam, String awayTeam);
  void updateScore(String homeTeam, int homeScore, int awayScore);
  void finishMatch(String homeTeam);
  List<Match> getSummary();

}
