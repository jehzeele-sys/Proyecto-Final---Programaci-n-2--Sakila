package com.sakila.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class Country {
    private int countryId;
    private String country;
    private Timestamp lastUpdate;

    public Country() {}

    public Country(String country) {
        this.country = country;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public int getCountryId() {
        return countryId;
    }

    public void setCountryId(int countryId) {
        this.countryId = countryId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public Timestamp getLastUpdate() {
        return lastUpdate;
    }

    public void setLastUpdate(Timestamp lastUpdate) {
        this.lastUpdate = lastUpdate;
    }

    @Override
    public String toString() {
        return "ID: " + countryId + " | Pais: " + country;
    }
}
