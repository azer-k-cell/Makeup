package com.example.makeup.models;

public class AppUser {
    private String id;
    private String name;
    private String email;
    private UserRole role;
    private String school;
    private String cohort;
    private boolean mustChangePassword;
    private boolean active;

    public AppUser(String id, String name, String email, UserRole role, String school, String cohort, boolean mustChangePassword) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.role = role;
        this.school = school;
        this.cohort = cohort;
        this.mustChangePassword = mustChangePassword;
        this.active = true;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public UserRole getRole() { return role; }
    public String getSchool() { return school; }
    public String getCohort() { return cohort; }
    public boolean isMustChangePassword() { return mustChangePassword; }
    public boolean isActive() { return active; }
    public void setActive(boolean active) { this.active = active; }
    public void setSchool(String school) { this.school = school; }
}
