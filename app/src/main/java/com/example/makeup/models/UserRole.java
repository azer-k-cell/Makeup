package com.example.makeup.models;

public enum UserRole {
    VOLUNTEER("Volunteer"),
    COORDINATOR("Coordinator"),
    SUPER_COORDINATOR("Super coordinator");

    private final String label;

    UserRole(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }
}
