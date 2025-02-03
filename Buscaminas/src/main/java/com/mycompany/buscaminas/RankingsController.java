/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.buscaminas;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.SortType;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class RankingsController implements Initializable {

    @FXML
    private TableView<Jugador> tablaRankings;
    @FXML
    private TableColumn<Jugador, String> columnaNombre;

    @FXML
    private TableColumn<Jugador, Integer> columnaTiempo;
    private ObservableList<Jugador> datosJugador;

    private List<Jugador> misDatos = new ArrayList<>();

    @Override
    // Este método se llama al inicializar el controlador y configura las celdas de la tabla.
public void initialize(URL url, ResourceBundle rb) {
    // Configurar la celda de nombre para que muestre el nombre del jugador.
    columnaNombre.setCellValueFactory(cellData -> cellData.getValue().NombreProperty());

    // Configurar la celda de tiempo para que muestre el tiempo del jugador.
    columnaTiempo.setCellValueFactory(cellData -> cellData.getValue().tiempoProperty().asObject());
    
    // Deshabilitar la capacidad de ordenar la columna de tiempo.
    columnaTiempo.setSortable(false);
}

// Método para mostrar el ranking de jugadores en la dificultad fácil.
@FXML
private void mostrarFacil(ActionEvent event) {
    // Leer los datos de los jugadores del archivo de dificultad fácil.
    misDatos = auxiliar.leerPersonasJugadoresRanking("Facil.txt");
    // Ordenar los datos por tiempo.
    Collections.sort(misDatos, Comparator.comparingInt(Jugador::getTiempo));
    // Crear una lista observable con los datos ordenados.
    datosJugador = FXCollections.observableList(misDatos);
    // Establecer los datos en la tabla.
    tablaRankings.setItems(datosJugador);
}

// Método para mostrar el ranking de jugadores en la dificultad media.
@FXML
private void mostrarMedio(ActionEvent event) {
    // Leer los datos de los jugadores del archivo de dificultad media.
    misDatos = auxiliar.leerPersonasJugadoresRanking("Medio.txt");
    // Ordenar los datos por tiempo.
    Collections.sort(misDatos, Comparator.comparingInt(Jugador::getTiempo));
    // Crear una lista observable con los datos ordenados.
    datosJugador = FXCollections.observableList(misDatos);
    // Establecer los datos en la tabla.
    tablaRankings.setItems(datosJugador);
}

// Método para mostrar el ranking de jugadores en la dificultad difícil.
@FXML
private void mostrarDificil(ActionEvent event) {
    // Leer los datos de los jugadores del archivo de dificultad difícil.
    misDatos = auxiliar.leerPersonasJugadoresRanking("Dificil.txt");
    // Ordenar los datos por tiempo.
    Collections.sort(misDatos, Comparator.comparingInt(Jugador::getTiempo));
    // Crear una lista observable con los datos ordenados.
    datosJugador = FXCollections.observableList(misDatos);
    // Establecer los datos en la tabla.
    tablaRankings.setItems(datosJugador);
}

// Método para mostrar el ranking de jugadores en la dificultad personalizada.
@FXML
private void mostrarPerso(ActionEvent event) {
    // Leer los datos de los jugadores del archivo de dificultad personalizada.
    misDatos = auxiliar.leerPersonasJugadoresRanking("Personalizado.txt");
    // Ordenar los datos por tiempo.
    Collections.sort(misDatos, Comparator.comparingInt(Jugador::getTiempo));
    // Crear una lista observable con los datos ordenados.
    datosJugador = FXCollections.observableList(misDatos);
    // Establecer los datos en la tabla.
    tablaRankings.setItems(datosJugador);
}

// Método para salir del juego y volver a la pantalla principal.
@FXML
private void salir(ActionEvent event) {
    try {
        // Cargar la pantalla principal.
        FXMLLoader loader = new FXMLLoader(getClass().getResource("primary.fxml"));
        Parent root = loader.load();
        Scene scene = new Scene(root);

        // Obtener el escenario actual y cambiar la escena a la pantalla principal.
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.setScene(scene);
        stage.setTitle("Buscaminas-PabloGomez");
        stage.setResizable(false);
        stage.show();
    } catch (IOException e) {
        e.printStackTrace();
    }
}

}
