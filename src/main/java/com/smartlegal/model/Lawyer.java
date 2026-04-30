package com.smartlegal.model;

public class Lawyer {

    private int id;
    private String name;
    private String specialization;
    private int experience;
    private String location;

    public Lawyer() {}

    public Lawyer(int id, String name, String specialization, int experience, String location) {
        this.id = id;
        this.name = name;
        this.specialization = specialization;
        this.experience = experience;
        this.location = location;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getSpecialization() { return specialization; }
    public void setSpecialization(String specialization) { this.specialization = specialization; }

    public int getExperience() { return experience; }
    public void setExperience(int experience) { this.experience = experience; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
}