package com.coursework.util;

import com.coursework.model.*;
import com.coursework.service.GameDataManager;
import java.time.LocalDate;
import java.util.*;

public class DataInitializer {

    private final GameDataManager dataManager;

    public DataInitializer(GameDataManager dataManager) {
        this.dataManager = dataManager;
    }

    public void initialize() {
        createEquipment();
        createHeroes();
        createTeams();
        createPlayers();
        createMatches();
    }

    private void createEquipment() {
        List<Equipment> eqList = Arrays.asList(
            new Equipment("EQ01", "Radiant Blade", EquipmentType.WEAPON, 120, 0, 0, 10),
            new Equipment("EQ02", "Eternal Shield", EquipmentType.ARMOR, 0, 200, 500, 0),
            new Equipment("EQ03", "Arcane Staff", EquipmentType.WEAPON, 180, 0, 0, 5),
            new Equipment("EQ04", "Swift Boots", EquipmentType.BOOTS, 0, 30, 300, 80),
            new Equipment("EQ05", "Frozen Armor", EquipmentType.ARMOR, 0, 250, 400, -10),
            new Equipment("EQ06", "Dragon Fang", EquipmentType.WEAPON, 150, 0, 200, 0),
            new Equipment("EQ07", "Sage Amulet", EquipmentType.ACCESSORY, 40, 40, 600, 20),
            new Equipment("EQ08", "Shadow Cloak", EquipmentType.ARMOR, 20, 100, 350, 40),
            new Equipment("EQ09", "Bloodthirsty Axe", EquipmentType.WEAPON, 90, 80, 400, 0),
            new Equipment("EQ10", "Guardian Helm", EquipmentType.ARMOR, 0, 180, 800, 0),
            new Equipment("EQ11", "Hunter Talisman", EquipmentType.JUNGLE, 60, 30, 200, 30),
            new Equipment("EQ12", "Crimson Orb", EquipmentType.ACCESSORY, 100, 0, 0, 50),
            new Equipment("EQ13", "Warrior Greaves", EquipmentType.BOOTS, 30, 60, 200, 60),
            new Equipment("EQ14", "Thunder Staff", EquipmentType.WEAPON, 200, 0, 0, 0),
            new Equipment("EQ15", "Phoenix Robe", EquipmentType.ARMOR, 10, 150, 700, 20),
            new Equipment("EQ16", "Moonlight Ring", EquipmentType.ACCESSORY, 80, 80, 300, 30),
            new Equipment("EQ17", "Iron Gauntlets", EquipmentType.ARMOR, 50, 120, 250, 0),
            new Equipment("EQ18", "Wind Dagger", EquipmentType.WEAPON, 70, 0, 0, 60),
            new Equipment("EQ19", "Royal Crown", EquipmentType.ACCESSORY, 60, 60, 500, 0),
            new Equipment("EQ20", "Mystic Compass", EquipmentType.SUPPORT, 30, 30, 400, 40),
            new Equipment("EQ21", "Blazing Bow", EquipmentType.WEAPON, 160, 0, 0, 20),
            new Equipment("EQ22", "Stone Wall Shield", EquipmentType.ARMOR, 0, 300, 600, -20),
            new Equipment("EQ23", "Elixir of Life", EquipmentType.SUPPORT, 20, 20, 1000, 10),
            new Equipment("EQ24", "Shadow Dagger", EquipmentType.JUNGLE, 110, 0, 100, 40),
            new Equipment("EQ25", "Celestial Boots", EquipmentType.BOOTS, 0, 20, 150, 100)
        );
        for (Equipment eq : eqList) dataManager.addEquipment(eq);
    }

    private void createHeroes() {
        List<Hero> heroes = Arrays.asList(
            new Hero("H01", "Li Bai", HeroType.ASSASSIN, 180, 60, 2500, 95),
            new Hero("H02", "Zhao Yun", HeroType.WARRIOR, 150, 120, 3200, 70),
            new Hero("H03", "Diao Chan", HeroType.MAGE, 200, 40, 2200, 80),
            new Hero("H04", "Hou Yi", HeroType.MARKSMAN, 170, 50, 2400, 60),
            new Hero("H05", "Cai Wenji", HeroType.SUPPORT, 30, 80, 2800, 75),
            new Hero("H06", "Xiang Yu", HeroType.TANK, 80, 220, 4500, 40),
            new Hero("H07", "Han Xin", HeroType.ASSASSIN, 190, 50, 2300, 100),
            new Hero("H08", "Zhuge Liang", HeroType.MAGE, 220, 45, 2100, 85),
            new Hero("H09", "Lu Bu", HeroType.WARRIOR, 200, 130, 3500, 60),
            new Hero("H10", "Sun Shangxiang", HeroType.MARKSMAN, 180, 55, 2300, 70),
            new Hero("H11", "Zhang Fei", HeroType.TANK, 60, 250, 5000, 35),
            new Hero("H12", "Da Qiao", HeroType.SUPPORT, 40, 70, 2600, 80),
            new Hero("H13", "Dian Wei", HeroType.WARRIOR, 170, 140, 3400, 50),
            new Hero("H14", "Shang Guan Waner", HeroType.ASSASSIN, 200, 40, 2100, 90),
            new Hero("H15", "Mo Ye", HeroType.MAGE, 210, 50, 2300, 75),
            new Hero("H16", "Guan Yu", HeroType.WARRIOR, 160, 150, 3800, 65),
            new Hero("H17", "Lady Zhen", HeroType.MAGE, 190, 60, 2400, 70),
            new Hero("H18", "Bai Qi", HeroType.TANK, 50, 280, 5200, 30),
            new Hero("H19", "Meng Ya", HeroType.MARKSMAN, 195, 40, 2200, 65),
            new Hero("H20", "Sun Bin", HeroType.SUPPORT, 20, 100, 2700, 90)
        );

        // Assign compatible equipment (3 each)
        String[] eqPool = {"EQ01","EQ02","EQ03","EQ04","EQ05","EQ06","EQ07","EQ08","EQ09","EQ10",
                          "EQ11","EQ12","EQ13","EQ14","EQ15","EQ16","EQ17","EQ18","EQ19","EQ20",
                          "EQ21","EQ22","EQ23","EQ24","EQ25"};
        Random rand = new Random(42);
        for (Hero h : heroes) {
            Set<String> assigned = new HashSet<>();
            while (assigned.size() < 3) {
                String eqId = eqPool[rand.nextInt(eqPool.length)];
                if (assigned.add(eqId)) {
                    Equipment eq = dataManager.getEquipmentById(eqId);
                    if (eq != null) h.addCompatibleEquipment(eq);
                }
            }
            dataManager.addHero(h);
        }
    }

    private void createTeams() {
        String[][] teamData = {
            {"T01", "Lang Squad (Wolf Team)"},
            {"T02", "Xing Squad (Star Team)"},
            {"T03", "Yue Squad (Moon Team)"}
        };
        for (String[] t : teamData) {
            dataManager.addTeam(new Team(t[0], t[1]));
        }
    }

    private void createPlayers() {
        double[][] stats = {
            {30, 500, 68.5}, {25, 320, 72.1}, {18, 150, 55.0}, {35, 600, 75.0}, {22, 280, 60.3},
            {28, 450, 70.0}, {20, 200, 58.5}, {32, 550, 73.2}, {26, 380, 65.8}, {15, 100, 50.0},
            {29, 420, 71.5}, {24, 310, 62.0}, {33, 580, 74.5}, {19, 180, 56.2}, {27, 350, 67.0}
        };
        String[][] playerData = {
            {"P01", "Xiao Ming", "xiaoming@hok.com", "T01"},
            {"P02", "Da Wei", "dawei@hok.com", "T01"},
            {"P03", "Li Na", "lina@hok.com", "T01"},
            {"P04", "Wang Feng", "wangfeng@hok.com", "T01"},
            {"P05", "Zhang Lei", "zhanglei@hok.com", "T01"},
            {"P06", "Chen Yu", "chenyu@hok.com", "T02"},
            {"P07", "Lin Mei", "linmei@hok.com", "T02"},
            {"P08", "Huang Qiang", "huangqiang@hok.com", "T02"},
            {"P09", "Zhou Tao", "zhoutao@hok.com", "T02"},
            {"P10", "Wu Jie", "wujie@hok.com", "T02"},
            {"P11", "Xu Fan", "xufan@hok.com", "T03"},
            {"P12", "Sun Li", "sunli@hok.com", "T03"},
            {"P13", "Ma Chao", "machao@hok.com", "T03"},
            {"P14", "Liu Ying", "liuying@hok.com", "T03"},
            {"P15", "Yang Kai", "yangkai@hok.com", "T03"}
        };

        // Assign heroes to players (3 each)
        String[] heroPool = {"H01","H02","H03","H04","H05","H06","H07","H08","H09","H10",
                            "H11","H12","H13","H14","H15","H16","H17","H18","H19","H20"};
        Random rand = new Random(42);

        for (int i = 0; i < playerData.length; i++) {
            Player p = new Player(playerData[i][0], playerData[i][1], playerData[i][2],
                    playerData[i][3], (int) stats[i][0], (int) stats[i][1], stats[i][2]);
            Set<String> used = new HashSet<>();
            while (used.size() < 3) {
                String hid = heroPool[rand.nextInt(heroPool.length)];
                if (used.add(hid)) {
                    Hero hero = dataManager.getHeroById(hid);
                    if (hero != null) p.addHero(hero);
                }
            }
            dataManager.addPlayer(p);

            // Add player to team
            Team team = dataManager.getTeamById(p.getTeamId());
            if (team != null) team.addMember(p);

            // Setup default login password for each player
            dataManager.getAuthService().registerPlayerUser(p, "pass123");
        }
    }

    private void createMatches() {
        String[][] matchData = {
            {"M01", "2026-05-10", "T01", "T02", "WIN", "T01", "P01", "H01;H03;H05;H07;H09", "H02;H04;H06;H08;H10"},
            {"M02", "2026-05-12", "T02", "T03", "WIN", "T02", "P07", "H02;H06;H08;H10;H12", "H01;H03;H05;H07;H09"},
            {"M03", "2026-05-15", "T03", "T01", "WIN", "T03", "P11", "H11;H13;H15;H17;H19", "H12;H14;H16;H18;H20"},
            {"M04", "2026-05-18", "T01", "T03", "WIN", "T01", "P04", "H01;H02;H05;H09;H11", "H03;H04;H07;H13;H15"},
            {"M05", "2026-05-20", "T02", "T01", "LOSS", "T01", "P02", "H02;H04;H08;H10;H12", "H01;H03;H05;H07;H09"},
            {"M06", "2026-05-22", "T03", "T02", "WIN", "T03", "P13", "H11;H14;H16;H18;H20", "H02;H06;H08;H10;H12"},
            {"M07", "2026-05-25", "T01", "T02", "WIN", "T01", "P05", "H01;H05;H07;H09;H13", "H02;H04;H06;H08;H10"},
            {"M08", "2026-05-28", "T02", "T03", "LOSS", "T03", "P15", "H02;H06;H10;H12;H18", "H11;H13;H15;H17;H19"},
            {"M09", "2026-06-01", "T03", "T01", "WIN", "T03", "P12", "H11;H13;H15;H17;H19", "H01;H03;H05;H07;H09"},
            {"M10", "2026-06-03", "T01", "T03", "LOSS", "T03", "P14", "H01;H02;H05;H07;H09", "H11;H13;H15;H17;H19"},
            {"M11", "2026-06-05", "T02", "T01", "WIN", "T02", "P08", "H02;H04;H08;H10;H12", "H01;H03;H05;H07;H09"},
            {"M12", "2026-06-07", "T03", "T02", "DRAW", "", "", "H11;H13;H15;H17;H19", "H02;H06;H10;H12;H18"}
        };

        for (String[] m : matchData) {
            MatchResult result = MatchResult.valueOf(m[4]);
            MatchRecord mr = new MatchRecord(
                m[0], LocalDate.parse(m[1]), m[2], m[3],
                Arrays.asList(m[7].split(";")),
                Arrays.asList(m[8].split(";")),
                result,
                m[5].isEmpty() ? null : m[5],
                m[6].isEmpty() ? null : m[6]
            );
            dataManager.addMatch(mr);

            // Update team match counts
            Team t1 = dataManager.getTeamById(m[2]);
            Team t2 = dataManager.getTeamById(m[3]);
            if (t1 != null) {
                t1.setTotalMatches(t1.getTotalMatches() + 1);
                if (m[5].equals(m[2])) t1.setWins(t1.getWins() + 1);
            }
            if (t2 != null) {
                t2.setTotalMatches(t2.getTotalMatches() + 1);
                if (m[5].equals(m[3])) t2.setWins(t2.getWins() + 1);
            }
        }

        // Update player match stats
        updatePlayerStats();
        updateEquipmentUsage();
    }

    private void updatePlayerStats() {
        for (MatchRecord m : dataManager.getAllMatches()) {
            if (m.getMvpPlayerId() != null) {
                Player mvp = dataManager.getPlayerById(m.getMvpPlayerId());
                if (mvp != null) mvp.recordMatch(m.getResult() == MatchResult.WIN
                        && m.getWinningTeamId().equals(mvp.getTeamId()));
            }
        }
    }

    private void updateEquipmentUsage() {
        Random rand = new Random(42);
        for (Equipment eq : dataManager.getAllEquipment()) {
            eq.setUsageCount(rand.nextInt(200) + 10);
            eq.setWinRateContribution(40.0 + rand.nextDouble() * 30.0);
        }
    }
}
