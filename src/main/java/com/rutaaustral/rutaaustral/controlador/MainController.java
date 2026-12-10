package com.rutaaustral.rutaaustral.controlador;

import com.rutaaustral.rutaaustral.modelo.Arriendo;
import com.rutaaustral.rutaaustral.persistencia.ArriendoRepository;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.collections.transformation.FilteredList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;

import java.text.NumberFormat;
import java.util.Locale;
import java.util.Optional;

public class MainController {

    @FXML private TextField txtBuscar;
    @FXML private TableView<Arriendo> tblElementos;
    @FXML private TableColumn<Arriendo, String> colId;
    @FXML private TableColumn<Arriendo, String> colTipo;
    @FXML private TableColumn<Arriendo, String> colEntidad;
    @FXML private TableColumn<Arriendo, String> colEstado;
    @FXML private TableColumn<Arriendo, String> colValor;

    private final ArriendoRepository arriendoRepo = new ArriendoRepository();
    private final ObservableList<Arriendo> listaMaestra = FXCollections.observableArrayList();
    private FilteredList<Arriendo> listaFiltrada;

    @FXML
    public void initialize() {
        configurarColumnas();
        configurarEstiloFilasPorEstado(); // Variante I2
        configurarBuscadorEnTiempoReal();
        cargarDatosDesdeBD();
    }

    private void configurarColumnas() {
        NumberFormat formatoCLP = NumberFormat.getCurrencyInstance(new Locale("es", "CL"));

        colId.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCodigo()));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTipoEquipo()));
        colEntidad.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCliente().toString()));
        colEstado.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEstado()));
        colValor.setCellValueFactory(cell -> {
            double total = arriendoRepo.calcularCostoConDescuentoR4(cell.getValue());
            return new SimpleStringProperty(formatoCLP.format(total));
        });
    }

    // Variante I2: Estilo distinto en cada fila según el estado
    private void configurarEstiloFilasPorEstado() {
        tblElementos.setRowFactory(tv -> new TableRow<>() {
            @Override
            protected void updateItem(Arriendo item, boolean empty) {
                super.updateItem(item, empty);
                if (item == null || empty) {
                    setStyle("");
                } else {
                    switch (item.getEstado()) {
                        case "Reservado" -> setStyle("-fx-background-color: #FFF9C4;"); // Amarillo suave
                        case "Entregado" -> setStyle("-fx-background-color: #BBDEFB;"); // Azul suave
                        case "Devuelto"  -> setStyle("-fx-background-color: #E1BEE7;"); // Lila suave
                        case "Revisado"  -> setStyle("-fx-background-color: #C8E6C9;"); // Verde suave
                        default -> setStyle("");
                    }
                }
            }
        });
    }

    private void configurarBuscadorEnTiempoReal() {
        listaFiltrada = new FilteredList<>(listaMaestra, p -> true);
        tblElementos.setItems(listaFiltrada);

        txtBuscar.textProperty().addListener((obs, anterior, nuevoTexto) -> {
            String filtro = (nuevoTexto == null) ? "" : nuevoTexto.toLowerCase().trim();
            listaFiltrada.setPredicate(arriendo -> {
                if (filtro.isEmpty()) return true;
                boolean coincideCodigo = arriendo.getCodigo().toLowerCase().contains(filtro);
                boolean coincideCliente = arriendo.getCliente().getNombreCompleto().toLowerCase().contains(filtro)
                        || arriendo.getCliente().getRut().toLowerCase().contains(filtro);
                return coincideCodigo || coincideCliente;
            });
        });
    }

    public void cargarDatosDesdeBD() {
        try {
            listaMaestra.setAll(arriendoRepo.obtenerTodos());
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error de Base de Datos", "No se pudieron cargar los arriendos: " + e.getMessage());
        }
    }

    @FXML
    private void handleNuevo() {
        abrirFormulario(null);
    }

    @FXML
    private void handleEditar() {
        Arriendo seleccionado = tblElementos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un arriendo de la tabla para editar.");
            return;
        }
        abrirFormulario(seleccionado);
    }

    @FXML
    private void handleEliminar() {
        Arriendo seleccionado = tblElementos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un arriendo de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar el arriendo " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Esta acción no se puede deshacer y recalculará los descuentos del cliente.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            try {
                arriendoRepo.eliminar(seleccionado.getCodigo());
                cargarDatosDesdeBD();
            } catch (Exception e) {
                mostrarAlerta(Alert.AlertType.ERROR, "Error al eliminar", e.getMessage());
            }
        }
    }

    private void abrirFormulario(Arriendo arriendoEditar) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/rutaaustral/rutaaustral/FormView.fxml"));
            Parent root = loader.load();

            FormController controller = loader.getController();
            controller.setArriendoEditar(arriendoEditar);

            Stage stage = new Stage();
            stage.setTitle(arriendoEditar == null ? "Nuevo Arriendo · RutaAustral" : "Editar Arriendo · RutaAustral");
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setScene(new Scene(root));
            stage.showAndWait();

            cargarDatosDesdeBD();
        } catch (Exception e) {
            mostrarAlerta(Alert.AlertType.ERROR, "Error", "No se pudo abrir el formulario: " + e.getMessage());
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alert = new Alert(tipo);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
