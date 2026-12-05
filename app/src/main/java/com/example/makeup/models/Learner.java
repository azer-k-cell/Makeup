package com.example.makeup.models;

public class Learner {
    private String id;
    private String name;
    private String gender;
    private String baselineLevel; // Beginner, Letter level, Word level, Paragraph, Story
    private String schoolId;
    private String volunteerId;

    public Learner(String id, String name, String gender, String baselineLevel, String schoolId, String volunteerId) {
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.baselineLevel = baselineLevel;
        this.schoolId = schoolId;
        this.volunteerId = volunteerId;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getGender() { return gender; }
    public String getBaselineLevel() { return baselineLevel; }
    public String getSchoolId() { return schoolId; }
    public String getVolunteerId() { return volunteerId; }
}
