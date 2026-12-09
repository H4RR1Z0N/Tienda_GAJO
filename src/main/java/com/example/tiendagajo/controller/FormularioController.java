package com.example.tiendagajo.controller;

import com.example.tiendagajo.HelloApplication;
import com.example.tiendagajo.dao.InstrumentoDAO;
import com.example.tiendagajo.dao.InstrumentoDAOImpl;
import com.example.tiendagajo.dao.PersistenciaException;
import com.example.tiendagajo.dao.ProveedorDAO;
import com.example.tiendagajo.dao.ProveedorDAOImpl;
import com.example.tiendagajo.model.GuitarraAcustica;
import com.example.tiendagajo.model.GuitarraElectrica;
import com.example.tiendagajo.model.Instrumento;
import com.example.tiendagajo.model.Proveedor;
import java.io.IOException;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class FormularioController {

    private final InstrumentoDAO dao = new InstrumentoDAOImpl();
    private final ProveedorDAO proveedorDao = new ProveedorDAOImpl();

    @FXML private Label lblTituloFormulario;
    @FXML private ComboBox<String> cbTipo;
    @FXML private TextField txtMarca;
    @FXML private TextField txtModelo;
    @FXML private TextField txtAnio;
    @FXML private TextField txtPrecioBase;
    @FXML private ComboBox<String> cbEstado;
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<Proveedor> cbProveedor; // <-- NUEVO
    @FXML private ComboBox<String> cbTipoCaja;
    @FXML private ComboBox<String> cbMaterialTapa;
    @FXML private ComboBox<Integer> cbCapsulas;
    @FXML private ComboBox<String> cbTipoPuente;
    @FXML private CheckBox chkRequiereCalibracion;
    @FXML private Button btnGuardar;
    @FXML private Label lblMensaje;

    private Instrumento instrumentoEnEdicion;

    @FXML
    private void initialize() {
        cbTipo.setItems(FXCollections.observableArrayList(GuitarraAcustica.TIPO, GuitarraElectrica.TIPO));
        cbTipo.valueProperty().addListener((obs, anterior, actual) -> actualizarCamposPorTipo());

        cbEstado.setItems(FXCollections.observableArrayList(Instrumento.ESTADOS));
        cbTipoCaja.setItems(FXCollections.observableArrayList(GuitarraAcustica.TIPOS_CAJA));
        cbMaterialTapa.setItems(FXCollections.observableArrayList(GuitarraAcustica.MATERIALES_TAPA));
        cbCapsulas.setItems(FXCollections.observableArrayList(GuitarraElectrica.CANTIDADES_CAPSULAS));
        cbTipoPuente.setItems(FXCollections.observableArrayList(GuitarraElectrica.TIPOS_PUENTE));

        // Cargar proveedores desde la BD
        try {
            cbProveedor.setItems(FXCollections.observableArrayList(proveedorDao.obtenerTodos()));
        } catch (PersistenciaException e) {
            mostrarError("No se pudieron cargar los proveedores: " + e.getMessage());
        }

        prepararModoRegistro();
    }

    public void setInstrumentoEnEdicion(Instrumento instrumento) {
        this.instrumentoEnEdicion = instrumento;
        if (instrumento == null) {
            prepararModoRegistro();
            return;
        }

        lblTituloFormulario.setText("Modificar guitarra");
        btnGuardar.setText("Guardar cambios");

        cbTipo.setValue(instrumento.getTipo());
        cbTipo.setDisable(true);
        txtMarca.setText(instrumento.getMarca());
        txtModelo.setText(instrumento.getModelo());
        txtAnio.setText(String.valueOf(instrumento.getAnioFabricacion()));
        txtPrecioBase.setText(String.valueOf(instrumento.getPrecioBase()));
        cbEstado.setValue(instrumento.getEstado());
        txtCodigo.setText(instrumento.getCodigo());
        cbProveedor.setValue(instrumento.getProveedor()); // <-- SELECCIONA EL PROVEEDOR ACTUAL

        if (instrumento instanceof GuitarraAcustica) {
            GuitarraAcustica acustica = (GuitarraAcustica) instrumento;
            cbTipoCaja.setValue(acustica.getTipoCaja());
            cbMaterialTapa.setValue(acustica.getMaterialTapa());
        } else if (instrumento instanceof GuitarraElectrica) {
            GuitarraElectrica electrica = (GuitarraElectrica) instrumento;
            cbCapsulas.setValue(electrica.getCantidadCapsulas());
            cbTipoPuente.setValue(electrica.getTipoPuente());
            chkRequiereCalibracion.setSelected(electrica.isRequiereCalibracion());
        }
        actualizarCamposPorTipo();
    }

    @FXML
    private void onGuardar() {
        Instrumento instrumento;
        try {
            instrumento = crearInstrumentoDesdeFormulario();
        } catch (IllegalArgumentException e) {
            mostrarError(e.getMessage());
            return;
        }

        try {
            if (instrumentoEnEdicion == null) {
                dao.insertar(instrumento);
                volverAPrincipal(instrumento.getCodigo() + " registrada correctamente.");
            } else {
                instrumento.setId(instrumentoEnEdicion.getId());
                dao.actualizar(instrumento);
                volverAPrincipal(instrumento.getCodigo() + " actualizada correctamente.");
            }
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    @FXML
    private void onVolver() {
        volverAPrincipal(null);
    }

    private void volverAPrincipal(String mensaje) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("main-view.fxml"));
            Parent root = loader.load();

            MainController mainController = loader.getController();
            mainController.setMensajeInicial(mensaje);

            Stage stage = (Stage) btnGuardar.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Tienda Gajo - Inventario y Ventas");
        } catch (IOException e) {
            mostrarError("No fue posible volver a la pantalla principal: " + e.getMessage());
        }
    }

    private Instrumento crearInstrumentoDesdeFormulario() {
        String tipo = cbTipo.getValue();
        if (tipo == null) {
            throw new IllegalArgumentException("Selecciona el tipo de guitarra.");
        }
        String marca = txtMarca.getText();
        String modelo = txtModelo.getText();
        int anio = leerEntero(txtAnio.getText(), "El año de fabricación debe ser un número entero.");
        double precioBase = leerDecimal(txtPrecioBase.getText(), "El precio base debe ser un número válido.");
        String estado = cbEstado.getValue();
        String codigo = txtCodigo.getText();

        Proveedor proveedor = cbProveedor.getValue();
        if (proveedor == null) {
            throw new IllegalArgumentException("Selecciona un proveedor.");
        }

        Instrumento instrumento;
        if (GuitarraAcustica.TIPO.equals(tipo)) {
            instrumento = new GuitarraAcustica(
                    codigo, marca, modelo, anio, precioBase, estado,
                    cbTipoCaja.getValue(), cbMaterialTapa.getValue()
            );
        } else {
            Integer capsulas = cbCapsulas.getValue();
            if (capsulas == null) {
                throw new IllegalArgumentException("Selecciona la cantidad de cápsulas.");
            }
            instrumento = new GuitarraElectrica(
                    codigo, marca, modelo, anio, precioBase, estado,
                    capsulas, cbTipoPuente.getValue(), chkRequiereCalibracion.isSelected()
            );
        }

        instrumento.setProveedor(proveedor); // <-- ASIGNA EL PROVEEDOR
        return instrumento;
    }

    private int leerEntero(String texto, String mensajeError) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private double leerDecimal(String texto, String mensajeError) {
        try {
            return Double.parseDouble(texto.trim().replace(",", "."));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(mensajeError);
        }
    }

    private void actualizarCamposPorTipo() {
        String tipo = cbTipo.getValue();
        boolean esAcustica = GuitarraAcustica.TIPO.equals(tipo);
        boolean esElectrica = GuitarraElectrica.TIPO.equals(tipo);

        if (esAcustica && (txtCodigo.getText().trim().isEmpty()
                || txtCodigo.getText().trim().equalsIgnoreCase(GuitarraElectrica.PREFIJO_CODIGO))) {
            txtCodigo.setText(GuitarraAcustica.PREFIJO_CODIGO);
            txtCodigo.setPromptText("AC-0000");
        } else if (esElectrica && (txtCodigo.getText().trim().isEmpty()
                || txtCodigo.getText().trim().equalsIgnoreCase(GuitarraAcustica.PREFIJO_CODIGO))) {
            txtCodigo.setText(GuitarraElectrica.PREFIJO_CODIGO);
            txtCodigo.setPromptText("EL-0000");
        }

        cbTipoCaja.setDisable(!esAcustica);
        cbMaterialTapa.setDisable(!esAcustica);
        cbCapsulas.setDisable(!esElectrica);
        cbTipoPuente.setDisable(!esElectrica);
        chkRequiereCalibracion.setDisable(!esElectrica);
    }

    private void prepararModoRegistro() {
        instrumentoEnEdicion = null;
        lblTituloFormulario.setText("Registrar guitarra");
        btnGuardar.setText("Guardar");
        cbTipo.setDisable(false);
        cbTipo.setValue(null);
        cbProveedor.setValue(null); // <-- RESET
        txtMarca.clear();
        txtModelo.clear();
        txtAnio.clear();
        txtPrecioBase.clear();
        cbEstado.setValue(Instrumento.ESTADO_INICIAL);
        txtCodigo.clear();
        txtCodigo.setPromptText("AC-0000 o EL-0000");
        cbTipoCaja.setValue(null);
        cbMaterialTapa.setValue(null);
        cbCapsulas.setValue(null);
        cbTipoPuente.setValue(null);
        chkRequiereCalibracion.setSelected(false);
        actualizarCamposPorTipo();
    }

    private void mostrarError(String mensaje) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: #fde8e8; "
                + "-fx-border-color: #e05252; -fx-text-fill: #8a1f1f;");
        lblMensaje.setText(mensaje);
    }
}