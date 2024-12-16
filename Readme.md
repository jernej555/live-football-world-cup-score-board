# Live Football World Cup Score Board

## Project Overview

This project implements a simple Scoreboard System for managing ongoing matches in sports events. It provides functionality to:

* Start a new match with initial scores.
* Update the score of an ongoing match.
* Finish a match, removing it from the scoreboard.
* Retrieve a summary of matches ordered by their total score, with ties broken by the most recently started match.


## Functionalities

* Start a Match
  * Captures the names of the home and away teams.
  * Ensures that no team can participate in more than one ongoing match.

* Update Score
  * Updates the score of an existing match using absolute values for both teams.
  * Validates that scores cannot be negative.

* Finish Match
  * Removes the specified match from the scoreboard.
  * Does nothing if the specified match does not exist.

* Summary Retrieval
  * Returns all ongoing matches sorted by:
  * Total score (descending order).
  * Most recently started match (if scores are tied).

## Implementation assumptions
* Unique Team Names and Match Uniqueness:
  * Team names are unique across the system. Two teams cannot have the same name. A team can only participate in one match at a time. 
  * Since team can only play 1 match at a time update score and finish match API are designed around home team
* Read-Heavy Use Case:
  * The system is optimized for scenarios where reads (e.g., getSummary) are frequent compared to writes (e.g., startMatch, updateScore, finishMatch).


## How to Run the Project

### Prerequisites
* Java 21 or higher.
* Maven 3.9 or higher.

### Steps

Clone the repository:
```bash
git clone https://github.com/jernej555/live-football-world-cup-score-board.git
cd live-football-world-cup-score-board
```

Build the project:
```bash
mvn clean install
```

Run the tests:
```bash
mvn test
```

Usage example
```
Scoreboard scoreboard = new InMemoryScoreboard();
scoreboard.startMatch("Team A", "Team B");
scoreboard.updateScore("Team A", 2, 1);
List<Match> summary = scoreboard.getSummary();
summary.forEach(match -> 
    System.out.println(match.getHomeTeam() + " " + match.getHomeScore() + 
                       " - " + match.getAwayScore() + " " + match.getAwayTeam()));

```
# Code Coverage

**Code Coverage**: 97%

JaCoCo was used to measure code coverage. Reports can be generated locally by running:
```bash
mvn clean verify
```
