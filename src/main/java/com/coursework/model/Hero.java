package com.coursework.model;

import java.util.ArrayList;
import java.util.List;

public class Hero implements Reportable, Persistable {

    private String id;
    private String name;
    private HeroType heroType;
    private int attack;
    private int defense;
    private int hp;
    private int speed;
    private List<Equipment> compatibleEquipment;

    public Hero() {
        this.compatibleEquipment = new ArrayList<>();
    }

    public Hero(String id, String name, HeroType heroType, int attack, int defense, int hp, int speed) {
        this.id = id;
        this.name = name;
        this.heroType = heroType;
        this.attack = attack;
        this.defense = defense;
        this.hp = hp;
        this.speed = speed;
        this.compatibleEquipment = new ArrayList<>();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public HeroType getHeroType() { return heroType; }
    public void setHeroType(HeroType heroType) { this.heroType = heroType; }
    public int getAttack() { return attack; }
    public void setAttack(int attack) { this.attack = attack; }
    public int getDefense() { return defense; }
    public void setDefense(int defense) { this.defense = defense; }
    public int getHp() { return hp; }
    public void setHp(int hp) { this.hp = hp; }
    public int getSpeed() { return speed; }
    public void setSpeed(int speed) { this.speed = speed; }
    public List<Equipment> getCompatibleEquipment() { return compatibleEquipment; }
    public void setCompatibleEquipment(List<Equipment> compatibleEquipment) { this.compatibleEquipment = compatibleEquipment; }

    public void addCompatibleEquipment(Equipment eq) {
        if (!compatibleEquipment.contains(eq)) {
            compatibleEquipment.add(eq);
        }
    }

    public int getTotalStats() {
        return attack + defense + hp + speed;
    }

    @Override
    public String generateReport() {
        return String.format("%s [%s] | ATK:%d DEF:%d HP:%d SPD:%d | Equipment: %d",
                name, heroType.getDisplayName(), attack, defense, hp, speed, compatibleEquipment.size());
    }

    @Override
    public String toDataString() {
        StringBuilder sb = new StringBuilder();
        sb.append(id).append(",").append(name).append(",").append(heroType.name()).append(",")
          .append(attack).append(",").append(defense).append(",").append(hp).append(",").append(speed);
        for (Equipment eq : compatibleEquipment) {
            sb.append(",").append(eq.getId());
        }
        return sb.toString();
    }

    @Override
    public String getFileName() { return "heroes"; }

    @Override
    public String toString() {
        return name + " (" + heroType.getDisplayName() + ")";
    }
}
