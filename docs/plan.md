# AI-Assisted Honor of Kings Information Management System - Plan

## 1. Project Goal

This system manages players, heroes, equipment, teams, and match records for the mobile game *Honor of Kings*. The target users are:

- **Admin users** - manage all game data (players, heroes, teams, equipment, matches).
- **Player users** - view their own profile, search heroes/teams, check leaderboards and match history.

The system provides a console-based menu interface with search, ranking, data management, authentication, and file persistence.

---

## 2. Requirement Analysis

| Requirement | Implementation |
|---|---|
| Player Lookup | Search by ID or name; display player info, team, level, win rate, owned heroes + equipment |
| Team Overview | Search by ID or name; display members, avg level, total matches, win rate, top player |
| Hero Details | Search by name; display type, stats, compatible equipment, owners |
| Equipment Statistics | Rank equipment by usage count with documented formula |
| Match History | Retrieve last N matches for a player or team |
| Leaderboard | Top X players by win rate, level, matches, or custom score |
| Data Management | Admin: CRUD on all entities. Player: view self, edit limited info |
| Authentication | Login/logout with Admin and Player roles |
| File Persistence | Save/load game data using text files |

---

## 3. Java Concepts Used

| Concept | Where Used |
|---|---|
| Inheritance | Player and Admin extend Person |
| Association | Player owns List<Hero>; Hero uses List<Equipment> |
| Aggregation | Team contains List<Player> |
| Interface | Searchable, Persistable, Reportable |
| Encapsulation | All fields private; getters/setters; service layer hides data |
| Polymorphism | Person references for Player/Admin; interface references |
| Collections | ArrayList, HashMap, TreeMap, HashSet |
| Exception handling | Custom exceptions, input validation, try-catch blocks |
| File I/O | BufferedReader/BufferedWriter for CSV-like persistence |
| Enums | HeroType, MatchResult, EquipmentType, Role |

---

## 4. Class Design

### Model Classes

- **Person** (abstract) - base fields: id, name, email, phone. Abstract method: getRole().
- **Player** extends Person - level, winRate, matchesPlayed, ownedHeroes, teamId.
- **Admin** extends Person - adminLevel, permissions.
- **Hero** - id, name, heroType, baseStats, compatibleEquipment.
- **Equipment** - id, name, equipmentType, stats, usageCount.
- **Team** - id, name, members, totalMatches, wins.
- **MatchRecord** - id, date, team1, team2, heroesPicked, winner, mvp.

### Service Classes

- **GameDataManager** - central holder of all data; CRUD operations.
- **AuthenticationService** - login/logout, role checking.
- **SearchService** - search players, teams, heroes by various criteria.
- **RankingService** - compute leaderboards and equipment rankings.
- **FileStorageService** - save to / load from text files.
- **InputHelper** - console input with validation.
- **DataInitializer** - populate initial dataset.

---

## 5. UML Draft

```
        +----------------+         +-----------------+
        |  Searchable    |         |   Persistable   |
        +----------------+         +-----------------+
        | + search()     |         | + save()        |
        +----------------+         | + load()        |
                                   +-----------------+

        +----------------+
        |    Person      |  (abstract)
        +----------------+
        | - id: String   |
        | - name: String |
        | - email: String|
        | - phone: String|
        +----------------+
        | + getRole()    |
        |   (abstract)   |
        +-------++-------+
                ||
     +----------++----------+
     |                     |
+----+----+          +----+----+
| Player  |          |  Admin  |
+---------+          +---------+
| - level |          | - adminL|
| - winRt |          | - perms |
| - heroes|          +---------+
| - teamId|
+---------+

+-----------+       +-------------+
|   Hero    |       |  Equipment  |
+-----------+       +-------------+
| - id      |       | - id        |
| - name    |  uses | - name      |
| - type    |<----->| - type      |
| - stats   |       | - usageCnt  |
| - equip   |       +-------------+
+-----------+

+-----------+       +--------------+
|   Team    |       | MatchRecord  |
+-----------+       +--------------+
| - id      |       | - id         |
| - name    |       | - date       |
| - members |       | - team1/team2|
| - matches |       | - winner     |
| - wins    |       | - mvp        |
+-----------+       +--------------+
```

---

## 6. Data Design

- 3 teams, each with 5 players
- 15 players, each owning 3 heroes
- 20 heroes, each able to equip 3 equipment items
- 25 equipment items
- 12 match records

Data saved as CSV-like text files in a data/ directory.

---

## 7. AI Usage Plan

| Agent Role | Scope |
|---|---|
| Architect Agent | Class structure, UML, module planning |
| Implementation Agent | Specific methods, menu features |
| Testing/Reviewer Agent | Test cases, bug detection, code review |

---

## 8. Prompt Strategy

Specific prompts with class context. Verify AI output before committing. Record all prompts with date, tool, prompt text, response summary, decision, and commit hash.

---

## 9. Development Timeline

| Stage | Content |
|---|---|
| 1 | Read requirements, create repo, write plan.md |
| 2 | Design model classes |
| 3 | Implement all model classes + enums + interfaces |
| 4 | Implement DataInitializer + initial dataset |
| 5 | Implement services (Auth, Search, Ranking, File) |
| 6 | Implement Main.java with full menu system |
| 7 | Testing and bug fixes |
| 8 | Documentation, AI evidence, Git history export |

---

## 10. Testing Plan

10+ test cases covering player lookup, team overview, hero details, equipment stats, match history, leaderboard, data management, authentication, and file persistence.

---

## 11. Risk Analysis

Over-reliance on AI, shallow Git history, incomplete features, compilation errors, data inconsistency.

---

## 12. Final Reflection Placeholder

*(To be filled after implementation is complete.)*
## 12. Final Reflection

After implementing the project, the following was achieved:
- All 7 required model classes completed with proper OOP design
- All 5 functional requirements implemented (lookup, team overview, hero details, match history, leaderboard)
- Authentication system with Admin/Player roles
- Data management for Admin users
- File persistence (save/load from text files)
- 14 test cases documented with pass results
- AI usage documented with 6 prompts across 4 agent roles
- Git history with meaningful commits and proper prefixes

The project was completed iteratively: plan -> design -> implement -> test -> document.

Risks mitigated:
- Over-reliance on AI: All AI code was reviewed before acceptance
- Git history depth: Multiple focused commits with clear prefixes
- Compilation errors: Fixed iteratively after each phase
