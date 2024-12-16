package com.worldcup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import org.junit.jupiter.api.Test;

public class InMemoryScoreboardConcurrencyTest {

  @Test
  public void testConcurrentUpdateSameMatch_withExecutorService() throws InterruptedException {
    Scoreboard scoreboard = new InMemoryScoreboard();
    ExecutorService executor = Executors.newFixedThreadPool(2);

    scoreboard.startMatch("Slovenia", "Austria");

    Callable<Void> updateTask1 = () -> {
      scoreboard.updateScore("Slovenia", 1, 0);
      return null;
    };

    Callable<Void> updateTask2 = () -> {
      scoreboard.updateScore("Slovenia", 0, 1);
      return null;
    };

    executor.invokeAll(Arrays.asList(updateTask1, updateTask2));

    executor.shutdown();
    executor.awaitTermination(5, TimeUnit.SECONDS);

    List<Match> summary = scoreboard.getSummary();
    Match match = summary.getFirst();

    Set<List<Integer>> validScores = Set.of(List.of(1, 0), List.of(0, 1));
    assertTrue(
        validScores.contains(List.of(match.getHomeScore(), match.getAwayScore())),
        "Concurrent updates should not corrupt the score. Found: " +
            match.getHomeScore() + "-" + match.getAwayScore()
    );
  }

}
