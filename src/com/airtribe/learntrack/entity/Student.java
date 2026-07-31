package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName, String email, String batch) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = true; // new students are active by default
    }

    public Student(int id, String firstName, String lastName, String batch) {
        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = true;
    }

    @Override
    public String getDisplayName() {
        return getFirstName() + " " + getLastName() + " (Batch: " + batch + ")";
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        String email = getEmail();
        String emailDisplay = (email != null && !email.isEmpty()) ? email : "N/A";
        return "ID: " + getId() +
                " | Name: " + getFirstName() + " " + getLastName() +
                " | Email: " + emailDisplay +
                " | Batch: " + batch +
                " | Active: " + active;
    }
}