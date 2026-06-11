package com.coursework.model;

public enum HeroType {
    WARRIOR("Warrior", "Tanky melee fighter"),
    ASSASSIN("Assassin", "High burst damage"),
    MAGE("Mage", "Magic damage dealer"),
    MARKSMAN("Marksman", "Ranged physical damage"),
    SUPPORT("Support", "Healing and utility"),
    TANK("Tank", "Frontline defender"),
    JUNGLER("Jungler", "Fast farming and ganking");

    private final String displayName;
    private final String description;

    HeroType(String displayName, String description) {
        this.displayName = displayName;
        this.description = description;
    }

    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
}
