// File: src/com/tripplanner/Main.java
package com.tripplanner;

import com.tripplanner.services.AuthService;
import com.tripplanner.services.TripService;
import com.tripplanner.utils.InputValidator;

import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static AuthService authService = new AuthService();
    private static TripService tripService = new TripService();

    public static void main(String[] args) {
        System.out.println("=== Trip Planner (Console) ===");
        while (true) {
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    register();
                    break;
                case "2":
                    login();
                    break;
                case "3":
                    System.out.println("Goodbye!");
                    System.exit(0);
                default:
                    System.out.println("Invalid choice");
            }
        }
    }

    private static void register() {
        System.out.println("--- Register ---");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        if (!InputValidator.isValidEmail(email)) {
            System.out.println("Invalid email");
            return;
        }
        boolean ok = authService.registerUser(name, email, password);
        System.out.println(ok ? "Registration successful" : "Registration failed (maybe email exists)");
    }

    private static void login() {
        System.out.println("--- Login ---");
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        int userId = authService.loginUser(email, password);
        if (userId <= 0) {
            System.out.println("Login failed");
            return;
        }
        System.out.println("Login success. Welcome!");
        userMenu(userId);
    }

    private static void userMenu(int userId) {
        while (true) {
            System.out.println("--- Dashboard ---");
            System.out.println("1. Create Trip");
            System.out.println("2. View My Trips");
            System.out.println("3. Delete Trip");
            System.out.println("4. Logout");
            System.out.print("Choose: ");
            String c = scanner.nextLine().trim();
            switch (c) {
                case "1":
                    tripService.createTripInteractive(userId);
                    break;
                case "2":
                    tripService.viewTripsByUser(userId);
                    break;
                case "3":
                    tripService.deleteTripInteractive(userId);
                    break;
                case "4":
                    return;
                default:
                    System.out.println("Invalid");
            }
        }
    }
}

// javac -d out -cp ".;lib/mysql-connector-j-9.5.0.jar"
// src/com/tripplanner/Main.java src/com/tripplanner/model/*.java
// src/com/tripplanner/services/*.java src/com/tripplanner/database/*.java
// src/com/tripplanner/utils/*.java
// java -cp "out;lib/mysql-connector-j-9.5.0.jar" com.tripplanner.Main