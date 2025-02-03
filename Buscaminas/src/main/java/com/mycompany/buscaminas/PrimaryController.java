/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/javafx/FXMLController.java to edit this template
 */
package com.mycompany.buscaminas;

import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;

import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Label;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.effect.Glow;
import javafx.scene.effect.InnerShadow;
import javafx.scene.layout.Region;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

/**
 * FXML Controller class
 *
 * @author pablo
 */
public class PrimaryController implements Initializable {

    @FXML
    private Button Jugar;
    @FXML
    private Button Jugadores;
    @FXML
    private Button Rankings;
    @FXML
    private Button Salir;

    /**
     * Initializes the controller class.
     */
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        applyFreezeEffect(Jugar);
        applyFreezeEffect(Jugadores);
        applyFreezeEffect(Rankings);
        applyFreezeEffect(Salir);
    }

    private void applyFreezeEffect(Button button) {
        //Aplicar Efecto congelacion a los botones
        //ChatGPT
        InnerShadow innerShadow = new InnerShadow();
        innerShadow.setColor(Color.LIGHTBLUE);
        innerShadow.setRadius(10);
        ColorAdjust colorAdjust = new ColorAdjust();
        colorAdjust.setBrightness(0.2);
        colorAdjust.setSaturation(0.3);
        Glow glow = new Glow();
        glow.setLevel(0.3);
        button.setEffect(innerShadow);
        button.setEffect(colorAdjust);
        button.setEffect(glow);
    }

    @FXML
    private void CambiarJugar(ActionEvent event) {
        // Cambiar a la pantalla del juego cuando se presiona el botón "Jugar"
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("juego.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Juego-Buscaminas");
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void MostrarJugadores(ActionEvent event) {
        // Mostrar la pantalla de jugadores cuando se presiona el botón "Jugadores"
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("secondary.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Jugadores-Buscaminas");
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void MostrarRanking(ActionEvent event) {
        // Mostrar la pantalla de rankings cuando se presiona el botón "Rankings"
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("rankings.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Rankings-Buscaminas");
            stage.setResizable(false);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void salir(ActionEvent event) {
        // Mostrar un diálogo de confirmación al intentar salir del juego
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation Dialog");
        alert.setHeaderText("");
        Label contentLabel = new Label("¿Estas seguro que quieres salir del buscaminas?");
        contentLabel.setStyle("-fx-text-fill: #0b1786;");
        alert.getDialogPane().setContent(contentLabel);
        Region dialogPane = (Region) alert.getDialogPane();
        dialogPane.setStyle("-fx-background-color: lightblue;");

        // Cerrar la ventana si se confirma la salida
        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                Stage stage = (Stage) Salir.getScene().getWindow();
                stage.close();
            }
        });

    }
}
