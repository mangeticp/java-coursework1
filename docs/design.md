# Design Document

## 1. System Architecture

The system follows a layered architecture:

- **Model Layer**: Entity classes representing game concepts (Person, Player, Admin, Hero, Equipment, Team, MatchRecord)
- **Service Layer**: Business logic (AuthenticationService, SearchService, RankingService, GameDataManager, FileStorageService)
- **Util Layer**: Utilities (InputHelper, DataInitializer)
- **Presentation Layer**: Main.java - console menu interface

## 2. Key Design Decisions

### 2.1 Inheritance Hierarchy
Person is the abstract superclass. Player and Admin extend it, sharing common fields (id, name, email, phone). The abstract method getRole() enables polymorphic behavior.

### 2.2 Association Design
- Player -> Hero: One-to-many association (a Player owns multiple Heroes)
- Hero -> Equipment: Many-to-many association (a Hero can use multiple Equipment; an Equipment can be used by multiple Heroes)

### 2.3 Aggregation
Team -> Player: Aggregation (a Team contains multiple Players; Players can exist without a Team)

### 2.4 Interface Usage
- Searchable: defines search contract
- Persistable: defines data serialization contract
- Reportable: defines report generation contract

### 2.5 Polymorphism
- Person references are used to store both Player and Admin objects
- Reportable interface enables unified report generation across different entity types

## 3. Ranking Formulas

### Equipment Custom Score
```
Score = usageCount * 0.4 + totalStatBonus * 0.3 + winRateContribution * 0.3
```

### Player Custom Score
```
Score = winRate * 0.5 + level * 10 + matchesPlayed * 2
```

## 4. Tie-Breaking Rules

| Ranking Type | Primary Sort | Tie-Breaker |
|---|---|---|
| Win Rate | Descending winRate | Higher level |
| Level | Descending level | Alphabetical name |
| Matches Played | Descending matches | Higher winRate |
| Custom Score | Descending score | Alphabetical name |
| Equipment Score | Descending score | N/A (unique scores expected) |

## 5. File Persistence Format

Data is stored as CSV-like text files in the data/ directory:
- players.txt
- heroes.txt
- equipment.txt
- teams.txt
- matches.txt

Each file has a header line describing columns. Values are comma-separated. Hero and player references use IDs.
