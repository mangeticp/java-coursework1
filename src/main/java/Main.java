
import com.coursework.model.*;
import com.coursework.service.*;
import com.coursework.util.*;
import java.util.List;

public class Main {

    private static GameDataManager dataManager;
    private static AuthenticationService authService;
    private static SearchService searchService;
    private static RankingService rankingService;

    public static void main(String[] args) {
        dataManager = new GameDataManager();
        authService = dataManager.getAuthService();
        searchService = dataManager.getSearchService();
        rankingService = dataManager.getRankingService();

        // Try to load saved data first
        boolean loaded = dataManager.loadFromFile();

        if (!loaded) {
            // Initialize with default data
            DataInitializer initializer = new DataInitializer(dataManager);
            initializer.initialize();
            authService.setupDefaultAccounts();
            System.out.println("Default game data initialized.");
        }

        System.out.println("\n========================================");
        System.out.println("  Honor of Kings Information Management System");
        System.out.println("========================================");

        while (true) {
            if (!authService.isLoggedIn()) {
                showLoginMenu();
            } else if (authService.isAdmin()) {
                showAdminMenu();
            } else {
                showPlayerMenu();
            }
        }
    }

    // ???????????????????????????????????????????????
    //  Login Menu
    // ???????????????????????????????????????????????

    private static void showLoginMenu() {
        System.out.println("\n--- Login Menu ---");
        System.out.println("1. Login");
        System.out.println("2. View Public Information");
        System.out.println("0. Exit");
        System.out.print("Choice: ");

        int choice = InputHelper.readIntInRange("", 0, 2);
        switch (choice) {
            case 1 -> login();
            case 2 -> showPublicMenu();
            case 0 -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
        }
    }

    private static void login() {
        String id = InputHelper.readString("User ID: ");
        String password = InputHelper.readString("Password: ");
        authService.login(id, password);
        if (!authService.isLoggedIn()) {
            InputHelper.pressEnterToContinue();
        }
    }

    private static void showPublicMenu() {
        while (true) {
            System.out.println("\n--- Public Information ---");
            System.out.println("1. Player Lookup");
            System.out.println("2. Team Overview");
            System.out.println("3. Hero Details");
            System.out.println("4. Equipment Statistics");
            System.out.println("5. Leaderboard");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int choice = InputHelper.readIntInRange("", 0, 5);
            switch (choice) {
                case 1 -> playerLookup();
                case 2 -> teamOverview();
                case 3 -> heroDetails();
                case 4 -> equipmentStatistics();
                case 5 -> leaderboardMenu();
                case 0 -> { return; }
            }
        }
    }

    // ???????????????????????????????????????????????
    //  Admin Menu
    // ???????????????????????????????????????????????

    private static void showAdminMenu() {
        System.out.println("\n========== Admin Menu ==========");
        System.out.println("1. Player Lookup");
        System.out.println("2. Team Overview");
        System.out.println("3. Hero Details");
        System.out.println("4. Equipment Statistics");
        System.out.println("5. Match History");
        System.out.println("6. Leaderboard");
        System.out.println("7. Data Management");
        System.out.println("8. Save Data");
        System.out.println("9. Logout");
        System.out.println("0. Exit");
        System.out.print("Choice: ");

        int choice = InputHelper.readIntInRange("", 0, 9);
        switch (choice) {
            case 1 -> playerLookup();
            case 2 -> teamOverview();
            case 3 -> heroDetails();
            case 4 -> equipmentStatistics();
            case 5 -> matchHistory();
            case 6 -> leaderboardMenu();
            case 7 -> dataManagementMenu();
            case 8 -> dataManager.saveToFile();
            case 9 -> authService.logout();
            case 0 -> {
                dataManager.saveToFile();
                System.out.println("Goodbye!");
                System.exit(0);
            }
        }
        InputHelper.pressEnterToContinue();
    }

    // ???????????????????????????????????????????????
    //  Player Menu
    // ???????????????????????????????????????????????

    private static void showPlayerMenu() {
        Player currentPlayer = (Player) authService.getCurrentUser();
        System.out.println("\n========== Player Menu ==========");
        System.out.println("Welcome, " + currentPlayer.getName() + "!");
        System.out.println("1. View My Profile");
        System.out.println("2. View My Heroes");
        System.out.println("3. View My Match History");
        System.out.println("4. Player Lookup");
        System.out.println("5. Team Overview");
        System.out.println("6. Hero Details");
        System.out.println("7. Equipment Statistics");
        System.out.println("8. Leaderboard");
        System.out.println("9. Edit My Info");
        System.out.println("10. Logout");
        System.out.println("0. Exit");
        System.out.print("Choice: ");

        int choice = InputHelper.readIntInRange("", 0, 10);
        switch (choice) {
            case 1 -> viewMyProfile();
            case 2 -> viewMyHeroes();
            case 3 -> viewMyMatchHistory();
            case 4 -> playerLookup();
            case 5 -> teamOverview();
            case 6 -> heroDetails();
            case 7 -> equipmentStatistics();
            case 8 -> leaderboardMenu();
            case 9 -> editMyInfo();
            case 10 -> authService.logout();
            case 0 -> {
                System.out.println("Goodbye!");
                System.exit(0);
            }
        }
        InputHelper.pressEnterToContinue();
    }

    private static void viewMyProfile() {
        Player p = (Player) authService.getCurrentUser();
        System.out.println("\n--- My Profile ---");
        System.out.println(p.generateReport());
        Team t = dataManager.getTeamById(p.getTeamId());
        System.out.println("Team: " + (t != null ? t.getName() : "None"));
    }

    private static void viewMyHeroes() {
        Player p = (Player) authService.getCurrentUser();
        System.out.println("\n--- My Heroes ---");
        if (p.getOwnedHeroes().isEmpty()) {
            System.out.println("You have no heroes yet.");
            return;
        }
        for (Hero h : p.getOwnedHeroes()) {
            System.out.println("  " + h.generateReport());
            if (!h.getCompatibleEquipment().isEmpty()) {
                System.out.print("    Equipment: ");
                for (Equipment eq : h.getCompatibleEquipment()) {
                    System.out.print(eq.getName() + " ");
                }
                System.out.println();
            }
        }
    }

    private static void viewMyMatchHistory() {
        Player p = (Player) authService.getCurrentUser();
        System.out.println("\n--- My Match History ---");
        List<MatchRecord> myMatches = searchService.searchMatchesByPlayer(p.getId());
        if (myMatches.isEmpty()) {
            System.out.println("No matches found for you.");
            return;
        }
        for (MatchRecord m : myMatches) {
            System.out.println("  " + m.generateReport());
        }
    }

    private static void editMyInfo() {
        Player p = (Player) authService.getCurrentUser();
        System.out.println("\n--- Edit My Info ---");
        System.out.println("Leave blank to keep current value.");

        String email = InputHelper.readOptionalString("Email (" + p.getEmail() + "): ");
        if (!email.isEmpty()) p.setEmail(email);

        String phone = InputHelper.readOptionalString("Phone (" + (p.getPhone() != null ? p.getPhone() : "N/A") + "): ");
        if (!phone.isEmpty()) p.setPhone(phone);

        System.out.println("Information updated.");
    }

    // ???????????????????????????????????????????????
    //  Shared Features
    // ???????????????????????????????????????????????

    private static void playerLookup() {
        System.out.println("\n--- Player Lookup ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.print("Choice: ");
        int choice = InputHelper.readIntInRange("", 1, 2);

        if (choice == 1) {
            String id = InputHelper.readString("Player ID: ");
            Player p = dataManager.getPlayerById(id.toUpperCase());
            if (p == null) {
                System.out.println("Player not found.");
                return;
            }
            displayPlayerDetails(p);
        } else {
            String name = InputHelper.readString("Player Name: ");
            List<Player> results = searchService.searchPlayersByKeyword(name);
            if (results.isEmpty()) {
                System.out.println("No players found.");
                return;
            }
            if (results.size() == 1) {
                displayPlayerDetails(results.get(0));
            } else {
                System.out.println("Multiple players found:");
                for (int i = 0; i < results.size(); i++) {
                    System.out.println((i + 1) + ". " + results.get(i).getName() + " (" + results.get(i).getId() + ")");
                }
                int sel = InputHelper.readIntInRange("Select: ", 1, results.size());
                displayPlayerDetails(results.get(sel - 1));
            }
        }
    }

    private static void displayPlayerDetails(Player p) {
        System.out.println("\n--- Player Details ---");
        System.out.println("ID: " + p.getId());
        System.out.println("Name: " + p.getName());
        System.out.println("Email: " + p.getEmail());
        System.out.println("Level: " + p.getLevel());
        System.out.println("Win Rate: " + String.format("%.1f%%", p.getWinRate()));
        System.out.println("Matches Played: " + p.getMatchesPlayed());
        Team team = dataManager.getTeamById(p.getTeamId());
        System.out.println("Team: " + (team != null ? team.getName() : "None"));

        System.out.println("\nOwned Heroes:");
        if (p.getOwnedHeroes().isEmpty()) {
            System.out.println("  None");
        } else {
            for (Hero h : p.getOwnedHeroes()) {
                System.out.println("  - " + h.getName() + " [" + h.getHeroType().getDisplayName() + "] "
                        + "ATK:" + h.getAttack() + " DEF:" + h.getDefense() + " HP:" + h.getHp());
                if (!h.getCompatibleEquipment().isEmpty()) {
                    System.out.print("    Equipment: ");
                    for (Equipment eq : h.getCompatibleEquipment()) {
                        System.out.print(eq.getName() + " ");
                    }
                    System.out.println();
                }
            }
        }
    }

    private static void teamOverview() {
        System.out.println("\n--- Team Overview ---");
        System.out.println("1. Search by ID");
        System.out.println("2. Search by Name");
        System.out.println("3. List All Teams");
        System.out.print("Choice: ");
        int choice = InputHelper.readIntInRange("", 1, 3);

        List<Team> results = null;
        if (choice == 1) {
            String id = InputHelper.readString("Team ID: ");
            Team t = dataManager.getTeamById(id.toUpperCase());
            if (t == null) { System.out.println("Team not found."); return; }
            displayTeamDetails(t);
            return;
        } else if (choice == 2) {
            String name = InputHelper.readString("Team Name: ");
            results = searchService.searchTeamsByKeyword(name);
        } else {
            results = dataManager.getAllTeams();
        }

        if (results == null || results.isEmpty()) {
            System.out.println("No teams found.");
            return;
        }

        if (results.size() == 1) {
            displayTeamDetails(results.get(0));
        } else {
            System.out.println("Teams found:");
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i).generateReport());
            }
            int sel = InputHelper.readIntInRange("Select: ", 1, results.size());
            displayTeamDetails(results.get(sel - 1));
        }
    }

    private static void displayTeamDetails(Team t) {
        System.out.println("\n--- Team Details ---");
        System.out.println(t.generateReport());
        System.out.println("Members:");
        for (Player p : t.getMembers()) {
            System.out.println("  - " + p.getName() + " (Lv." + p.getLevel() + ") WR:" + String.format("%.1f%%", p.getWinRate()));
        }
    }

    private static void heroDetails() {
        System.out.println("\n--- Hero Details ---");
        String name = InputHelper.readString("Hero Name: ");
        Hero hero = searchService.searchHeroByName(name);

        if (hero == null) {
            List<Hero> results = searchService.searchHeroesByKeyword(name);
            if (results.isEmpty()) {
                System.out.println("Hero not found.");
                return;
            }
            System.out.println("Heroes found:");
            for (int i = 0; i < results.size(); i++) {
                System.out.println((i + 1) + ". " + results.get(i).getName() + " [" + results.get(i).getHeroType().getDisplayName() + "]");
            }
            int sel = InputHelper.readIntInRange("Select: ", 1, results.size());
            hero = results.get(sel - 1);
        }

        displayHeroDetails(hero);
    }

    private static void displayHeroDetails(Hero hero) {
        System.out.println("\n--- Hero Details ---");
        System.out.println("Name: " + hero.getName());
        System.out.println("Type: " + hero.getHeroType().getDisplayName() + " - " + hero.getHeroType().getDescription());
        System.out.println("Base Stats: ATK:" + hero.getAttack() + " DEF:" + hero.getDefense()
                + " HP:" + hero.getHp() + " SPD:" + hero.getSpeed());
        System.out.println("Total Stats: " + hero.getTotalStats());

        System.out.println("\nCompatible Equipment:");
        if (hero.getCompatibleEquipment().isEmpty()) {
            System.out.println("  None");
        } else {
            for (Equipment eq : hero.getCompatibleEquipment()) {
                System.out.println("  - " + eq.getName() + " [" + eq.getEquipmentType() + "]");
            }
        }

        System.out.println("\nPlayers who own this hero:");
        boolean found = false;
        for (Player p : dataManager.getAllPlayers()) {
            if (p.getOwnedHeroes().stream().anyMatch(h -> h.getId().equals(hero.getId()))) {
                System.out.println("  - " + p.getName() + " (" + p.getId() + ") - Team: "
                        + (dataManager.getTeamById(p.getTeamId()) != null ? dataManager.getTeamById(p.getTeamId()).getName() : "None"));
                found = true;
            }
        }
        if (!found) System.out.println("  None");
    }

    private static void equipmentStatistics() {
        System.out.println("\n--- Equipment Statistics ---");
        System.out.println("Rank by:");
        System.out.println("1. Custom Score (recommended)");
        System.out.println("2. Usage Count");
        System.out.print("Choice: ");
        int choice = InputHelper.readIntInRange("", 1, 2);

        System.out.println("\nRanking:");
        System.out.println("Rank | Name                    | Type     | Bonus     | Score      | Used");
        System.out.println("-----+-------------------------+----------+-----------+------------+------");

        List<Equipment> ranking = choice == 1 ? rankingService.getEquipmentRanking() : rankingService.getEquipmentByUsage();
        int rank = 1;
        for (Equipment eq : ranking) {
            System.out.printf("%-4d | %-23s | %-8s | %-9d | %-10.1f | %d%n",
                    rank++, eq.getName(), eq.getEquipmentType(), eq.getTotalBonus(),
                    eq.calculateScore(), eq.getUsageCount());
        }

        System.out.println("\nRanking Formula:");
        System.out.println("Custom Score = usageCount * 0.4 + totalStatBonus * 0.3 + winRateContribution * 0.3");
    }

    private static void matchHistory() {
        System.out.println("\n--- Match History ---");
        System.out.println("1. Recent N Matches");
        System.out.println("2. Matches by Team");
        System.out.println("3. Matches by Player (MVP)");
        System.out.print("Choice: ");
        int choice = InputHelper.readIntInRange("", 1, 3);

        List<MatchRecord> results = null;
        switch (choice) {
            case 1 -> {
                int n = InputHelper.readIntInRange("Number of matches: ", 1, 100);
                results = dataManager.getRecentMatches(n);
            }
            case 2 -> {
                String teamId = InputHelper.readString("Team ID: ");
                results = searchService.searchMatchesByTeam(teamId.toUpperCase());
            }
            case 3 -> {
                String playerId = InputHelper.readString("Player ID: ");
                results = searchService.searchMatchesByPlayer(playerId.toUpperCase());
            }
        }

        if (results == null || results.isEmpty()) {
            System.out.println("No matches found.");
            return;
        }

        System.out.println("\nMatches:");
        for (MatchRecord m : results) {
            Team t1 = dataManager.getTeamById(m.getTeam1Id());
            Team t2 = dataManager.getTeamById(m.getTeam2Id());
            System.out.println("  " + m.generateReport());
        }
    }

    private static void leaderboardMenu() {
        System.out.println("\n--- Leaderboard ---");
        System.out.println("1. Top Players by Win Rate (min 5 matches)");
        System.out.println("2. Top Players by Level");
        System.out.println("3. Top Players by Matches Played");
        System.out.println("4. Top Players by Custom Score");
        System.out.print("Choice: ");
        int choice = InputHelper.readIntInRange("", 1, 4);

        int topX = InputHelper.readIntInRange("Show top how many: ", 1, 50);

        List<Player> ranking = switch (choice) {
            case 1 -> rankingService.getTopPlayersByWinRate(topX);
            case 2 -> rankingService.getTopPlayersByLevel(topX);
            case 3 -> rankingService.getTopPlayersByMatches(topX);
            case 4 -> rankingService.getTopPlayersByCustomScore(topX);
            default -> List.of();
        };

        displayLeaderboard(ranking, choice);
    }

    private static void displayLeaderboard(List<Player> ranking, int sortType) {
        if (ranking.isEmpty()) {
            System.out.println("No players found for this ranking.");
            return;
        }

        String header = switch (sortType) {
            case 1 -> "Rank | Player                | Level | Win Rate  | Matches";
            case 2 -> "Rank | Player                | Level | Win Rate  | Matches";
            case 3 -> "Rank | Player                | Level | Win Rate  | Matches";
            case 4 -> "Rank | Player                | Level | Win Rate  | Matches | Custom Score";
            default -> "";
        };

        System.out.println("\n" + header);
        System.out.println("-----+-----------------------+-------+-----------+---------" + (sortType == 4 ? "+--------------" : ""));

        int rank = 1;
        for (Player p : ranking) {
            String custom = sortType == 4
                    ? String.format(" | %.1f", p.getWinRate() * 0.5 + p.getLevel() * 10 + p.getMatchesPlayed() * 2)
                    : "";
            System.out.printf("%-4d | %-21s | %-5d | %-9.1f | %-7d%s%n",
                    rank++, p.getName(), p.getLevel(), p.getWinRate(), p.getMatchesPlayed(), custom);
        }

        System.out.println("\nTie-breaking rules:");
        switch (sortType) {
            case 1 -> System.out.println("  Ties broken by higher level.");
            case 2 -> System.out.println("  Ties broken by name alphabetically.");
            case 3 -> System.out.println("  Ties broken by higher win rate.");
            case 4 -> System.out.println("  Ties broken by name alphabetically. Formula: winRate*0.5 + level*10 + matches*2");
        }
    }

    // ???????????????????????????????????????????????
    //  Data Management (Admin only)
    // ???????????????????????????????????????????????

    private static void dataManagementMenu() {
        while (true) {
            System.out.println("\n--- Data Management (Admin) ---");
            System.out.println("1. Add Player");
            System.out.println("2. Edit Player");
            System.out.println("3. Delete Player");
            System.out.println("4. Add Hero");
            System.out.println("5. Delete Hero");
            System.out.println("6. Add Equipment");
            System.out.println("7. Add Team");
            System.out.println("8. Add Match Record");
            System.out.println("9. Delete Match Record");
            System.out.println("0. Back");
            System.out.print("Choice: ");

            int choice = InputHelper.readIntInRange("", 0, 9);
            switch (choice) {
                case 1 -> addPlayer();
                case 2 -> editPlayer();
                case 3 -> deletePlayer();
                case 4 -> addHero();
                case 5 -> deleteHero();
                case 6 -> addEquipment();
                case 7 -> addTeam();
                case 8 -> addMatch();
                case 9 -> deleteMatch();
                case 0 -> { return; }
            }
        }
    }

    private static void addPlayer() {
        System.out.println("\n--- Add Player ---");
        String id = InputHelper.readString("Player ID: ").toUpperCase();
        if (dataManager.getPlayerById(id) != null) {
            System.out.println("Error: Player ID already exists.");
            return;
        }
        String name = InputHelper.readString("Name: ");
        String email = InputHelper.readString("Email: ");

        System.out.println("Select team:");
        List<Team> teams = dataManager.getAllTeams();
        for (int i = 0; i < teams.size(); i++) {
            System.out.println((i + 1) + ". " + teams.get(i).getName());
        }
        int teamChoice = InputHelper.readIntInRange("Team: ", 1, teams.size());
        String teamId = teams.get(teamChoice - 1).getId();

        int level = InputHelper.readIntInRange("Level (1-99): ", 1, 99);
        int matches = InputHelper.readInt("Matches Played: ");
        double winRate = InputHelper.readDouble("Win Rate (0-100): ");

        Player p = new Player(id, name, email, teamId, level, matches, winRate);
        dataManager.addPlayer(p);
        Team team = dataManager.getTeamById(teamId);
        if (team != null) team.addMember(p);
        authService.registerPlayerUser(p, "pass123");

        System.out.println("Player added. Default password: pass123");
    }

    private static void editPlayer() {
        System.out.println("\n--- Edit Player ---");
        String id = InputHelper.readString("Player ID: ").toUpperCase();
        Player p = dataManager.getPlayerById(id);
        if (p == null) {
            System.out.println("Player not found.");
            return;
        }

        System.out.println("Editing: " + p.getName());
        String name = InputHelper.readOptionalString("Name (" + p.getName() + "): ");
        if (!name.isEmpty()) p.setName(name);

        String email = InputHelper.readOptionalString("Email (" + p.getEmail() + "): ");
        if (!email.isEmpty()) p.setEmail(email);

        System.out.println("Player updated.");
    }

    private static void deletePlayer() {
        System.out.println("\n--- Delete Player ---");
        String id = InputHelper.readString("Player ID: ").toUpperCase();
        if (dataManager.deletePlayer(id)) {
            System.out.println("Player deleted.");
        } else {
            System.out.println("Player not found.");
        }
    }

    private static void addHero() {
        System.out.println("\n--- Add Hero ---");
        String id = InputHelper.readString("Hero ID: ").toUpperCase();
        if (dataManager.getHeroById(id) != null) {
            System.out.println("Error: Hero ID already exists.");
            return;
        }
        String name = InputHelper.readString("Name: ");
        System.out.println("Hero Types:");
        HeroType[] types = HeroType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i].getDisplayName());
        }
        int typeChoice = InputHelper.readIntInRange("Type: ", 1, types.length);
        int attack = InputHelper.readInt("Attack: ");
        int defense = InputHelper.readInt("Defense: ");
        int hp = InputHelper.readInt("HP: ");
        int speed = InputHelper.readInt("Speed: ");

        Hero h = new Hero(id, name, types[typeChoice - 1], attack, defense, hp, speed);
        dataManager.addHero(h);
        System.out.println("Hero added.");
    }

    private static void deleteHero() {
        System.out.println("\n--- Delete Hero ---");
        String id = InputHelper.readString("Hero ID: ").toUpperCase();
        if (dataManager.deleteHero(id)) {
            System.out.println("Hero deleted and removed from all players.");
        } else {
            System.out.println("Hero not found.");
        }
    }

    private static void addEquipment() {
        System.out.println("\n--- Add Equipment ---");
        String id = InputHelper.readString("Equipment ID: ").toUpperCase();
        if (dataManager.getEquipmentById(id) != null) {
            System.out.println("Error: Equipment ID already exists.");
            return;
        }
        String name = InputHelper.readString("Name: ");
        System.out.println("Equipment Types:");
        EquipmentType[] types = EquipmentType.values();
        for (int i = 0; i < types.length; i++) {
            System.out.println((i + 1) + ". " + types[i]);
        }
        int typeChoice = InputHelper.readIntInRange("Type: ", 1, types.length);
        int atk = InputHelper.readInt("Attack Bonus: ");
        int def = InputHelper.readInt("Defense Bonus: ");
        int hp = InputHelper.readInt("HP Bonus: ");
        int spd = InputHelper.readInt("Speed Bonus: ");

        Equipment eq = new Equipment(id, name, types[typeChoice - 1], atk, def, hp, spd);
        dataManager.addEquipment(eq);
        System.out.println("Equipment added.");
    }

    private static void addTeam() {
        System.out.println("\n--- Add Team ---");
        String id = InputHelper.readString("Team ID: ").toUpperCase();
        if (dataManager.getTeamById(id) != null) {
            System.out.println("Error: Team ID already exists.");
            return;
        }
        String name = InputHelper.readString("Team Name: ");
        dataManager.addTeam(new Team(id, name));
        System.out.println("Team added.");
    }

    private static void addMatch() {
        System.out.println("\n--- Add Match Record ---");
        String id = InputHelper.readString("Match ID: ").toUpperCase();
        if (dataManager.getMatchById(id) != null) {
            System.out.println("Error: Match ID already exists.");
            return;
        }
        String date = InputHelper.readString("Date (YYYY-MM-DD): ");
        String team1 = InputHelper.readString("Team 1 ID: ").toUpperCase();
        String team2 = InputHelper.readString("Team 2 ID: ").toUpperCase();
        System.out.println("Result (1=WIN, 2=LOSS, 3=DRAW): ");
        int resChoice = InputHelper.readIntInRange("", 1, 3);
        MatchResult result = switch (resChoice) {
            case 1 -> MatchResult.WIN;
            case 2 -> MatchResult.LOSS;
            default -> MatchResult.DRAW;
        };
        String winner = result == MatchResult.DRAW ? "" : InputHelper.readString("Winning Team ID: ").toUpperCase();

        MatchRecord match = new MatchRecord(id, java.time.LocalDate.parse(date),
                team1, team2, List.of(), List.of(), result,
                winner.isEmpty() ? null : winner, null);
        dataManager.addMatch(match);
        System.out.println("Match record added.");
    }

    private static void deleteMatch() {
        System.out.println("\n--- Delete Match Record ---");
        String id = InputHelper.readString("Match ID: ").toUpperCase();
        if (dataManager.deleteMatch(id)) {
            System.out.println("Match deleted.");
        } else {
            System.out.println("Match not found.");
        }
    }
}
