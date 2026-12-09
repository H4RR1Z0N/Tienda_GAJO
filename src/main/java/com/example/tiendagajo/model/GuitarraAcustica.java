package com.example.tiendagajo.model;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;


public class GuitarraAcustica extends Instrumento {

    public static final String TIPO = "Guitarra Acústica";
    public static final String PREFIJO_CODIGO = "AC-";
    public static final String PATRON_CODIGO = "AC-\\d{4}";
    public static final List<String> TIPOS_CAJA =
            Collections.unmodifiableList(Arrays.asList("Clásica", "Electroacústica"));
    public static final List<String> MATERIALES_TAPA =
            Collections.unmodifiableList(Arrays.asList("Abeto", "Caoba"));
    private static final double RECARGO_ELECTROACUSTICA = 25000.0;

    private String codigo;
    private String tipoCaja;
    private String materialTapa;

    public GuitarraAcustica(String codigo, String marca, String modelo, int anioFabricacion,
                            double precioBase, String estado,
                            String tipoCaja, String materialTapa) {
        super(marca, modelo, anioFabricacion, precioBase, estado);
        setCodigo(codigo);
        setTipoCaja(tipoCaja);
        setMaterialTapa(materialTapa);
    }

    @Override
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if (codigo == null) {
            throw new IllegalArgumentException("El código de guitarra acústica no puede estar vacío.");
        }
        String normalizado = codigo.trim().toUpperCase();
        if (!normalizado.matches(PATRON_CODIGO)) {
            throw new IllegalArgumentException("El código de guitarra acústica debe tener el formato AC-xxxx (4 números).");
        }
        this.codigo = normalizado;
    }

    public String getTipoCaja() {
        return tipoCaja;
    }

    public void setTipoCaja(String tipoCaja) {
        if (tipoCaja == null || !TIPOS_CAJA.contains(tipoCaja)) {
            throw new IllegalArgumentException("Selecciona un tipo de caja válido.");
        }
        this.tipoCaja = tipoCaja;
    }

    public String getMaterialTapa() {
        return materialTapa;
    }

    public void setMaterialTapa(String materialTapa) {
        if (materialTapa == null || !MATERIALES_TAPA.contains(materialTapa)) {
            throw new IllegalArgumentException("Selecciona un material de tapa válido.");
        }
        this.materialTapa = materialTapa;
    }

    @Override
    public String getTipo() {
        return TIPO;
    }

    @Override
    public double calcularPrecioFinal() {
        double total = getPrecioBase();
        if ("Electroacústica".equals(tipoCaja)) {
            total += RECARGO_ELECTROACUSTICA;
        }
        return total;
    }
}
