package com.example.stylist.domain;

import jakarta.persistence.*;

@Entity
public class Garment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;         // "black blazer"
    private String category;     // blazer, dress, heels, jeans, skirt, top
    private String color;        // black, navy, emerald
    private String material;     // wool, silk, cotton
    private String pattern;      // solid, striped, floral
    private String formality;    // casual, smart-casual, formal
    private String season;       // all, spring, summer, fall, winter
    private String notes;        // fit, silhouette, vibe

    // getters/setters omitted for brevity

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getPattern() {
        return pattern;
    }

    public void setPattern(String pattern) {
        this.pattern = pattern;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    public String getFormality() {
        return formality;
    }

    public void setFormality(String formality) {
        this.formality = formality;
    }

    public String getSeason() {
        return season;
    }

    public void setSeason(String season) {
        this.season = season;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }
}