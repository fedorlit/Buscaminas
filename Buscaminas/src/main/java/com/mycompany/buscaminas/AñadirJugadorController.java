package com.mycompany.buscaminas;

import static com.mycompany.buscaminas.SecondaryController.datosJugador;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AñadirJugadorController implements Initializable {

    @FXML
    private TextField textNombre;
    @FXML
    private TextField textImagen;
    @FXML
    private Button Añadir;
    @FXML
    private Button Cancelar;

    private Jugador jugador;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Initialize any necessary elements here
    }

    public void initPersona(Jugador p) {
        this.jugador = p;
        textNombre.setText(p.getNombre());
        textImagen.setText(p.getImagen());
    }

    public Jugador getPersona() {
        jugador.setNombre(textNombre.getText());
        jugador.setPathImagen(textImagen.getText());
        return jugador;
    }

    @FXML
    private void Añadir(ActionEvent event) {
        if (textNombre.getText().isEmpty() || textImagen.getText().isEmpty()) {
            mostrarAlerta("Error", "Todos los campos son obligatorios.");
            return;
        }

        for (Jugador j : datosJugador) {
            if (j.getNombre().equals(textNombre.getText())) {
                mostrarAlerta("Error", "El nombre del jugador ya existe.");
                return;
            }
        }
        Jugador newJugador = getPersona();
        datosJugador.add(newJugador);
        Stage stage = (Stage) Cancelar.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void cerraVentana(ActionEvent event) {
        Stage stage = (Stage) Cancelar.getScene().getWindow();
        stage.close();
    }
    private void mostrarAlerta(String titulo, String mensaje) {
        Alert alert = new Alert(AlertType.ERROR);
        alert.setTitle(titulo);
        alert.setHeaderText(null);
        alert.setContentText(mensaje);
        alert.showAndWait();
    }
}
