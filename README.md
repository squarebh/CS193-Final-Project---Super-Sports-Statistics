# CS193-Final-Project---Super-Sports-Statistics

Super Sports Statistics provides a free way for you to find the statistics of sports players.

## The Problem

For me, watching sports is more than just my team winning; instead, I love analyzing various statistics and play calls / types. However, many of the sites online that provide in-depth statistics are usually paywalled, and this hinders me from enjoying my hobby as it is much harder to analyze statistics. This is why I want to make a site that allows me to search any player in any sport and provide statistics based off of specific filters.

## How It Works

The MVP is an interactive Java CLI application:
1. On startup, the app loads any previously searched players from local JSON cache files in `data/`.
2. The user chooses a sport (`NBA`, `NFL`, `MLB`, `NHL`, or `WNBA`) and enters a player's name.
3. If the player is already cached locally, their stats load immediately without a network call.
4. Otherwise, `EspnClient` queries ESPN's public search API to find the athlete's ID, fetches their season stats via `HttpClient`, parses the JSON with Jackson into a `Player` object, saves it to the local cache, and prints a formatted stat table.

![System Diagram](docs/Super%20Sports%20Statistics%20System%20Diagram%20Final.png)

## Tech Stack

* **Language:** Java 21
* **Build Tool:** Apache Maven
* **HTTP Client:** `java.net.http.HttpClient` (Java standard library)
* **JSON Processing:** Jackson (`jackson-databind` 2.17.0)
* **Testing:** JUnit 5 (`junit-jupiter` 5.10.2)
* **External Data Source:** ESPN public JSON endpoints (`site.web.api.espn.com`)
* **Storage:** Local JSON cache files (`data/player_ids.json`, `data/player_stats.json`)

## Setup & Usage

### Prerequisites
* **Java 21** (JDK 21)
* **Apache Maven** (3.8+)
* **Git**

*(On Ubuntu/WSL: `sudo apt update && sudo apt install -y openjdk-21-jdk maven git`)*

### 1. Clone and Build
```bash
git clone https://github.com/squarebh/CS193-Final-Project---Super-Sports-Statistics.git
cd CS193-Final-Project---Super-Sports-Statistics
mvn test
```

### 2. Run the Application
```bash
mvn compile exec:java -Dexec.mainClass="Main"
```

### Example Input & Output
```text
========================================
   Welcome to Super Sports Statistics!   
Select a sport:
  1) NBA
  2) NFL
  3) MLB
  0) Exit
> 1
Enter player name: LeBron James
Searching NBA for "LeBron James"...
----------------------------------------
LeBron James (#23, F) - Philadelphia 76ers
Stats (2026-27 regular season stats)
----------------------------------------
  PTS:         17.4
  REB:         6.9
  AST:         6.8
  FG%:         49.3
Search another player? (y/n): y
Select a sport:
  1) NBA
  2) NFL
  3) MLB
  0) Exit
> 1
Enter player name: lebron james
(Loaded from local cache - no network request made)
...
```

## Roadmap

### MVP (Completed)
- [x] Set up Maven project structure, `.gitignore`, and Java 21 build
- [x] Fetch raw JSON from ESPN public endpoints using `HttpClient`
- [x] Parse ESPN JSON responses with Jackson into `Player` and `Sport` models
- [x] Search players by name across NBA, NFL, and MLB
- [x] Build interactive CLI menu with input validation and error handling
- [x] Cache player IDs and stats locally in `data/` JSON files
- [x] Write JUnit 5 unit tests for JSON parsing and local caching

### Future (Version 2.0+)
- [ ] Build a web interface / website powered by the Java backend
- [X] Support additional leagues such as NHL and WNBA
- [ ] Filter players by jersey number
- [ ] Add team-level totals and statistics
- [ ] Support additional data sources (Yahoo Sports, Fox Sports, CBS Sports)

## Demo

https://youtu.be/hYhuGJWysjc

## Author

Matthew Cheng

