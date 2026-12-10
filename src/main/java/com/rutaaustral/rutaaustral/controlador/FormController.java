package com.rutaaustral.rutaaustral.controlador;

import com.rutaaustral.rutaaustral.modelo.*;
import com.rutaaustral.rutaaustral.persistencia.ArriendoRepository;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class FormController {

    @FXML private Label lblTitulo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private TextField txtCodigo;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtDias;
    @FXML private ComboBox<String> cmbSucursal;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private CheckBox chkNuevoCliente;
    @FXML private ComboBox<Cliente> cmbCliente;
    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;

    @FXML private TextField txtCapacidad;
    @FXML private ComboBox<String> cmbTemporada;
    @FXML private TextField txtLargo;
    @FXML private ComboBox<Integer> cmbPlazas;
    @FXML private ComboBox<Integer> cmbAro;
    @FXML private ComboBox<String> cmbTipoBici;
    @FXML private Label lblError;

    private final ArriendoRepository repo = new ArriendoRepository();
    private Arriendo arriendoEditar;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("CARPA", "KAYAK", "BICICLETA");
        cmbSucursal.getItems().addAll("Puerto Varas", "Pucón", "Coyhaique");
        cmbEstado.getItems().addAll("Reservado", "Entregado", "Devuelto", "Revisado");
        cmbTemporada.getItems().addAll("tres estaciones", "cuatro estaciones");
        cmbPlazas.getItems().addAll(1, 2);
        cmbAro.getItems().addAll(16, 20, 26, 29);
        cmbTipoBici.getItems().addAll("urbana", "montaña", "eléctrica");

        cargarClientes();

        cmbTipo.valueProperty().addListener((obs, oldVal, newVal) -> actualizarCamposPorTipo(newVal));
        chkNuevoCliente.selectedProperty().addListener((obs, oldVal, isNuevo) -> actualizarModoCliente(isNuevo));

        cmbTipo.setValue("CARPA");
        actualizarModoCliente(false);
    }

    private void cargarClientes() {
        try {
            cmbCliente.getItems().setAll(repo.obtenerClientes());
        } catch (Exception e) {
            lblError.setText("Error cargando clientes: " + e.getMessage());
        }
    }

    private void actualizarCamposPorTipo(String tipo) {
        boolean esCarpa = "CARPA".equals(tipo);
        boolean esKayak = "KAYAK".equals(tipo);
        boolean esBici = "BICICLETA".equals(tipo);

        txtCapacidad.setDisable(!esCarpa);
        cmbTemporada.setDisable(!esCarpa);

        txtLargo.setDisable(!esKayak);
        cmbPlazas.setDisable(!esKayak);

        cmbAro.setDisable(!esBici);
        cmbTipoBici.setDisable(!esBici);
    }

    private void actualizarModoCliente(boolean esNuevo) {
        cmbCliente.setDisable(esNuevo);
        txtRut.setDisable(!esNuevo);
        txtNombre.setDisable(!esNuevo);
        txtTelefono.setDisable(!esNuevo);
    }

    public void setArriendoEditar(Arriendo arriendo) {
        this.arriendoEditar = arriendo;
        if (arriendo != null) {
            lblTitulo.setText("Editar Arriendo · " + arriendo.getCodigo());
            txtCodigo.setText(arriendo.getCodigo());
            txtCodigo.setDisable(true);
            cmbTipo.setValue(arriendo.getTipoEquipo());
            dpFecha.setValue(arriendo.getFechaRetiro());
            txtDias.setText(String.valueOf(arriendo.getDiasArriendo()));
            cmbSucursal.setValue(arriendo.getSucursal());
            cmbEstado.setValue(arriendo.getEstado());

            cmbCliente.getItems().stream()
                    .filter(c -> c.getRut().equals(arriendo.getCliente().getRut()))
                    .findFirst()
                    .ifPresent(cmbCliente::setValue);

            if (arriendo instanceof Carpa) {
                Carpa c = (Carpa) arriendo;
                txtCapacidad.setText(String.valueOf(c.getCapacidadPersonas()));
                cmbTemporada.setValue(c.getTemporada());
            } else if (arriendo instanceof Kayak) {
                Kayak k = (Kayak) arriendo;
                txtLargo.setText(String.valueOf(k.getLargoMetros()));
                cmbPlazas.setValue(k.getPlazas());
            } else if (arriendo instanceof Bicicleta) {
                Bicicleta b = (Bicicleta) arriendo;
                cmbAro.setValue(b.getAro());
                cmbTipoBici.setValue(b.getTipoBicicleta());
            }
        }
    }

    @FXML
    private void handleGuardar() {
        lblError.setText("");
        try {
            Cliente cliente;
            if (chkNuevoCliente.isSelected()) {
                cliente = new Cliente(txtRut.getText(), txtNombre.getText(), txtTelefono.getText());
            } else {
                cliente = cmbCliente.getValue();
                if (cliente == null) throw new IllegalArgumentException("Selecciona un cliente o marca registrar uno nuevo.");
            }

            String codigo = txtCodigo.getText().trim().toUpperCase();
            int dias = Integer.parseInt(txtDias.getText().trim());
            String tipo = cmbTipo.getValue();

            Arriendo nuevo;
            if ("CARPA".equals(tipo)) {
                int cap = Integer.parseInt(txtCapacidad.getText().trim());
                nuevo = new Carpa(codigo, dpFecha.getValue(), dias, cmbSucursal.getValue(), cmbEstado.getValue(), cliente, cap, cmbTemporada.getValue());
            } else if ("KAYAK".equals(tipo)) {
                double largo = Double.parseDouble(txtLargo.getText().trim().replace(",", "."));
                if (cmbPlazas.getValue() == null) throw new IllegalArgumentException("Selecciona las plazas del kayak.");
                nuevo = new Kayak(codigo, dpFecha.getValue(), dias, cmbSucursal.getValue(), cmbEstado.getValue(), cliente, largo, cmbPlazas.getValue());
            } else {
                if (cmbAro.getValue() == null) throw new IllegalArgumentException("Selecciona el aro de la bicicleta.");
                nuevo = new Bicicleta(codigo, dpFecha.getValue(), dias, cmbSucursal.getValue(), cmbEstado.getValue(), cliente, cmbAro.getValue(), cmbTipoBici.getValue());
            }

            if (arriendoEditar == null) {
                repo.registrarArriendo(nuevo);
            } else {
                repo.actualizarArriendo(nuevo);
            }
            cerrarVentana();
        } catch (NumberFormatException e) {
            lblError.setText("Revisa que los campos numéricos (días, capacidad o largo) tengan números válidos.");
        } catch (Exception e) {
            lblError.setText(e.getMessage());
        }
    }

    @FXML
    private void handleCancelar() {
        cerrarVentana();
    }

    private void cerrarVentana() {
        Stage stage = (Stage) txtCodigo.getScene().getWindow();
        stage.close();
    }
}
