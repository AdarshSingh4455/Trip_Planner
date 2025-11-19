// File: src/com/tripplanner/services/TripService.java
package com.tripplanner.services;

import com.tripplanner.database.DBConnection;
import com.tripplanner.model.Trip;
import com.tripplanner.utils.InputValidator;
import com.tripplanner.utils.FileUtils;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TripService {
    private Scanner scanner = new Scanner(System.in);
    private SuggestionService suggestionService = new SuggestionService();

    public void createTripInteractive(int userId) {
        try {
            System.out.println("--- Create Trip ---");
            System.out.print("Source: "); String source = scanner.nextLine().trim();
            System.out.print("Destination: "); String destination = scanner.nextLine().trim();

            // show suggestions
            System.out.println("Suggestions for destination: " + suggestionService.suggestDestinations(destination));

            System.out.print("Start Date (yyyy-MM-dd): "); String sd = scanner.nextLine().trim();
            System.out.print("End Date (yyyy-MM-dd): "); String ed = scanner.nextLine().trim();
            if (!InputValidator.isValidDate(sd) || !InputValidator.isValidDate(ed)) { System.out.println("Invalid dates"); return; }
            LocalDate start = LocalDate.parse(sd); LocalDate end = LocalDate.parse(ed);
            if (end.isBefore(start)) { System.out.println("End date before start"); return; }

            System.out.print("Transport (Train/Bus/Flight/Car): "); String transport = scanner.nextLine().trim();
            System.out.print("Budget (numbers only): "); double budget = Double.parseDouble(scanner.nextLine().trim());
            System.out.print("Activities (comma separated): "); String activities = scanner.nextLine().trim();

            double estimated = estimateCost(start, end, transport, budget, destination);
            System.out.println("Estimated total cost: " + estimated);
            System.out.print("Save trip? (yes/no): "); String save = scanner.nextLine().trim();
            if (!save.equalsIgnoreCase("yes")) { System.out.println("Trip not saved"); return; }

            // save
            String sql = "INSERT INTO trips (user_id, source, destination, start_date, end_date, budget, transport, total_cost, activities) VALUES (?,?,?,?,?,?,?,?,?)";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, userId);
                ps.setString(2, source);
                ps.setString(3, destination);
                ps.setDate(4, java.sql.Date.valueOf(start));
                ps.setDate(5, java.sql.Date.valueOf(end));
                ps.setDouble(6, budget);
                ps.setString(7, transport);
                ps.setDouble(8, estimated);
                ps.setString(9, activities);
                ps.executeUpdate();
                System.out.println("Trip saved successfully.");
            }

        } catch (Exception e) {
            System.out.println("Error creating trip: " + e.getMessage());
        }
    }

    public void viewTripsByUser(int userId) {
        String sql = "SELECT * FROM trips WHERE user_id = ? ORDER BY start_date";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("--- Your Trips ---");
                while (rs.next()) {
                    System.out.println("Trip ID: " + rs.getInt("trip_id"));
                    System.out.println("From: " + rs.getString("source") + " To: " + rs.getString("destination"));
                    System.out.println("Dates: " + rs.getDate("start_date") + " to " + rs.getDate("end_date"));
                    System.out.println("Transport: " + rs.getString("transport") + " Budget: " + rs.getDouble("budget") + " TotalCost: " + rs.getDouble("total_cost"));
                    System.out.println("Activities: " + rs.getString("activities"));
                    System.out.println("------------------");
                }
            }
        } catch (Exception e) {
            System.out.println("Error viewing trips: " + e.getMessage());
        }
    }

    public void deleteTripInteractive(int userId) {
        System.out.print("Enter Trip ID to delete: ");
        String t = scanner.nextLine().trim();
        try {
            int tripId = Integer.parseInt(t);
            String sql = "DELETE FROM trips WHERE trip_id = ? AND user_id = ?";
            try (Connection conn = DBConnection.getConnection();
                 PreparedStatement ps = conn.prepareStatement(sql)) {
                ps.setInt(1, tripId);
                ps.setInt(2, userId);
                int r = ps.executeUpdate();
                System.out.println(r>0 ? "Deleted." : "No such trip or not allowed.");
            }
        } catch (Exception e) { System.out.println("Invalid id"); }
    }

    // simple heuristic for cost
    public double estimateCost(LocalDate start, LocalDate end, String transport, double budget, String destination) {
        long days = java.time.temporal.ChronoUnit.DAYS.between(start, end) + 1;
        double perDay = 1500; // base per day
        if (transport.equalsIgnoreCase("flight")) perDay += 3000;
        else if (transport.equalsIgnoreCase("train")) perDay += 800;
        else if (transport.equalsIgnoreCase("car")) perDay += 500;
        // destination multiplier
        double mult = 1.0;
        if (destination.equalsIgnoreCase("goa")) mult = 1.4;
        else if (destination.equalsIgnoreCase("manali")) mult = 1.2;
        else if (destination.equalsIgnoreCase("jaipur")) mult = 1.1;
        double est = days * perDay * mult;
        // don't exceed provided budget by more than 20%
        if (budget > 0) est = Math.min(est, budget * 1.2);
        return Math.round(est*100.0)/100.0;
    }
}