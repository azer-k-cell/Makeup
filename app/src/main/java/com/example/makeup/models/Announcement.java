package com.example.makeup.models;

public class Announcement {
    private String id;
    private String text;
    private String audience; // Cohort 1, Cohort 2, Everyone
    private String sender;
    private String timestamp;
    private boolean isScheduled;
    private boolean isAppNotice;
    private boolean read;

    public Announcement(String id, String text, String audience, String sender, String timestamp, boolean isScheduled, boolean isAppNotice) {
        this.id = id;
        this.text = text;
        this.audience = audience;
        this.sender = sender;
        this.timestamp = timestamp;
        this.isScheduled = isScheduled;
        this.isAppNotice = isAppNotice;
        this.read = false;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public String getAudience() { return audience; }
    public String getSender() { return sender; }
    public String getTimestamp() { return timestamp; }
    public boolean isScheduled() { return isScheduled; }
    public boolean isAppNotice() { return isAppNotice; }
    public boolean isRead() { return read; }
    public void setRead(boolean read) { this.read = read; }
}
