package com.coursework.model;

public class Admin extends Person {

    private String adminLevel;

    public Admin() {
        super();
        this.adminLevel = "STANDARD";
    }

    public Admin(String id, String name, String email, String adminLevel) {
        super(id, name, email);
        this.adminLevel = adminLevel;
    }

    public String getAdminLevel() { return adminLevel; }
    public void setAdminLevel(String adminLevel) { this.adminLevel = adminLevel; }

    @Override
    public String getRole() { return "Admin"; }

    @Override
    public String getPermissionLevel() { return "FULL_CONTROL"; }

    @Override
    public String generateReport() {
        return String.format("Admin %s (Level: %s) | %s", getName(), adminLevel, getEmail());
    }

    @Override
    public String toString() {
        return "Admin " + getName() + " (Level: " + adminLevel + ")";
    }

    public String toDataString() {
        return String.join(",", getId(), getName(), getEmail(), adminLevel);
    }
}
