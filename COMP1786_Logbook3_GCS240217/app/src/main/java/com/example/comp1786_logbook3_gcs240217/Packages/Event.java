package com.example.comp1786_logbook3_gcs240217.Packages;

import java.io.Serializable;

public class Event implements Serializable {
    private long id;
    private String name;
    private String description;
    private String date;
    private String location;
    private String organiser;
    private String Type;
    private String status;

    // Empty constructor
    public Event() {
    }

    // Parameterized constructor without ID (for creating new events)
    public Event(String name, String description, String date, String location, String organiser, String type, String status) {
        this.name = name;
        this.description = description;
        this.date = date;
        this.location = location;
        this.organiser = organiser;
        this.Type = type;
        this.status = status;
    }

    // Parameterized constructor with ID (for database records)
    public Event(long id, String name, String description, String date, String location, String organiser, String type, String status) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.date = date;
        this.location = location;
        this.organiser = organiser;
        this.Type = type;
        this.status = status;
    }

    // Getters and Setters
    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
