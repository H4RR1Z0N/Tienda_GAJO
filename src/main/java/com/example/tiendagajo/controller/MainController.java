<<<<<<< HEAD
package com.example.tiendagajo.controller;

import com.example.tiendagajo.HelloApplication;
import com.example.tiendagajo.dao.InstrumentoDAO;
import com.example.tiendagajo.dao.InstrumentoDAOImpl;
import com.example.tiendagajo.dao.PersistenciaException;
import com.example.tiendagajo.model.Instrumento;
import com.example.tiendagajo.model.Proveedor; // <-- 1. IMPORTANTE: Import del modelo
import java.io.IOException;
import java.util.Locale;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class MainController {

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    private final InstrumentoDAO dao = new InstrumentoDAOImpl();

    @FXML private TableView<Instrumento> tabla;
    @FXML private TableColumn<Instrumento, Integer> colId;
    @FXML private TableColumn<Instrumento, String> colTipo;
    @FXML private TableColumn<Instrumento, String> colCodigo;
    @FXML private TableColumn<Instrumento, String> colMarca;
    @FXML private TableColumn<Instrumento, String> colModelo;
    @FXML private TableColumn<Instrumento, String> colEstado;
    @FXML private TableColumn<Instrumento, String> colProveedor; // <-- 2. DECLARACIÓN DE LA COLUMNA
    @FXML private TableColumn<Instrumento, String> colPrecioFinal;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        // 3. ENLACE CON EL OBJETO PROVEEDOR
        colProveedor.setCellValueFactory(c -> {
            Proveedor prov = c.getValue().getProveedor();
            return new SimpleStringProperty(prov != null ? prov.getNombre() : "Sin proveedor");
        });

        colPrecioFinal.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPrecio(c.getValue().calcularPrecioFinal())));
        tabla.setPlaceholder(new Label("No hay guitarras registradas en Tienda Gajo."));

        cargarTabla();
    }

    public void setMensajeInicial(String mensaje) {
        if (mensaje != null && !mensaje.trim().isEmpty()) {
            mostrarExito(mensaje);
        }
    }

    @FXML
    private void onRegistrar() {
        abrirFormulario(null);
    }

    @FXML
    private void onModificar() {
        Instrumento seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona una guitarra de la tabla para modificar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        Instrumento seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona una guitarra de la tabla para eliminar.");
            return;
        }
        try {
            dao.eliminar(seleccionado.getId());
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminada correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void abrirFormulario(Instrumento instrumentoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("formulario-view.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setInstrumentoEnEdicion(instrumentoAEditar);

            Stage stage = (Stage) tabla.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(instrumentoAEditar == null
                    ? "Tienda Gajo - Registrar guitarra"
                    : "Tienda Gajo - Modificar guitarra");
        } catch (IOException e) {
            mostrarError("No fue posible abrir la pantalla de formulario: " + e.getMessage());
        }
    }

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private String describir(Instrumento instrumento) {
        return instrumento.getCodigo() + " - " + instrumento.getMarca() + " " + instrumento.getModelo();
    }

    private String formatearPrecio(double precio) {
        return String.format(LOCALE_CL, "$%,.0f", precio);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#14532d", "#22c55e", "#dcfce7");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#7f1d1d", "#ef4444", "#fee2e2");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
=======
package com.example.tiendagajo.controller;

import com.example.tiendagajo.HelloApplication;
import com.example.tiendagajo.dao.InstrumentoDAO;
import com.example.tiendagajo.dao.InstrumentoDAOImpl;
import com.example.tiendagajo.dao.PersistenciaException;
import com.example.tiendagajo.model.Instrumento;
import com.example.tiendagajo.model.Proveedor; // <-- 1. IMPORTANTE: Import del modelo
import java.io.IOException;
import java.util.Locale;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

public class MainController {

    private static final Locale LOCALE_CL = Locale.forLanguageTag("es-CL");

    private final InstrumentoDAO dao = new InstrumentoDAOImpl();

    @FXML private TableView<Instrumento> tabla;
    @FXML private TableColumn<Instrumento, Integer> colId;
    @FXML private TableColumn<Instrumento, String> colTipo;
    @FXML private TableColumn<Instrumento, String> colCodigo;
    @FXML private TableColumn<Instrumento, String> colMarca;
    @FXML private TableColumn<Instrumento, String> colModelo;
    @FXML private TableColumn<Instrumento, String> colEstado;
    @FXML private TableColumn<Instrumento, String> colProveedor; // <-- 2. DECLARACIÓN DE LA COLUMNA
    @FXML private TableColumn<Instrumento, String> colPrecioFinal;
    @FXML private Label lblMensaje;

    @FXML
    private void initialize() {
        colId.setCellValueFactory(c -> new SimpleObjectProperty<>(c.getValue().getId()));
        colTipo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getTipo()));
        colCodigo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getCodigo()));
        colMarca.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getMarca()));
        colModelo.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getModelo()));
        colEstado.setCellValueFactory(c -> new SimpleStringProperty(c.getValue().getEstado()));

        // 3. ENLACE CON EL OBJETO PROVEEDOR
        colProveedor.setCellValueFactory(c -> {
            Proveedor prov = c.getValue().getProveedor();
            return new SimpleStringProperty(prov != null ? prov.getNombre() : "Sin proveedor");
        });

        colPrecioFinal.setCellValueFactory(c ->
                new SimpleStringProperty(formatearPrecio(c.getValue().calcularPrecioFinal())));
        tabla.setPlaceholder(new Label("No hay guitarras registradas en Tienda Gajo."));

        cargarTabla();
    }

    public void setMensajeInicial(String mensaje) {
        if (mensaje != null && !mensaje.trim().isEmpty()) {
            mostrarExito(mensaje);
        }
    }

    @FXML
    private void onRegistrar() {
        abrirFormulario(null);
    }

    @FXML
    private void onModificar() {
        Instrumento seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona una guitarra de la tabla para modificar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void onEliminar() {
        Instrumento seleccionado = tabla.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarError("Selecciona una guitarra de la tabla para eliminar.");
            return;
        }
        try {
            dao.eliminar(seleccionado.getId());
            cargarTabla();
            mostrarExito(describir(seleccionado) + " eliminada correctamente.");
        } catch (PersistenciaException e) {
            mostrarError(e.getMessage());
        }
    }

    private void abrirFormulario(Instrumento instrumentoAEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("formulario-view.fxml"));
            Parent root = loader.load();

            FormularioController controller = loader.getController();
            controller.setInstrumentoEnEdicion(instrumentoAEditar);

            Stage stage = (Stage) tabla.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(instrumentoAEditar == null
                    ? "Tienda Gajo - Registrar guitarra"
                    : "Tienda Gajo - Modificar guitarra");
        } catch (IOException e) {
            mostrarError("No fue posible abrir la pantalla de formulario: " + e.getMessage());
        }
    }

    private void cargarTabla() {
        try {
            tabla.setItems(FXCollections.observableArrayList(dao.obtenerTodos()));
        } catch (PersistenciaException e) {
            tabla.getItems().clear();
            mostrarError("Error al leer la información: " + e.getMessage());
        }
    }

    private String describir(Instrumento instrumento) {
        return instrumento.getCodigo() + " - " + instrumento.getMarca() + " " + instrumento.getModelo();
    }

    private String formatearPrecio(double precio) {
        return String.format(LOCALE_CL, "$%,.0f", precio);
    }

    private void mostrarExito(String mensaje) {
        mostrarMensaje(mensaje, "#14532d", "#22c55e", "#dcfce7");
    }

    private void mostrarError(String mensaje) {
        mostrarMensaje(mensaje, "#7f1d1d", "#ef4444", "#fee2e2");
    }

    private void mostrarMensaje(String mensaje, String fondo, String borde, String texto) {
        lblMensaje.setStyle("-fx-padding: 8 10 8 10; -fx-background-color: " + fondo
                + "; -fx-border-color: " + borde + "; -fx-text-fill: " + texto + ";");
        lblMensaje.setText(mensaje);
    }
>>>>>>> 626fa5c9ca9efa2df8d78719db7a4d903dcfdc3a
}