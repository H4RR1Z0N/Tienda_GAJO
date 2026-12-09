package com.example.tiendagajo.model;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public abstract class Instrumento {

    public static final int ANIO_MINIMO = 1950;
    public static final String ESTADO_INICIAL = "Revisión";
    public static final List<String> ESTADOS =
            Collections.unmodifiableList(Arrays.asList("Revisión", "Disponible", "Vendido"));

    private int id;
    private String marca;
    private String modelo;
    private int anioFabricacion;
    private double precioBase;
    private String estado;

    protected Instrumento(String marca, String modelo, int anioFabricacion,
                          double precioBase, String estado) {
        setMarca(marca);
        setModelo(modelo);
        setAnioFabricacion(anioFabricacion);
        setPrecioBase(precioBase);
        setEstado(estado != null && !estado.trim().isEmpty() ? estado : ESTADO_INICIAL);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if (id < 0) {
            throw new IllegalArgumentException("El identificador no puede ser negativo.");
        }
        this.id = id;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if (marca == null || marca.trim().isEmpty()) {
            throw new IllegalArgumentException("La marca no puede estar vacía.");
        }
        this.marca = marca.trim();
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        if (modelo == null || modelo.trim().isEmpty()) {
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        int anioActual = LocalDate.now().getYear();
        if (anioFabricacion < ANIO_MINIMO || anioFabricacion > anioActual) {
            throw new IllegalArgumentException(
                    "El año de fabricación debe estar entre " + ANIO_MINIMO + " y " + anioActual + "."
            );
        }
        this.anioFabricacion = anioFabricacion;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        }
        this.precioBase = precioBase;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || !ESTADOS.contains(estado)) {
            throw new IllegalArgumentException("Selecciona un estado válido.");
        }
        this.estado = estado;
    }

    public abstract String getTipo();

    public abstract String getCodigo();

    public abstract double calcularPrecioFinal();

    // Agrega el atributo privado:
    private Proveedor proveedor;

    // Agrega los métodos getter y setter:
    public Proveedor getProveedor() {
        return proveedor;
    }

    public void setProveedor(Proveedor proveedor) {
        this.proveedor = proveedor;
    }

}

