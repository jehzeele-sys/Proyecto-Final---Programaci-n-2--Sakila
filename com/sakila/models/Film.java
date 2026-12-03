package com.sakila.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class Film {
    private int filmId;
    private String title;
    private String description;
    private int releaseYear;
    private Category category;
    private int rentalDuration;
    private double rentalRate;
    private int length;
    private Timestamp lastUpdate;

    public Film() {}

    public Film(String title, String description, int releaseYear, Category category,
                int rentalDuration, double rentalRate, int length) {
        this.title = title;
        this.description = description;
        this.releaseYear = releaseYear;
        this.category = category;
        this.rentalDuration = rentalDuration;
        this.rentalRate = rentalRate;
        this.length = length;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public int getFilmId() { return filmId; }
    public void setFilmId(int filmId) { this.filmId = filmId; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public int getReleaseYear() { return releaseYear; }
    public void setReleaseYear(int releaseYear) { this.releaseYear = releaseYear; }
    public Category getCategory() { return category; }
    public void setCategory(Category category) { this.category = category; }
    public int getRentalDuration() { return rentalDuration; }
    public void setRentalDuration(int rentalDuration) { this.rentalDuration = rentalDuration; }
    public double getRentalRate() { return rentalRate; }
    public void setRentalRate(double rentalRate) { this.rentalRate = rentalRate; }
    public int getLength() { return length; }
    public void setLength(int length) { this.length = length; }
    public Timestamp getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(Timestamp lastUpdate) { this.lastUpdate = lastUpdate; }

    @Override
    public String toString() {
        return "ID: " + filmId + " | Título: " + title + " | Año: " + releaseYear
            + " | Categoría: " + (category != null ? category.getName() : "N/A")
            + " | Duración: " + length + " min | Precio: $" + rentalRate;
    }
}
