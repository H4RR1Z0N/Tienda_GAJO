package com.example.tiendagajo.model;

import java.util.Objects;

public class Proveedor {
    private int id;
    private String nombre;

    public Proveedor() {
    }

    public Proveedor(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Fundamental: esto es lo que mostrará el ComboBox en la vista
    @Override
    public String toString() {
        return nombre;
    }

    // Necesario para que el ComboBox seleccione el proveedor correcto al editar
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Proveedor proveedor = (Proveedor) o;
        return id == proveedor.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}