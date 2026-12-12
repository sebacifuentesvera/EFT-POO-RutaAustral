<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.*?>
<?import javafx.scene.layout.*?>
<?import javafx.scene.text.Font?>

<VBox prefWidth="520.0" spacing="12.0" xmlns="http://javafx.com" xmlns:fx="http://javafx.com" fx:controller="com.rutaaustral.rutaaustral.controlador.FormController">
    <padding>
        <Insets bottom="20.0" left="20.0" right="20.0" top="20.0" />
    </padding>

    <Label fx:id="lblTitulo" text="Registro de Arriendo · RutaAustral">
        <font><Font size="18.0" /></font>
    </Label>
    <Separator />

    <GridPane hgap="10.0" vgap="10.0">
        <columnConstraints>
            <ColumnConstraints prefWidth="150.0" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <Label text="Tipo de Equipo:" GridPane.rowIndex="0" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbTipo" prefWidth="300.0" GridPane.rowIndex="0" GridPane.columnIndex="1" />

        <Label text="Código (CA/KY/BI + 4):" GridPane.rowIndex="1" GridPane.columnIndex="0" />
        <TextField fx:id="txtCodigo" promptText="Ej: CA0005" GridPane.rowIndex="1" GridPane.columnIndex="1" />

        <Label text="Fecha de Retiro:" GridPane.rowIndex="2" GridPane.columnIndex="0" />
        <DatePicker fx:id="dpFecha" prefWidth="300.0" GridPane.rowIndex="2" GridPane.columnIndex="1" />

        <Label text="Días de Arriendo:" GridPane.rowIndex="3" GridPane.columnIndex="0" />
        <TextField fx:id="txtDias" promptText="1 a 30" GridPane.rowIndex="3" GridPane.columnIndex="1" />

        <Label text="Sucursal:" GridPane.rowIndex="4" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbSucursal" prefWidth="300.0" GridPane.rowIndex="4" GridPane.columnIndex="1" />

        <Label text="Estado:" GridPane.rowIndex="5" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbEstado" prefWidth="300.0" GridPane.rowIndex="5" GridPane.columnIndex="1" />
    </GridPane>

    <Separator />
    <Label text="Datos del Cliente" style="-fx-font-weight: bold;" />
    <CheckBox fx:id="chkNuevoCliente" text="Registrar nuevo cliente" />

    <GridPane hgap="10.0" vgap="8.0">
        <columnConstraints>
            <ColumnConstraints prefWidth="150.0" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <Label text="Cliente Existente:" GridPane.rowIndex="0" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbCliente" prefWidth="300.0" GridPane.rowIndex="0" GridPane.columnIndex="1" />

        <Label text="RUT Nuevo Cliente:" GridPane.rowIndex="1" GridPane.columnIndex="0" />
        <TextField fx:id="txtRut" promptText="Ej: 15432198-7" GridPane.rowIndex="1" GridPane.columnIndex="1" />

        <Label text="Nombre Completo:" GridPane.rowIndex="2" GridPane.columnIndex="0" />
        <TextField fx:id="txtNombre" promptText="Ej: Ana Pérez" GridPane.rowIndex="2" GridPane.columnIndex="1" />

        <Label text="Teléfono (9 dígitos):" GridPane.rowIndex="3" GridPane.columnIndex="0" />
        <TextField fx:id="txtTelefono" promptText="Ej: 912345678" GridPane.rowIndex="3" GridPane.columnIndex="1" />
    </GridPane>

    <Separator />
    <Label text="Datos Específicos del Equipo" style="-fx-font-weight: bold;" />

    <GridPane hgap="10.0" vgap="8.0">
        <columnConstraints>
            <ColumnConstraints prefWidth="150.0" />
            <ColumnConstraints hgrow="ALWAYS" />
        </columnConstraints>

        <Label text="Carpa - Capacidad (1-8):" GridPane.rowIndex="0" GridPane.columnIndex="0" />
        <TextField fx:id="txtCapacidad" GridPane.rowIndex="0" GridPane.columnIndex="1" />

        <Label text="Carpa - Temporada:" GridPane.rowIndex="1" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbTemporada" prefWidth="300.0" GridPane.rowIndex="1" GridPane.columnIndex="1" />

        <Label text="Kayak - Largo (2.5-5.5m):" GridPane.rowIndex="2" GridPane.columnIndex="0" />
        <TextField fx:id="txtLargo" GridPane.rowIndex="2" GridPane.columnIndex="1" />

        <Label text="Kayak - Plazas (1 o 2):" GridPane.rowIndex="3" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbPlazas" prefWidth="300.0" GridPane.rowIndex="3" GridPane.columnIndex="1" />

        <Label text="Bici - Aro:" GridPane.rowIndex="4" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbAro" prefWidth="300.0" GridPane.rowIndex="4" GridPane.columnIndex="1" />

        <Label text="Bici - Tipo:" GridPane.rowIndex="5" GridPane.columnIndex="0" />
        <ComboBox fx:id="cmbTipoBici" prefWidth="300.0" GridPane.rowIndex="5" GridPane.columnIndex="1" />
    </GridPane>

    <Label fx:id="lblError" textFill="RED" wrapText="true" />

    <HBox alignment="CENTER_RIGHT" spacing="10.0">
        <Button onAction="#handleCancelar" text="Cancelar" />
        <Button onAction="#handleGuardar" text="Guardar" style="-fx-font-weight: bold;" />
    </HBox>
</VBox>
