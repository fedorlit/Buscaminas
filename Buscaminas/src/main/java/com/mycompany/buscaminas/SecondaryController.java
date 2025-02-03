/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.mycompany.buscaminas;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ArrayList;
import java.util.ResourceBundle;
import javafx.beans.binding.Bindings;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;

public class SecondaryController implements Initializable {

    static ObservableList<Jugador> datosJugador;
    @FXML
    private TableView<Jugador> tablaJugadores;
    @FXML
    private TableColumn<Jugador, String> columnaNombre;
    @FXML
    private TableColumn<Jugador, String> columnaImagen;
    private ArrayList<Jugador> misDatos = new ArrayList<>();
    @FXML
    private Button btnAñadir;
    @FXML
    private Button btnModificar;
    @FXML
    private Button btnBorrar;
    @FXML
    private Button btnVolver;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Leer los datos de los jugadores del archivo "Jugadores.txt".
        misDatos = auxiliar.leerPersonasJugadores("Jugadores.txt");

        // Deshabilitar los botones de borrar y modificar cuando no hay elementos seleccionados en la tabla.
        btnBorrar.disableProperty().bind(Bindings.isEmpty(tablaJugadores.getSelectionModel().getSelectedItems()));
        btnModificar.disableProperty().bind(Bindings.isEmpty(tablaJugadores.getSelectionModel().getSelectedItems()));

        // Configurar las celdas de la tabla para mostrar el nombre y la imagen de los jugadores.
        columnaNombre.setCellValueFactory(cellData -> cellData.getValue().NombreProperty());
        columnaImagen.setCellValueFactory(cellData -> cellData.getValue().pathImagenProperty());
        columnaImagen.setCellFactory(columna -> {
            return new TableCell<Jugador, String>() {
                private ImageView view = new ImageView();

                @Override
                protected void updateItem(String item, boolean empty) {
                    super.updateItem(item, empty);
                    if (item == null || empty) {
                        setGraphic(null);
                    } else {
                        // Cargar la imagen del archivo y mostrarla en la celda.
                        File imageFile = new File(item);
                        String fileLocation = imageFile.toURI().toString();
                        Image image = new Image(fileLocation, 40, 40, true, true);
                        view.setImage(image);
                        setGraphic(view);
                    }
                }
            };
        });

        // Crear una lista observable con los datos de los jugadores y establecerla en la tabla.
        datosJugador = FXCollections.observableList(misDatos);
        tablaJugadores.setItems(datosJugador);
    }

// Método para agregar un nuevo jugador.
    @FXML
    private void Añadir(ActionEvent event) {
        try {
            // Cargar la ventana para añadir un nuevo jugador.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("AñadirJugador.fxml"));
            Parent root = loader.load();
            AñadirJugadorController controladorPersona = loader.getController();
            Scene scene = new Scene(root);

            // Inicializar el controlador de la ventana con un nuevo jugador.
            Jugador jugador = new Jugador("", "");
            controladorPersona.initPersona(jugador);

            // Mostrar la ventana.
            Stage newStage = new Stage();
            newStage.setScene(scene);
            newStage.setTitle("Añadir Jugador");
            newStage.setResizable(false);
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

// Método para modificar un jugador seleccionado en la tabla.
    @FXML
    private void Modificar(ActionEvent event) {
        try {
            // Cargar la ventana para modificar un jugador.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("ModificarJugador.fxml"));
            Parent root = loader.load();
            ModificarJugadorController controladorPersona = loader.getController();
            Scene scene = new Scene(root);

            // Obtener el jugador seleccionado en la tabla.
            Jugador jugador = tablaJugadores.getSelectionModel().getSelectedItem();
            // Inicializar el controlador de la ventana con el jugador seleccionado.
            controladorPersona.initPersona(jugador);

            // Mostrar la ventana.
            Stage newStage = new Stage();
            newStage.setScene(scene);
            newStage.setTitle("Modificar Jugador");
            newStage.setResizable(false);
            newStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void Borrar(ActionEvent event) {
        // Obtener el jugador seleccionado en la tabla.
        Jugador jugador = tablaJugadores.getSelectionModel().getSelectedItem();
        if (jugador != null) {
            // Remover el jugador de la lista de datos.
            misDatos.remove(jugador);
            // Actualizar la tabla.
            tablaJugadores.refresh();
        }
    }

    @FXML
    private void Volver(ActionEvent event) {
        // Guardar los cambios en el archivo "Jugadores.txt".
        auxiliar.guardarPersonasJugadores(datosJugador);
        try {
            // Cargar la ventana principal.
            FXMLLoader loader = new FXMLLoader(getClass().getResource("primary.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root);

            // Mostrar la ventana principal.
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
