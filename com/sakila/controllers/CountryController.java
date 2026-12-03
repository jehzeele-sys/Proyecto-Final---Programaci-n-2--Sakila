package com.sakila.controllers;

import com.sakila.data.DataContext;
import com.sakila.models.Country;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CountryController extends DataContext<Country> {

    public CountryController() {
        super();
        super.nombreTabla = "country";
        super.llavePrimaria = "country_id";
    }

    @Override
    protected String generarInsert(Country pais) {
        return "INSERT INTO country (country, last_update) VALUES (?, ?)";
    }

    @Override
    protected void asignarValoresInsert(PreparedStatement ps, Country pais) throws SQLException {
        ps.setString(1, pais.getCountry());
        ps.setTimestamp(2, pais.getLastUpdate());
    }

    @Override
    protected String generarUpdate(Country pais) {
        return "UPDATE country SET country=?, last_update=? WHERE country_id=?";
    }

    @Override
    protected void asignarValoresUpdate(PreparedStatement ps, Country pais) throws SQLException {
        ps.setString(1, pais.getCountry());
        ps.setTimestamp(2, new java.sql.Timestamp(System.currentTimeMillis()));
        ps.setInt(3, pais.getCountryId());
    }

    @Override
    protected Country mapearDesdeResultSet(ResultSet rs) throws SQLException {
        Country pais = new Country();
        pais.setCountryId(rs.getInt("country_id"));
        pais.setCountry(rs.getString("country"));
        pais.setLastUpdate(rs.getTimestamp("last_update"));
        return pais;
    }
}
