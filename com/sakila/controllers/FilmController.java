package com.sakila.controllers;

import com.sakila.data.DataContext;
import com.sakila.models.Film;
import com.sakila.models.Category;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class FilmController extends DataContext<Film> {

    public FilmController() {
        super();
        super.nombreTabla = "film";
        super.llavePrimaria = "film_id";
    }

    @Override
    protected String generarInsert(Film pelicula) {
        return "INSERT INTO film (title, description, release_year, language_id, " +
               "original_language_id, rental_duration, rental_rate, length, " +
               "replacement_cost, rating, last_update) " +
               "VALUES (?, ?, ?, 1, NULL, ?, ?, ?, 19.99, 'G', ?)";
    }

    @Override
    protected void asignarValoresInsert(PreparedStatement ps, Film pelicula) throws SQLException {
        ps.setString(1, pelicula.getTitle());
        ps.setString(2, pelicula.getDescription());
        ps.setInt(3, pelicula.getReleaseYear());
        ps.setInt(4, pelicula.getRentalDuration());
        ps.setDouble(5, pelicula.getRentalRate());
        ps.setInt(6, pelicula.getLength());
        ps.setTimestamp(7, pelicula.getLastUpdate());
    }

    @Override
    protected String generarUpdate(Film pelicula) {
        return "UPDATE film SET title=?, description=?, release_year=?, " +
               "rental_duration=?, rental_rate=?, length=?, last_update=? WHERE film_id=?";
    }

    @Override
    protected void asignarValoresUpdate(PreparedStatement ps, Film pelicula) throws SQLException {
        ps.setString(1, pelicula.getTitle());
        ps.setString(2, pelicula.getDescription());
        ps.setInt(3, pelicula.getReleaseYear());
        ps.setInt(4, pelicula.getRentalDuration());
        ps.setDouble(5, pelicula.getRentalRate());
        ps.setInt(6, pelicula.getLength());
        ps.setTimestamp(7, new java.sql.Timestamp(System.currentTimeMillis()));
        ps.setInt(8, pelicula.getFilmId());
    }

    @Override
    protected Film mapearDesdeResultSet(ResultSet rs) throws SQLException {
        Film pelicula = new Film();
        pelicula.setFilmId(rs.getInt("film_id"));
        pelicula.setTitle(rs.getString("title"));
        pelicula.setDescription(rs.getString("description"));
        pelicula.setReleaseYear(rs.getInt("release_year"));
        pelicula.setRentalDuration(rs.getInt("rental_duration"));
        pelicula.setRentalRate(rs.getDouble("rental_rate"));
        pelicula.setLength(rs.getInt("length"));
        pelicula.setLastUpdate(rs.getTimestamp("last_update"));
        pelicula.setCategory(null);
        return pelicula;
    }

    public double obtenerDuracionPromedio() {
        Connection conexion = getConexion();
        if (conexion == null) return 0;
        try {
            String sql = "SELECT AVG(length) AS promedio FROM film";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("promedio");
            }
        } catch (SQLException e) {
            System.out.println("Error al calcular promedio: " + e.getMessage());
        } finally {
            cerrarConexion(conexion);
        }
        return 0;
    }

    public int contarPeliculas() {
        Connection conexion = getConexion();
        if (conexion == null) return 0;
        try {
            String sql = "SELECT COUNT(*) AS total FROM film";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("total");
            }
        } catch (SQLException e) {
            System.out.println("Error al contar: " + e.getMessage());
        } finally {
            cerrarConexion(conexion);
        }
        return 0;
    }
}
