<?xml version="1.0" encoding="UTF-8"?>

<?import javafx.geometry.Insets?>
<?import javafx.scene.control.Button?>
<?import javafx.scene.control.Label?>
<?import javafx.scene.control.Separator?>
<?import javafx.scene.control.TableColumn?>
<?import javafx.scene.control.TableView?>
<?import javafx.scene.control.TextField?>
<?import javafx.scene.layout.BorderPane?>
<?import javafx.scene.layout.HBox?>
<?import javafx.scene.layout.VBox?>
<?import javafx.scene.text.Font?>

<BorderPane prefHeight="640.0" prefWidth="1000.0" xmlns="http://javafx.com" xmlns:fx="http://javafx.com" fx:controller="com.rutaaustral.rutaaustral.controlador.MainController">
    <top>
        <VBox spacing="6.0">
            <padding>
                <Insets bottom="14.0" left="20.0" right="20.0" top="16.0" />
            </padding>
            <Label text="Panel Principal · RutaAustral">
                <font>
                    <Font size="20.0" />
                </font>
            </Label>
            <Separator />
        </VBox>
    </top>
    <center>
        <VBox spacing="12.0">
            <padding>
                <Insets bottom="10.0" left="20.0" right="20.0" top="6.0" />
            </padding>

            <HBox alignment="CENTER_LEFT" spacing="12.0">
                <Label text="Buscar:" />
                <TextField fx:id="txtBuscar" prefWidth="320.0" promptText="Buscar por código o cliente..." HBox.hgrow="ALWAYS" />
            </HBox>

            <TableView fx:id="tblElementos" VBox.vgrow="ALWAYS">
                <columns>
                    <TableColumn fx:id="colId" prefWidth="130.0" text="Código" />
                    <TableColumn fx:id="colTipo" prefWidth="150.0" text="Tipo de Equipo" />
                    <TableColumn fx:id="colEntidad" prefWidth="260.0" text="Cliente" />
                    <TableColumn fx:id="colEstado" prefWidth="150.0" text="Estado" />
                    <TableColumn fx:id="colValor" prefWidth="170.0" text="Costo Total" />
                </columns>
                <columnResizePolicy>
                    <TableView fx:constant="CONSTRAINED_RESIZE_POLICY" />
                </columnResizePolicy>
            </TableView>
        </VBox>
    </center>
    <bottom>
        <VBox spacing="10.0">
            <padding>
                <Insets bottom="18.0" left="20.0" right="20.0" top="8.0" />
            </padding>
            <Separator />
            <HBox alignment="CENTER_LEFT" spacing="10.0">
                <Button fx:id="btnNuevo" onAction="#handleNuevo" text="Nuevo Arriendo" />
                <Button fx:id="btnEditar" onAction="#handleEditar" text="Editar" />
                <Button fx:id="btnEliminar" onAction="#handleEliminar" text="Eliminar" />
            </HBox>
        </VBox>
    </bottom>

</BorderPane>
