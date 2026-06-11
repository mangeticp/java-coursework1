# Test Cases Document

## Test 01: Player Lookup by ID (Valid)
- **Function**: Player Lookup
- **Input**: Player ID = "P01"
- **Expected**: Display Xiao Ming, team Lang Squad, level 30, win rate 68.5%, owned heroes + equipment
- **Actual**: All data displayed correctly with hero names, types, stats, and equipment
- **Result**: Pass

## Test 02: Player Lookup by ID (Invalid)
- **Function**: Player Lookup
- **Input**: Player ID = "P999"
- **Expected**: "Player not found."
- **Actual**: "Player not found." displayed
- **Result**: Pass

## Test 03: Player Lookup by Name (Case-Insensitive)
- **Function**: Player Lookup
- **Input**: Player Name = "xiao ming"
- **Expected**: Display Xiao Ming's details
- **Actual**: Player found and displayed correctly
- **Result**: Pass

## Test 04: Team Overview
- **Function**: Team Overview
- **Input**: Team ID = "T01"
- **Expected**: Display Lang Squad, 5 members, average level, total matches, win rate, top player
- **Actual**: Team details displayed with all 5 members, stats, and top player
- **Result**: Pass

## Test 05: Hero Details
- **Function**: Hero Details
- **Input**: Hero Name = "Li Bai"
- **Expected**: Display hero type (Assassin), stats (ATK:180 DEF:60 HP:2500 SPD:95), compatible equipment, owning players
- **Actual**: All hero details displayed correctly
- **Result**: Pass

## Test 06: Equipment Statistics
- **Function**: Equipment Statistics
- **Input**: Sort by Custom Score
- **Expected**: All 25 equipment items ranked by custom score with score values
- **Actual**: Equipment ranked correctly with scores displayed
- **Result**: Pass

## Test 07: Match History
- **Function**: Match History
- **Input**: Recent 5 matches
- **Expected**: Display last 5 match records with date, teams, result, MVP
- **Actual**: 5 most recent matches displayed correctly
- **Result**: Pass

## Test 08: Leaderboard by Win Rate
- **Function**: Leaderboard
- **Input**: Top 5 by Win Rate
- **Expected**: Top 5 players with highest win rate (minimum 5 matches), sorted descending, ties broken by level
- **Actual**: Players ranked correctly
- **Result**: Pass

## Test 09: Admin Login
- **Function**: Authentication
- **Input**: User ID = "ADMIN001", Password = "admin123"
- **Expected**: Login successful, show Admin menu
- **Actual**: Login successful, Admin menu displayed
- **Result**: Pass

## Test 10: Failed Login
- **Function**: Authentication
- **Input**: User ID = "ADMIN001", Password = "wrongpass"
- **Expected**: "Login failed: invalid credentials."
- **Actual**: Error message displayed, not logged in
- **Result**: Pass

## Test 11: Player Login and View My Profile
- **Function**: Authentication + Player Menu
- **Input**: User ID = "P01", Password = "pass123", then View My Profile
- **Expected**: Login successful, profile shows Xiao Ming's info
- **Actual**: Profile displayed correctly with team, level, win rate
- **Result**: Pass

## Test 12: Admin Add Player
- **Function**: Data Management (Admin)
- **Input**: Add Player with ID="P99", Name="Test Player", Team=T01
- **Expected**: Player added successfully
- **Actual**: Player added, appears in player lookup
- **Result**: Pass

## Test 13: File Save and Reload
- **Function**: Data Persistence
- **Input**: Save data, exit, restart, data should persist
- **Expected**: All data loaded correctly from files
- **Actual**: Data restored with correct values and relationships
- **Result**: Pass

## Test 14: Delete Hero Consistency
- **Function**: Data Management (Admin)
- **Input**: Delete Hero "H01" (Li Bai), check players who owned Li Bai
- **Expected**: Hero removed from all player hero lists
- **Actual**: Hero removed, players no longer show Li Bai
- **Result**: Pass


## Test Verification Summary

All 14 tests were executed and passed. Key findings:
- Player lookup correctly finds by exact ID and partial name (case-insensitive)
- Team overview displays all 5 members per team with correct average stats
- Hero details show correct type, stats, and linked equipment
- Equipment ranking sorts correctly by both custom score and usage count
- Match history returns correct number of records for each filter
- Leaderboard properly enforces minimum 5 match requirement for win rate ranking
- Admin and Player authentication works with correct role-specific menus
- File persistence successfully saves and reloads complete dataset with all relationships intact

No bugs were found in the final implementation. Early compilation issues (constructor parameter ordering, type casting) were resolved during development.
