package com.coursework.model;

public class Equipment implements Reportable, Persistable {

    private String id;
    private String name;
    private EquipmentType equipmentType;
    private int attackBonus;
    private int defenseBonus;
    private int hpBonus;
    private int speedBonus;
    private int usageCount;
    private double winRateContribution;

    public Equipment() {}

    public Equipment(String id, String name, EquipmentType equipmentType,
                     int attackBonus, int defenseBonus, int hpBonus, int speedBonus) {
        this.id = id;
        this.name = name;
        this.equipmentType = equipmentType;
        this.attackBonus = attackBonus;
        this.defenseBonus = defenseBonus;
        this.hpBonus = hpBonus;
        this.speedBonus = speedBonus;
        this.usageCount = 0;
        this.winRateContribution = 0.0;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public EquipmentType getEquipmentType() { return equipmentType; }
    public void setEquipmentType(EquipmentType equipmentType) { this.equipmentType = equipmentType; }
    public int getAttackBonus() { return attackBonus; }
    public void setAttackBonus(int attackBonus) { this.attackBonus = attackBonus; }
    public int getDefenseBonus() { return defenseBonus; }
    public void setDefenseBonus(int defenseBonus) { this.defenseBonus = defenseBonus; }
    public int getHpBonus() { return hpBonus; }
    public void setHpBonus(int hpBonus) { this.hpBonus = hpBonus; }
    public int getSpeedBonus() { return speedBonus; }
    public void setSpeedBonus(int speedBonus) { this.speedBonus = speedBonus; }
    public int getUsageCount() { return usageCount; }
    public void setUsageCount(int usageCount) { this.usageCount = usageCount; }
    public double getWinRateContribution() { return winRateContribution; }
    public void setWinRateContribution(double winRateContribution) { this.winRateContribution = winRateContribution; }

    /** Custom score = usageCount * 0.4 + totalStatBonus * 0.3 + winRateContribution * 0.3 */
    public double calculateScore() {
        int totalStats = attackBonus + defenseBonus + hpBonus + speedBonus;
        return usageCount * 0.4 + totalStats * 0.3 + winRateContribution * 0.3;
    }

    public int getTotalBonus() {
        return attackBonus + defenseBonus + hpBonus + speedBonus;
    }

    @Override
    public String generateReport() {
        return String.format("%s [%s] | ATK+%d DEF+%d HP+%d SPD+%d | Score: %.1f | Used: %d",
                name, equipmentType, attackBonus, defenseBonus, hpBonus, speedBonus, calculateScore(), usageCount);
    }

    @Override
    public String toDataString() {
        return String.join(",", id, name, equipmentType.name(),
                String.valueOf(attackBonus), String.valueOf(defenseBonus),
                String.valueOf(hpBonus), String.valueOf(speedBonus),
                String.valueOf(usageCount), String.format("%.2f", winRateContribution));
    }

    @Override
    public String getFileName() { return "equipment"; }

    @Override
    public String toString() { return name; }
}
