package org.example;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class VentanaALtas {
    public static void show() {
        Stage ventana = new Stage();
        ventana.setTitle("Altas de productos");

        TextField txtNombre = new TextField();
        TextField txtDescripcion = new TextField();
        TextField txtPrecio   = new TextField();
        Button btnGuardar = new Button("Guardar");

        btnGuardar.setOnAction(e -> {
            try {
                Productos nueva = new Productos(0, txtNombre.getText(), txtDescripcion.getText(), Integer.parseInt(txtPrecio.getText()));
                new ProductosDAO().insertar(nueva);
                new Alert(Alert.AlertType.INFORMATION, "Registro guardado").showAndWait();
                ventana.close();
            } catch (Exception ex) {
                new Alert(Alert.AlertType.ERROR, ex.getMessage()).showAndWait();
            }
        });

        GridPane gp = new GridPane();
        gp.setVgap(8); gp.setHgap(10); gp.setPadding(new Insets(15));
        gp.addRow(0, new Label("Nombre:"), txtNombre);
        gp.addRow(1, new Label("Descripcion:"), txtPrecio);
        gp.addRow(2, new Label("Precio:"), txtPrecio);
        gp.add(btnGuardar, 1, 3);

        ventana.setScene(new Scene(gp, 350, 200));
        ventana.show();
    }
}
