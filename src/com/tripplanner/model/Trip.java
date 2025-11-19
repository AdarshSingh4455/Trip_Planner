// File: src/com/tripplanner/model/Trip.java
package com.tripplanner.model;

import java.time.LocalDate;

public class Trip {
    private int tripId;
    private int userId;
    private String source;
    private String destination;
    private LocalDate startDate;
    private LocalDate endDate;
    private double budget;
    private String transport;
    private double totalCost;
    private String activities; // comma separated for simplicity

    public Trip() {}

    // getters and setters
    public int getTripId() { return tripId; }
    public void setTripId(int tripId) { this.tripId = tripId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }
    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }
    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }
    public double getBudget() { return budget; }
    public void setBudget(double budget) { this.budget = budget; }
    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }
    public double getTotalCost() { return totalCost; }
    public void setTotalCost(double totalCost) { this.totalCost = totalCost; }
    public String getActivities() { return activities; }
    public void setActivities(String activities) { this.activities = activities; }
}