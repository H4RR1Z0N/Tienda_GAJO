package com.example.tiendagajo.dao;

import com.example.tiendagajo.conexion.ConexionBD;
import com.example.tiendagajo.model.GuitarraAcustica;
import com.example.tiendagajo.model.GuitarraElectrica;
import com.example.tiendagajo.model.Instrumento;
import com.example.tiendagajo.model.Proveedor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

public class InstrumentoDAOImpl implements InstrumentoDAO {

    private static final int TIPO_ACUSTICA = 1;
    private static final int TIPO_ELECTRICA = 2;

    @Override
    public List<Instrumento> obtenerTodos() throws PersistenciaException {
        String sql = "SELECT g.id, g.id_tipo, g.id_proveedor, p.nombre AS proveedor_nombre, "
                + "g.marca, g.modelo, g.anio_fabricacion, g.precio_base, g.estado, "
                + "g.codigo, g.tipo_caja, g.material_tapa, g.cantidad_capsulas, g.tipo_puente, "
                + "g.requiere_calibracion "
                + "FROM guitarra_tienda g "
                + "LEFT JOIN proveedor p ON g.id_proveedor = p.id "
                + "ORDER BY g.id";

        List<Instrumento> lista = new ArrayList<>();

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                int idTipo = rs.getInt("id_tipo");
                String marca = rs.getString("marca");
                String modelo = rs.getString("modelo");
                int anioFabricacion = rs.getInt("anio_fabricacion");
                double precioBase = rs.getDouble("precio_base");
                String estado = rs.getString("estado");
                String codigo = rs.getString("codigo");

                Instrumento instrumento;
                if (idTipo == TIPO_ACUSTICA) {
                    instrumento = new GuitarraAcustica(
                            codigo,
                            marca,
                            modelo,
                            anioFabricacion,
                            precioBase,
                            estado,
                            rs.getString("tipo_caja"),
                            rs.getString("material_tapa")
                    );
                } else {
                    instrumento = new GuitarraElectrica(
                            codigo,
                            marca,
                            modelo,
                            anioFabricacion,
                            precioBase,
                            estado,
                            rs.getInt("cantidad_capsulas"),
                            rs.getString("tipo_puente"),
                            rs.getBoolean("requiere_calibracion")
                    );
                }
                instrumento.setId(id);

                // Mapear el Proveedor obtenido del JOIN
                int idProv = rs.getInt("id_proveedor");
                String nomProv = rs.getString("proveedor_nombre");
                if (idProv > 0) {
                    instrumento.setProveedor(new Proveedor(idProv, nomProv));
                }

                lista.add(instrumento);
            }
            return lista;
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible obtener la lista de guitarras desde la base de datos.", e);
        }
    }

    @Override
    public void insertar(Instrumento instrumento) throws PersistenciaException {
        String sql = "INSERT INTO guitarra_tienda (id_tipo, id_proveedor, marca, modelo, anio_fabricacion, precio_base, estado, "
                + "codigo, tipo_caja, material_tapa, cantidad_capsulas, tipo_puente, "
                + "requiere_calibracion) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            int idTipo = (instrumento instanceof GuitarraAcustica) ? TIPO_ACUSTICA : TIPO_ELECTRICA;
            ps.setInt(1, idTipo);

            // Asignar ID de proveedor
            if (instrumento.getProveedor() != null) {
                ps.setInt(2, instrumento.getProveedor().getId());
            } else {
                throw new SQLException("El proveedor no puede ser nulo.");
            }

            ps.setString(3, instrumento.getMarca());
            ps.setString(4, instrumento.getModelo());
            ps.setInt(5, instrumento.getAnioFabricacion());
            ps.setDouble(6, instrumento.getPrecioBase());
            ps.setString(7, instrumento.getEstado());
            ps.setString(8, instrumento.getCodigo());

            if (instrumento instanceof GuitarraAcustica) {
                GuitarraAcustica acustica = (GuitarraAcustica) instrumento;
                ps.setString(9, acustica.getTipoCaja());
                ps.setString(10, acustica.getMaterialTapa());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.BOOLEAN);
            } else if (instrumento instanceof GuitarraElectrica) {
                GuitarraElectrica electrica = (GuitarraElectrica) instrumento;
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
                ps.setInt(11, electrica.getCantidadCapsulas());
                ps.setString(12, electrica.getTipoPuente());
                ps.setBoolean(13, electrica.isRequiereCalibracion());
            }

            ps.executeUpdate();

            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    instrumento.setId(keys.getInt(1));
                } else {
                    throw new SQLException("No se obtuvo el identificador generado del instrumento.");
                }
            }
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible registrar el instrumento en la base de datos.", e);
        }
    }

    @Override
    public void actualizar(Instrumento instrumento) throws PersistenciaException {
        String sql = "UPDATE guitarra_tienda "
                + "SET id_tipo = ?, id_proveedor = ?, marca = ?, modelo = ?, anio_fabricacion = ?, "
                + "precio_base = ?, estado = ?, codigo = ?, tipo_caja = ?, "
                + "material_tapa = ?, cantidad_capsulas = ?, tipo_puente = ?, "
                + "requiere_calibracion = ? "
                + "WHERE id = ?";

        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            int idTipo = (instrumento instanceof GuitarraAcustica) ? TIPO_ACUSTICA : TIPO_ELECTRICA;
            ps.setInt(1, idTipo);

            if (instrumento.getProveedor() != null) {
                ps.setInt(2, instrumento.getProveedor().getId());
            } else {
                throw new SQLException("El proveedor no puede ser nulo.");
            }

            ps.setString(3, instrumento.getMarca());
            ps.setString(4, instrumento.getModelo());
            ps.setInt(5, instrumento.getAnioFabricacion());
            ps.setDouble(6, instrumento.getPrecioBase());
            ps.setString(7, instrumento.getEstado());
            ps.setString(8, instrumento.getCodigo());

            if (instrumento instanceof GuitarraAcustica) {
                GuitarraAcustica acustica = (GuitarraAcustica) instrumento;
                ps.setString(9, acustica.getTipoCaja());
                ps.setString(10, acustica.getMaterialTapa());
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.BOOLEAN);
            } else if (instrumento instanceof GuitarraElectrica) {
                GuitarraElectrica electrica = (GuitarraElectrica) instrumento;
                ps.setNull(9, Types.VARCHAR);
                ps.setNull(10, Types.VARCHAR);
                ps.setInt(11, electrica.getCantidadCapsulas());
                ps.setString(12, electrica.getTipoPuente());
                ps.setBoolean(13, electrica.isRequiereCalibracion());
            }

            ps.setInt(14, instrumento.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible actualizar los datos del instrumento.", e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {
        String sql = "DELETE FROM guitarra_tienda WHERE id = ?";
        try (Connection conn = ConexionBD.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new PersistenciaException("No fue posible eliminar el instrumento.", e);
        }
    }
}