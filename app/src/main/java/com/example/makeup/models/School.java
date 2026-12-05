package com.example.makeup.models;

public class School {
    private String id;
    private String name;
    private int boysCount;
    private int girlsCount;

    public School(String id, String name, int boysCount, int girlsCount) {
        this.id = id;
        this.name = name;
        this.boysCount = boysCount;
        this.girlsCount = girlsCount;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getBoysCount() { return boysCount; }
    public int getGirlsCount() { return girlsCount; }
    public int getTotalLearners() { return boysCount + girlsCount; }
    public void setBoysCount(int boysCount) { this.boysCount = boysCount; }
    public void setGirlsCount(int girlsCount) { this.girlsCount = girlsCount; }
}
