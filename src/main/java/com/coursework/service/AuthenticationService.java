package com.coursework.service;

import com.coursework.model.*;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AuthenticationService {

    private final Map<String, String> loginCredentials;  // id -> password
    private final Map<String, Person> users;              // id -> Person
    private Person currentUser;
    private boolean loggedIn;

    public AuthenticationService() {
        this.loginCredentials = new HashMap<>();
        this.users = new HashMap<>();
        this.currentUser = null;
        this.loggedIn = false;
    }

    public void registerUser(Person user, String password) {
        users.put(user.getId(), user);
        loginCredentials.put(user.getId(), password);
    }

    public Optional<Person> login(String id, String password) {
        if (loginCredentials.containsKey(id) && loginCredentials.get(id).equals(password)) {
            currentUser = users.get(id);
            loggedIn = true;
            System.out.println("Login successful. Welcome, " + currentUser.getName() + "!");
            return Optional.of(currentUser);
        }
        System.out.println("Login failed: invalid credentials.");
        return Optional.empty();
    }

    public void logout() {
        if (loggedIn) {
            System.out.println("Goodbye, " + currentUser.getName() + "!");
        }
        currentUser = null;
        loggedIn = false;
    }

    public boolean isLoggedIn() { return loggedIn; }

    public Person getCurrentUser() { return currentUser; }

    public boolean isAdmin() {
        return loggedIn && currentUser instanceof Admin;
    }

    public boolean isPlayer() {
        return loggedIn && currentUser instanceof Player;
    }

    public boolean hasPermission(String requiredRole) {
        if (!loggedIn) return false;
        if ("ADMIN".equalsIgnoreCase(requiredRole)) return isAdmin();
        if ("PLAYER".equalsIgnoreCase(requiredRole)) return isPlayer();
        return true;
    }

    /** Setup default admin and player accounts */
    public void setupDefaultAccounts() {
        Admin admin = new Admin("ADMIN001", "System Admin", "admin@hok.com", "SUPER");
        registerUser(admin, "admin123");

        Admin admin2 = new Admin("ADMIN002", "Game Master", "gm@hok.com", "STANDARD");
        registerUser(admin2, "gm123");
    }

    public void registerPlayerUser(Player player, String password) {
        registerUser(player, password);
    }

    public Person getUserById(String id) {
        return users.get(id);
    }
}
