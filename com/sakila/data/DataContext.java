package com.sakila.data;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public abstract class DataContext<T> implements iDatapost<T> {
    protected String nombreTabla;
    protected String llavePrimaria;

    public DataContext() {
        this.nombreTabla = "";
        this.llavePrimaria = "";
    }

    protected Connection getConexion() {
        return ConexionJDBC.conectar();
    }

    protected void cerrarConexion(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.out.println("Error al cerrar conexion: " + e.getMessage());
            }
        }
    }

    @Override
    public final boolean post(T objeto) {
        Connection conexion = getConexion();
        if (conexion == null) return false;
        try {
            String sql = generarInsert(objeto);
            PreparedStatement ps = conexion.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            asignarValoresInsert(ps, objeto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al insertar: " + e.getMessage());
            return false;
        } finally {
            cerrarConexion(conexion);
        }
    }

    @Override
    public final T get(int id) {
        Connection conexion = getConexion();
        if (conexion == null) return null;
        try {
            String sql = "SELECT * FROM " + nombreTabla + " WHERE " + llavePrimaria + " = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearDesdeResultSet(rs);
            }
        } catch (SQLException e) {
            System.out.println("Error al buscar: " + e.getMessage());
        } finally {
            cerrarConexion(conexion);
        }
        return null;
    }

    @Override
    public final List<T> get() {
        return get(true);
    }

    @Override
    public final List<T> get(boolean soloActivos) {
        List<T> lista = new ArrayList<>();
        Connection conexion = getConexion();
        if (conexion == null) return lista;
        try {
            String sql = "SELECT * FROM " + nombreTabla;
            PreparedStatement ps = conexion.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                lista.add(mapearDesdeResultSet(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error al listar: " + e.getMessage());
        } finally {
            cerrarConexion(conexion);
        }
        return lista;
    }

    @Override
    public final boolean put(T objeto) {
        Connection conexion = getConexion();
        if (conexion == null) return false;
        try {
            String sql = generarUpdate(objeto);
            PreparedStatement ps = conexion.prepareStatement(sql);
            asignarValoresUpdate(ps, objeto);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al actualizar: " + e.getMessage());
            return false;
        } finally {
            cerrarConexion(conexion);
        }
    }

    @Override
    public final boolean delete(int id) {
        Connection conexion = getConexion();
        if (conexion == null) return false;
        try {
            String sql = "DELETE FROM " + nombreTabla + " WHERE " + llavePrimaria + " = ?";
            PreparedStatement ps = conexion.prepareStatement(sql);
            ps.setInt(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error al eliminar: " + e.getMessage());
            return false;
        } finally {
            cerrarConexion(conexion);
        }
    }

    protected abstract String generarInsert(T objeto);
    protected abstract void asignarValoresInsert(PreparedStatement ps, T objeto) throws SQLException;
    protected abstract String generarUpdate(T objeto);
    protected abstract void asignarValoresUpdate(PreparedStatement ps, T objeto) throws SQLException;
    protected abstract T mapearDesdeResultSet(ResultSet rs) throws SQLException;
}
