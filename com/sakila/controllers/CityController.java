package com.sakila.controllers;

import com.sakila.data.DataContext;
import com.sakila.models.City;
import com.sakila.models.Country;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CityController extends DataContext<City> {

    public CityController() {
        super();
        super.nombreTabla = "city";
        super.llavePrimaria = "city_id";
    }

    @Override
    protected String generarInsert(City ciudad) {
        return "INSERT INTO city (city, country_id, last_update) VALUES (?, ?, ?)";
    }

    @Override
    protected void asignarValoresInsert(PreparedStatement ps, City ciudad) throws SQLException {
        ps.setString(1, ciudad.getCity());
        ps.setInt(2, ciudad.getCountry().getCountryId());
        ps.setTimestamp(3, ciudad.getLastUpdate());
    }

    @Override
    protected String generarUpdate(City ciudad) {
        return "UPDATE city SET city=?, country_id=?, last_update=? WHERE city_id=?";
    }

    @Override
    protected void asignarValoresUpdate(PreparedStatement ps, City ciudad) throws SQLException {
        ps.setString(1, ciudad.getCity());
        ps.setInt(2, ciudad.getCountry().getCountryId());
        ps.setTimestamp(3, new java.sql.Timestamp(System.currentTimeMillis()));
        ps.setInt(4, ciudad.getCityId());
    }

    @Override
    protected City mapearDesdeResultSet(ResultSet rs) throws SQLException {
        City ciudad = new City();
        ciudad.setCityId(rs.getInt("city_id"));
        ciudad.setCity(rs.getString("city"));
        
        // Cargar el País relacionado (clave foránea)
        int paisId = rs.getInt("country_id");
        CountryController paisCtrl = new CountryController();
        ciudad.setCountry(paisCtrl.get(paisId));
        
        ciudad.setLastUpdate(rs.getTimestamp("last_update"));
        return ciudad;
    }
}
