package com.example.tiendagajo.dao;

import com.example.tiendagajo.model.Instrumento;
import java.util.List;

public interface InstrumentoDAO {

    List<Instrumento> obtenerTodos() throws PersistenciaException;

    void insertar(Instrumento instrumento) throws PersistenciaException;

    void actualizar(Instrumento instrumento) throws PersistenciaException;

    void eliminar(int id) throws PersistenciaException;
}