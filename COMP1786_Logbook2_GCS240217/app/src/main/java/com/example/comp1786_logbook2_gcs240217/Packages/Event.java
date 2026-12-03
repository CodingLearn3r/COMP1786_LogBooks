package com.example.comp1786_logbook2_gcs240217.Packages;

import java.io.Serializable;

public class Event implements Serializable {
    private String name;
    private String description;
    private String date;
    private String location;
    private String organiser;
    private String Type;

    // Empty constructor
    public Event() {
    }

    // Parameterized constructor
    public Event(String name, String description, String date, String location, String organiser, String type) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.location = location;
        this.organiser = organiser;
        this.Type = type;
    }

    // Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getOrganiser() {
        return organiser;
    }

    public void setOrganiser(String organiser) {
        this.organiser = organiser;
    }

    public String getType() {
        return Type;
    }

    public void setType(String type) {
        Type = type;
    }
}
