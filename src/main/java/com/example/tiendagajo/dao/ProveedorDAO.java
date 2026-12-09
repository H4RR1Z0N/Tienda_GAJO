package com.example.tiendagajo.dao;

import com.example.tiendagajo.model.Proveedor;
import java.util.List;

public interface ProveedorDAO {
    List<Proveedor> obtenerTodos() throws PersistenciaException;
}