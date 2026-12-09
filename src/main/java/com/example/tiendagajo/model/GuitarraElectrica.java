package com.example.tiendagajo.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class GuitarraElectrica extends Instrumento implements Calibrable {

    public static final String TIPO = "Guitarra Eléctrica";
    public static final String PREFIJO_CODIGO = "EL-";
    public static final String PATRON_CODIGO = "EL-\\d{4}";
    public static final List<Integer> CANTIDADES_CAPSULAS =
            Collections.unmodifiableList(Arrays.asList(1, 2, 3));
    public static final List<String> TIPOS_PUENTE =
            Collections.unmodifiableList(Arrays.asList("Fijo", "Trémolo"));
    private static final double VALOR_POR_CAPSULA = 15000.0;

    private String codigo;
    private int cantidadCapsulas;
    private String tipoPuente;
    private boolean requiereCalibracion;

    public GuitarraElectrica(String codigo, String marca, String modelo, int anioFabricacion,
                             double precioBase, String estado,
                             int cantidadCapsulas, String tipoPuente, boolean requiereCalibracion) {
        super(marca, modelo, anioFabricacion, precioBase, estado);
        setCodigo(codigo);
        setCantidadCapsulas(cantidadCapsulas);
        setTipoPuente(tipoPuente);
        this.requiereCalibracion = requiereCalibracion;
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("El código de guitarra eléctrica no puede estar vacío.");
        }
        String normalizado = codigo.trim().toUpperCase();
        if (!normalizado.matches(PATRON_CODIGO)) {
            throw new IllegalArgumentException("El código de guitarra eléctrica debe tener el formato EL-xxxx (4 números).");
        }
        this.codigo = normalizado;
    }

    public int getCantidadCapsulas() {
        return cantidadCapsulas;
    }

    public void setCantidadCapsulas(int cantidadCapsulas) {
        if (!CANTIDADES_CAPSULAS.contains(cantidadCapsulas)) {
            throw new IllegalArgumentException("La cantidad de cápsulas debe ser 1, 2 o 3.");
        }
        this.cantidadCapsulas = cantidadCapsulas;
    }

    public String getTipoPuente() {
        return tipoPuente;
    }

    public void setTipoPuente(String tipoPuente) {
        if (tipoPuente == null || !TIPOS_PUENTE.contains(tipoPuente)) {
            throw new IllegalArgumentException("Selecciona un tipo de puente válido.");
        }
        this.tipoPuente = tipoPuente;
    }

    @Override
    public boolean isRequiereCalibracion() {
        return requiereCalibracion;
    }

    @Override
    public void setRequiereCalibracion(boolean requiereCalibracion) {
        this.requiereCalibracion = requiereCalibracion;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularPrecioFinal() {
        return getPrecioBase() + (VALOR_POR_CAPSULA * cantidadCapsulas);
    }
}