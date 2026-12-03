package com.sakila.models;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class Category {
    private int categoryId;
    private String name;
    private Timestamp lastUpdate;

    public Category() {}

    public Category(String name) {
        this.name = name;
        this.lastUpdate = new Timestamp(System.currentTimeMillis());
    }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public Timestamp getLastUpdate() { return lastUpdate; }
    public void setLastUpdate(Timestamp lastUpdate) { this.lastUpdate = lastUpdate; }

    @Override
    public String toString() {
        return "ID: " + categoryId + " | Categoría: " + name;
    }
}
