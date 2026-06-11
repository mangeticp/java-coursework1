# AI-Assisted Honor of Kings Information Management System

## 1. Project Overview

A console-based Java OOP application for managing players, heroes, equipment, teams, and match records for the mobile game *Honor of Kings* (????). Built as part of a coursework assignment exploring responsible AI use in software development.

## 2. How to Run

```bash
# Compile
javac -d .build -sourcepath src/main/java src/main/java/Main.java

# Run
java -cp .build Main
```

## 3. Default Login Accounts

| Role | User ID | Password | Permissions |
|---|---|---|---|
| Admin | ADMIN001 | admin123 | Full data management |
| Admin | ADMIN002 | gm123 | Standard admin |
| Player | P01-P15 | pass123 | View own info, search, leaderboard |

## 4. Implemented Features

- Player Lookup (by ID or name)
- Team Overview (with member list, stats, top player)
- Hero Details (type, stats, equipment, owners)
- Equipment Statistics (ranked by custom score or usage)
- Match History (recent N, by team, by player MVP)
- Leaderboard (by win rate, level, matches, custom score)
- Data Management (Admin: add/edit/delete players, heroes, equipment, teams, matches)
- Authentication (login/logout with Admin and Player roles)
- Public Information Access (view without login)
- File Persistence (save/load CSV-like text files)

## 5. Java Concepts Used

- **Inheritance**: Player and Admin extend Person
- **Association**: Player owns Hero objects; Hero uses Equipment
- **Aggregation**: Team contains Player objects
- **Interfaces**: Searchable, Persistable, Reportable
- **Polymorphism**: Person references for Player/Admin
- **Collections**: ArrayList, HashMap, LinkedHashMap
- **Exception handling**: try-catch for input validation and file I/O
- **File I/O**: BufferedReader/BufferedWriter for text file persistence
- **Enums**: HeroType, MatchResult, EquipmentType, Role
- **Encapsulation**: All fields private, access via methods

## 6. AI Usage Summary

AI (Codex GPT-5) was used in 4 agent roles:
- **Architect Agent**: Class design and relationships
- **Implementation Agent**: Code generation for methods and menus
- **Testing/Reviewer Agent**: Bug detection and test cases
- **Documentation Agent**: Document templates

All AI-generated code was reviewed, modified where needed, and verified by compilation and runtime testing. See ai/prompts.md and ai/agent-log.md for full records.

## 7. Testing Summary

14 manual test cases covering all major features. See docs/test-cases.md for full details.

## 8. Known Limitations

- No GUI (console only)
- No combat simulation or recommendation engine
- File persistence uses simple text format (no JSON/XML)
- No automated JUnit tests
- Match records don't auto-update player hero pick stats
