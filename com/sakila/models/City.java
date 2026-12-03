package com.sakila.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class City {
    private int cityId;
    private String city;
    private Country country; // ← Agregación: una ciudad TIENE un país
    private Timestamp lastUpdate;

    public City() {}

    public City(String city, Country country) {
        this.city = city;
        this.country = country;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public int getCityId() { return cityId; }
    public void setCityId(int cityId) { this.cityId = cityId; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public Country getCountry() { return country; }
    public void setCountry(Country country) { this.country = country; }
    public Timestamp getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(Timestamp lastUpdate) { this.lastUpdate = lastUpdate; }

    @Override
    public String toString() {
        return "ID: " + cityId + " | Ciudad: " + city + " | País: " 
            + (country != null ? country.getCountry() : "Desconocido");
    }
}
