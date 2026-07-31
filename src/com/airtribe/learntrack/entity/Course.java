package com.airtribe.learntrack.entity;

public class Course {
    private final int id;
    private String courseName;
    private String description;
    private int durationInWeeks;
    private boolean active;

    public Course(int id, String courseName, String description, int durationInWeeks) {
        this.id = id;
        this.courseName = courseName;
        this.description = description;
        setDurationInWeeks(durationInWeeks);
        this.active = true;
    }

    public Course(int id, String courseName, int durationInWeeks) {
        this(id, courseName, "", durationInWeeks);
    }

    public int getId() { return id; }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public int getDurationInWeeks() {
        return durationInWeeks;
    }

    public void setDurationInWeeks(int durationInWeeks) {
        if (durationInWeeks <= 0) {
            throw new IllegalArgumentException("Duration must be greater than 0.");
        }
        this.durationInWeeks = durationInWeeks;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Course: " + courseName +
                " | Description: " + description +
                " | Duration: " + durationInWeeks + " weeks" +
                " | Active: " + active;
    }
}