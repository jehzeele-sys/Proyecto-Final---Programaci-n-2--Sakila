package com.sakila.controllers;

import com.sakila.data.DataContext;
import com.sakila.models.Category;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CategoryController extends DataContext<Category> {

    public CategoryController() {
        super();
        super.nombreTabla = "category";
        super.llavePrimaria = "category_id";
    }

    @Override
    protected String generarInsert(Category cat) {
        return "INSERT INTO category (name, last_update) VALUES (?, ?)";
    }

    @Override
    protected void asignarValoresInsert(PreparedStatement ps, Category cat) throws SQLException {
        ps.setString(1, cat.getName());
        ps.setTimestamp(2, cat.getLastUpdate());
    }

    @Override
    protected String generarUpdate(Category cat) {
        return "UPDATE category SET name=?, last_update=? WHERE category_id=?";
    }

    @Override
    protected void asignarValoresUpdate(PreparedStatement ps, Category cat) throws SQLException {
        ps.setString(1, cat.getName());
        ps.setTimestamp(2, new java.sql.Timestamp(System.currentTimeMillis()));
        ps.setInt(3, cat.getCategoryId());
    }

    @Override
    protected Category mapearDesdeResultSet(ResultSet rs) throws SQLException {
        Category cat = new Category();
        cat.setCategoryId(rs.getInt("category_id"));
        cat.setName(rs.getString("name"));
        cat.setLastUpdate(rs.getTimestamp("last_update"));
        return cat;
    }
}
