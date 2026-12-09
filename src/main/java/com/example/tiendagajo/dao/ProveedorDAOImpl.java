package com.example.tiendagajo.dao;

import com.example.tiendagajo.conexion.ConexionBD;
import com.example.tiendagajo.model.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ProveedorDAOImpl implements ProveedorDAO {

    @Override
    public List<Proveedor> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT id, nombre FROM proveedor ORDER BY nombre";
        List<Proveedor> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(new Proveedor(rs.getInt("id"), rs.getString("nombre")));
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("Error al consultar la lista de proveedores.", e);
        }
    }
}