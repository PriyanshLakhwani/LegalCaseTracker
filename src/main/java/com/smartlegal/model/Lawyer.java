package com.smartlegal.model;

public class Lawyer {

    private int id;
    private String name;
    private String specialization;
    private String location;
    private int experience;
    private double fee;
    private double rating;
    private boolean verified;
    private boolean available;

    // Default Constructor (Required for Spring Boot)
    public Lawyer() {}

    // Parameterized Constructor
    public Lawyer(int id, String name, String specialization, int experience, String location) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.location = location;
        this.verified = true;     // default value
        this.available = true;    // default value
    }

    // Getters and Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public int getExperience() {
        return experience;
    }

    public void setExperience(int experience) {
        this.experience = experience;
    }

    public double getFee() {
        return fee;
    }

    public void setFee(double fee) {
        this.fee = fee;
    }

    public double getRating() {
        return rating;
    }

    public void setRating(double rating) {
        this.rating = rating;
    }

    public boolean isVerified() {
        return verified;
    }

    public void setVerified(boolean verified) {
        this.verified = verified;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }
}