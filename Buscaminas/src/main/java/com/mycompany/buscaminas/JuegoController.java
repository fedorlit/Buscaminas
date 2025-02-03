/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.buscaminas;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URL;
import java.util.Optional;
import java.util.Random;
import java.util.ResourceBundle;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonType;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.control.RadioMenuItem;
import javafx.scene.control.TextField;
import javafx.scene.control.TextInputDialog;
import javafx.scene.control.ToggleGroup;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class JuegoController implements Initializable {

    @FXML
    private MenuItem btnSalir;
    @FXML
    private ToggleGroup Dificultad;
    @FXML
    private MenuButton selectorDific;
    @FXML
    private RadioMenuItem btnFacil;
    @FXML
    private RadioMenuItem btnMedio;
    @FXML
    private RadioMenuItem btnDificil;
    @FXML
    private RadioMenuItem btnPersonalizado;
    @FXML
    private GridPane facilGrid;
    @FXML
    private GridPane medioGrid;
    @FXML
    private GridPane dificilGrid;
    @FXML
    private StackPane stackPane;
    private boolean[][] minas;
    private GridPane currentGrid;

    private boolean[][] reveladas;
    @FXML
    private Button btnReiniciar;
    @FXML
    private Label contador;
    private int contadorTiempo;
    private Timeline timeline;
    

    // Este método inicializa la ventana del juego.
    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Inicialmente, el botón de reinicio no es visible.
        btnReiniciar.setVisible(false);

        // Se agrega un listener al grupo de selección de dificultad para detectar cambios en la selección.
        Dificultad.selectedToggleProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                // Cuando se selecciona una dificultad, se actualiza el texto del selector de dificultad.
                selectorDific.setText("Dificultad: " + ((RadioMenuItem) newValue).getText());
                // Luego, se cambia la dificultad del juego según la opción seleccionada.
                cambiarDificultad(((RadioMenuItem) newValue).getText());
                // Finalmente, se oculta el botón de reinicio.
                btnReiniciar.setVisible(false);
            }
        });

        // Por defecto, se selecciona la dificultad media.
        btnMedio.setSelected(true);
        // Se inicializa el juego con la dificultad media.
        cambiarDificultad(btnMedio.getText());
        // Se inicializa el contador de tiempo.
        contadorTiempo = 0;
        iniciarContador();
    }

    // Este método cambia la dificultad del juego según la opción seleccionada.
    private void cambiarDificultad(String dificultad) {
        // Se reinicia el contador de tiempo.
        reiniciarContador();
        // Se limpia el contenido del panel donde se muestra el juego.
        stackPane.getChildren().clear();

        // Se selecciona la dificultad y se crea el tablero correspondiente.
        switch (dificultad) {
            case "Facil":
                // Para la dificultad fácil, se crea un tablero de 8x8 con 10 minas.
                iniciarContador();
                currentGrid = crearTableroConMinas(8, 8, 10);
                break;
            case "Medio":
                // Para la dificultad media, se crea un tablero de 16x16 con 40 minas.
                iniciarContador();
                currentGrid = crearTableroConMinas(16, 16, 40);
                break;
            case "Dificil":
                // Para la dificultad difícil, se crea un tablero de 16x30 con 99 minas.
                iniciarContador();
                currentGrid = crearTableroConMinas(16, 30, 99);
                break;
            case "Personalizado":
                // Para la dificultad personalizada, se muestra un diálogo para que el usuario ingrese sus preferencias.
                mostrarDialogoDificultadPersonalizada();
                return;
        }

        // Se agrega el tablero al panel de juego y se centra en la pantalla.
        stackPane.getChildren().add(currentGrid);
        stackPane.setAlignment(Pos.CENTER);
    }

    // Este método muestra un diálogo para que el usuario configure una dificultad personalizada.
    private void mostrarDialogoDificultadPersonalizada() {
        // El diálogo se muestra en un bucle infinito para que el usuario pueda corregir los errores en la entrada.
        while (true) {
            // Se crea un nuevo diálogo.
            Dialog<ButtonType> dialog = new Dialog<>();
            dialog.setTitle("Dificultad Personalizada");

            // Se crean etiquetas y campos de texto para ingresar el número de filas, columnas y minas.
            Label labelFilas = new Label("Filas:");
            TextField textFieldFilas = new TextField();
            Label labelColumnas = new Label("Columnas:");
            TextField textFieldColumnas = new TextField();
            Label labelMinas = new Label("Minas:");
            TextField textFieldMinas = new TextField();

            // Se configura el diseño del diálogo.
            GridPane grid = new GridPane();
            grid.add(labelFilas, 0, 0);
            grid.add(textFieldFilas, 1, 0);
            grid.add(labelColumnas, 0, 1);
            grid.add(textFieldColumnas, 1, 1);
            grid.add(labelMinas, 0, 2);
            grid.add(textFieldMinas, 1, 2);
            grid.setVgap(10);
            grid.setHgap(10);
            grid.setPadding(new Insets(20, 150, 10, 10));

            // Se establecen los elementos del diálogo.
            dialog.getDialogPane().setContent(grid);
            dialog.getDialogPane().getButtonTypes().addAll(ButtonType.OK, ButtonType.CANCEL);

            // Se espera a que el usuario presione OK o CANCEL y se procesa la entrada.
            Optional<ButtonType> result = dialog.showAndWait();

            if (result.isPresent() && result.get() == ButtonType.CANCEL) {
                // Si el usuario cancela, se sale del método.
                return;
            }
            if (result.isPresent() && result.get() == ButtonType.OK) {
                // Si el usuario presiona OK, se verifica si se han dejado campos vacíos.
                if (textFieldFilas.getText().isEmpty() || textFieldColumnas.getText().isEmpty() || textFieldMinas.getText().isEmpty()) {
                    // Si hay campos vacíos, se muestra un mensaje de error y se vuelve a solicitar la entrada.
                    Alert alert = new Alert(AlertType.ERROR);
                    alert.setTitle("Error");
                    alert.setHeaderText(null);
                    alert.setContentText("No pueden haber campos vacíos.");
                    alert.showAndWait();
                } else {
                    // Si todos los campos están completos, se obtienen los valores ingresados.
                    int filas = Integer.parseInt(textFieldFilas.getText());
                    int columnas = Integer.parseInt(textFieldColumnas.getText());
                    int minas = Integer.parseInt(textFieldMinas.getText());

                    // Se valida que las filas y columnas no sean mayores a 50.
                    if (filas > 35 || columnas > 35) {
                        Alert alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("El número de filas y columnas no puede ser mayor de 35.");
                        alert.showAndWait();
                        continue; // Se reinicia el bucle para solicitar una nueva entrada.
                    }

                    // Se valida que el número de minas sea menor que el producto de filas y columnas.
                    if (minas >= filas * columnas || minas <= 0) {
                        // Si no se cumple la condición, se muestra un mensaje de error y se vuelve a solicitar la entrada.
                        Alert alert = new Alert(AlertType.ERROR);
                        alert.setTitle("Error");
                        alert.setHeaderText(null);
                        alert.setContentText("El número de minas debe ser menor que el producto de filas y columnas, y debe ser mayor de 0.");
                        alert.showAndWait();
                        continue; // Se reinicia el bucle para solicitar una nueva entrada.
                    }

                    // Si los valores son válidos, se crea un nuevo tablero con las especificaciones del usuario.
                    currentGrid = crearTableroConMinas(filas, columnas, minas);
                    stackPane.getChildren().clear();
                    stackPane.getChildren().add(currentGrid);
                    stackPane.setAlignment(Pos.CENTER);
                    iniciarContador(); // Se inicia el contador de tiempo.
                    return;
                }
            }
        }
    }

    // Este método muestra y deshabilita todos los botones del tablero después de que se revela la solución.
    private void mostrarYDeshabilitarTodosLosBotones(Button[][] botones, int rows, int cols, double fontSize) {
        double buttonWidth = 500.0 / cols;
        double buttonHeight = 350.0 / rows;

        // Se recorre la matriz de botones.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                if (minas[row][col]) {
                    // Si hay una mina en la celda, se muestra el botón con un color de fondo oscuro.
                    botones[row][col].setStyle(
                            "-fx-background-color: darkblue;"
                            + "-fx-pref-width: " + buttonWidth + "px;"
                            + "-fx-pref-height: " + buttonHeight + "px;"
                    );
                } else {
                    // Si no hay mina, se cuenta el número de minas adyacentes y se muestra en el botón.
                    int mineCount = contarMinasAdyacentes(row, col, rows, cols);
                    if (mineCount > 0) {
                        botones[row][col].setText(String.valueOf(mineCount));
                        botones[row][col].setStyle(
                                "-fx-font-size: " + fontSize + "px;"
                                + "-fx-pref-width: " + buttonWidth + "px;"
                                + "-fx-pref-height: " + buttonHeight + "px;"
                        );
                    }
                }
                // Se deshabilita el botón para que no se pueda hacer clic en él.
                botones[row][col].setDisable(true);
            }
        }
    }

    // Este método crea un tablero de juego con las minas distribuidas aleatoriamente.
    private GridPane crearTableroConMinas(int rows, int cols, int numMinas) {
        // Se crea un nuevo GridPane para contener los botones del tablero.
        GridPane grid = new GridPane();
        grid.setAlignment(Pos.CENTER);
        grid.setPrefSize(500, 350);

        // Se inicializan matrices para representar la ubicación de las minas, celdas reveladas y celdas marcadas.
        minas = new boolean[rows][cols];
        reveladas = new boolean[rows][cols];
        boolean[][] marcadas = new boolean[rows][cols];
        Button[][] botones = new Button[rows][cols];

        // Se calcula el ancho y alto de los botones y el tamaño de fuente en función del tamaño del tablero.
        double buttonWidth = 500.0 / cols;
        double buttonHeight = 350.0 / rows;
        double fontSize = Math.min(buttonWidth, buttonHeight) / 2;
        double flagFontSize = fontSize / 1.5; // Tamaño de fuente más pequeño para la bandera

        // Se recorre el tablero para crear botones en cada celda.
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                Button button = new Button();
                button.setPrefSize(buttonWidth, buttonHeight);
                button.setStyle("-fx-font-size: " + fontSize + "px;");
                button.setAlignment(Pos.CENTER);
                botones[row][col] = button;
                int finalRow = row;
                int finalCol = col;

                // Se añade un listener para manejar clics de ratón en cada botón.
                button.setOnMouseClicked(e -> {
                    if (e.getButton() == MouseButton.PRIMARY) {
                        // Si se hace clic izquierdo, se revela la celda.
                        revelarCelda(botones, finalRow, finalCol, rows, cols, fontSize);
                    } else if (e.getButton() == MouseButton.SECONDARY) {
                        // Si se hace clic derecho, se marca o desmarca la celda.
                        if (!reveladas[finalRow][finalCol]) {
                            if (marcadas[finalRow][finalCol]) {
                                button.setText("");
                                button.setStyle("-fx-font-size: " + fontSize + "px;"); // Restablecer el tamaño de la fuente
                            } else {
                                button.setText("🏴‍☠️");
                                button.setStyle(
                                        "-fx-font-size: " + flagFontSize + "px;"
                                        + "-fx-text-fill: red;" // Color rojo para que la bandera resalte
                                );
                            }
                            marcadas[finalRow][finalCol] = !marcadas[finalRow][finalCol];
                        }
                    }
                });

                // Se añade el botón al GridPane.
                grid.add(button, col, row);
            }
        }

        // Se distribuyen aleatoriamente las minas en el tablero.
        Random random = new Random();
        int minasColocadas = 0;

        while (minasColocadas < numMinas) {
            int row = random.nextInt(rows);
            int col = random.nextInt(cols);

            if (!minas[row][col]) {
                minas[row][col] = true;
                minasColocadas++;
            }
        }

        // Se devuelve el GridPane con los botones creados.
        return grid;
    }

    // Este método cuenta el número de minas adyacentes a una celda dada en el tablero.
    private int contarMinasAdyacentes(int row, int col, int rows, int cols) {
        int count = 0;
        int[] directions = {-1, 0, 1};

        // Se recorren las celdas adyacentes en todas las direcciones.
        for (int dr : directions) {
            for (int dc : directions) {
                if (dr == 0 && dc == 0) {
                    continue;
                }

                int newRow = row + dr;
                int newCol = col + dc;

                // Se verifica si la celda adyacente está dentro de los límites del tablero y si contiene una mina.
                if (newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && minas[newRow][newCol]) {
                    count++;
                }
            }
        }

        // Se devuelve el número de minas adyacentes encontradas.
        return count;
    }

    // Este método revela una celda en el tablero.
    private void revelarCelda(Button[][] botones, int row, int col, int rows, int cols, double fontSize) {
        // Si la celda ya está revelada, no se hace nada.
        if (reveladas[row][col]) {
            return;
        }

        // Se marca la celda como revelada.
        reveladas[row][col] = true;
        double buttonWidth = 500.0 / cols;
        double buttonHeight = 350.0 / rows;

        // Si la celda contiene una mina, se muestra el mensaje de juego terminado y se revelan todas las minas.
        if (minas[row][col]) {
            botones[row][col].setStyle(
                    "-fx-background-color: darkblue;"
                    + "-fx-font-size: " + fontSize + "px;"
                    + "-fx-pref-width: " + buttonWidth + "px;"
                    + "-fx-pref-height: " + buttonHeight + "px;"
            );
            detenerContador();
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("Juego Terminado");
            alert.setHeaderText(null);
            alert.setContentText("Has encontrado una mina. ¡Has perdido!");
            alert.showAndWait();
            mostrarYDeshabilitarTodosLosBotones(botones, rows, cols, fontSize);
            btnReiniciar.setVisible(true);
            return;
        }

        // Si la celda no contiene una mina, se cuenta el número de minas adyacentes y se revela.
        int mineCount = contarMinasAdyacentes(row, col, rows, cols);
        if (mineCount > 0) {
            botones[row][col].setText(String.valueOf(mineCount));
            botones[row][col].setStyle(
                    "-fx-font-size: " + fontSize + "px;"
                    + "-fx-pref-width: " + buttonWidth + "px;"
                    + "-fx-pref-height: " + buttonHeight + "px;"
                    + "-fx-font-weight: bold;"
                    + "-fx-text-fill: black;"
            );
        } else {
            botones[row][col].setText("");
            expandir(botones, row, col, rows, cols, fontSize);
        }

        botones[row][col].setDisable(true);

        // Si todas las casillas seguras han sido reveladas, se pide el nombre del jugador.
        if (todasLasCasillasSegurasDeshabilitadas(botones, rows, cols)) {
            pedirNombreJugador();
        }

    }

    private boolean todasLasCasillasSegurasDeshabilitadas(Button[][] botones, int rows, int cols) {
        for (int row = 0; row < rows; row++) {
            for (int col = 0; col < cols; col++) {
                // Si la casilla no contiene una mina y no está deshabilitada, se devuelve falso.
                if (!minas[row][col] && !botones[row][col].isDisabled()) {
                    return false;
                }
            }
        }
        // Si todas las casillas que no son minas están deshabilitadas, se devuelve true.
        return true;
    }

    // Este método expande la revelación recursivamente a las celdas adyacentes sin minas.
    private void expandir(Button[][] botones, int row, int col, int rows, int cols, double fontSize) {
        int[] directions = {-1, 0, 1};
        for (int dr : directions) {
            for (int dc : directions) {
                int newRow = row + dr;
                int newCol = col + dc;
                // Se verifica si la celda adyacente está dentro de los límites del tablero y no ha sido revelada.
                if ((dr != 0 || dc != 0) && newRow >= 0 && newRow < rows && newCol >= 0 && newCol < cols && !reveladas[newRow][newCol]) {
                    // Se revela la celda adyacente.
                    revelarCelda(botones, newRow, newCol, rows, cols, fontSize);
                }
            }
        }
    }

// Método para solicitar el nombre del jugador
    public void pedirNombreJugador() {
        // Detener el contador
        detenerContador();

        // Crear un nuevo TextInputDialog
        TextInputDialog dialog = new TextInputDialog();
        dialog.setTitle("¡Has ganado!");
        dialog.setHeaderText("¡Felicidades, has revelado todas las casillas seguras!");
        dialog.setContentText("Por favor, ingresa tu nombre:");

        // Mostrar el diálogo y esperar la entrada del usuario
        Optional<String> result = dialog.showAndWait();

        // Verificar si se presionó OK y si se ingresó un nombre
        if (result.isPresent()) {
            String nombre = result.get().trim();
            if (!nombre.isEmpty()) {
                System.out.println("Nombre del jugador: " + nombre);
                boolean nombreExiste = verificarNombreEnArchivo(nombre);

                // Guardar el nombre y el tiempo en el archivo correspondiente
                String dificultad = ((RadioMenuItem) Dificultad.getSelectedToggle()).getText();
                guardarNombreYTiempo(nombre, contadorTiempo, dificultad);
                if (!nombreExiste) {
                    // Agregar el nombre y la imagen predeterminada al archivo Jugadores.txt
                    agregarJugador(nombre);
                }
            } else {
                // Mostrar un mensaje de error si el campo está vacío
                Alert alert = new Alert(AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("No pueden haber campos vacíos.");
                alert.showAndWait();

                // Llamar al método nuevamente para solicitar el nombre del usuario
                pedirNombreJugador();
            }
        }

        // Hacer visible el botón de reiniciar
        btnReiniciar.setVisible(true);
    }

// Este método agrega el nombre del jugador y la imagen predeterminada al archivo Jugadores.txt.
    private void agregarJugador(String nombre) {
        String fileName = "Jugadores.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, true))) {
            writer.write(nombre + ",./src/main/resources/predeterminado.png\n");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Este método verifica si un nombre de jugador ya existe en el archivo "Jugadores.txt".
    private boolean verificarNombreEnArchivo(String nombre) {
        String fileName = "Jugadores.txt";
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.startsWith(nombre)) {
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }

// Este método se llama al hacer clic en el botón "Nueva Partida" para iniciar una nueva partida.
    @FXML
    private void NuevaPartida(ActionEvent event) {
        RadioMenuItem selectedDificultad = (RadioMenuItem) Dificultad.getSelectedToggle();
        if (selectedDificultad != null) {
            cambiarDificultad(selectedDificultad.getText()); // Cambiar la dificultad según la opción seleccionada.
        }
        btnReiniciar.setVisible(false); // Ocultar el botón de reinicio.
    }

// Este método se llama al hacer clic en el botón "Salir" para confirmar la salida del juego.
    @FXML
    private void Salir(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmación de salida");
        alert.setHeaderText("");
        alert.setContentText("¿Estás seguro de que quieres salir de la partida de buscaminas?");

        alert.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                try {
                    FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("primary.fxml"));
                    Parent root = fxmlLoader.load();
                    Scene scene = new Scene(root);
                    Stage currentStage = (Stage) btnSalir.getParentPopup().getOwnerWindow();
                    Stage newStage = new Stage();
                    newStage.setScene(scene);
                    newStage.setTitle("Primary Stage");
                    newStage.show();
                    currentStage.close(); // Cerrar la ventana actual.
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        });
    }

// Este método se llama al hacer clic en el botón "Ver Info" para mostrar información sobre el juego.
    @FXML
    private void VerInfo(ActionEvent event) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Información del Juego");
        alert.setHeaderText(null);
        alert.setContentText("El juego consiste en despejar todas las casillas de una pantalla que no oculten una mina.\n"
                + "Al despejar una casilla se mostrará un número, el cual indica la cantidad de minas que hay en las\n"
                + "casillas circundantes. Así, si una casilla tiene el número 3, significa que de las ocho casillas que hay alrededor\n"
                + "(si no es en una esquina o borde) hay 3 con minas y 5 sin minas. Si se descubre una casilla sin número indica\n"
                + "que ninguna de las casillas vecinas tiene mina y éstas se descubren automáticamente.\n"
                + "Si se descubre una casilla con una mina se pierde la partida.\n"
                + "Se puede poner una marca (?) en las casillas que el jugador piensa que hay minas para ayudar a\n"
                + "descubrir las que están cerca.");

        alert.showAndWait();
    }

    // Este método reinicia la partida al hacer clic en el botón "Reiniciar".
    @FXML
    private void reiniciar(ActionEvent event) {
        reiniciarContador(); // Reiniciar el contador de tiempo.
        RadioMenuItem selectedDificultad = (RadioMenuItem) Dificultad.getSelectedToggle();
        if (selectedDificultad != null) {
            cambiarDificultad(selectedDificultad.getText()); // Cambiar la dificultad según la opción seleccionada.
        }
        btnReiniciar.setVisible(false); // Ocultar el botón de reinicio.
    }

// Este método inicia el contador de tiempo.
    private void iniciarContador() {
        detenerContador(); // Detener el contador si ya está en funcionamiento.
        timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            contadorTiempo++; // Incrementar el contador de tiempo cada segundo.
            actualizarContador(); // Actualizar el texto del contador.
        }));
        timeline.setCycleCount(Animation.INDEFINITE); // Hacer que el contador se ejecute indefinidamente.
        timeline.play(); // Iniciar el contador.
    }

// Este método detiene el contador de tiempo.
    private void detenerContador() {
        if (timeline != null) {
            timeline.stop(); // Detener el contador si está en funcionamiento.
        }
    }

// Este método reinicia el contador de tiempo.
    private void reiniciarContador() {
        detenerContador(); // Detener el contador si está en funcionamiento.
        contadorTiempo = 0; // Reiniciar el contador de tiempo.
        actualizarContador(); // Actualizar el texto del contador.
    }

// Este método actualiza el texto del contador de tiempo en la interfaz.
    private void actualizarContador() {
        contador.setText("Tiempo: " + contadorTiempo + " seg");
    }

// Este método guarda el nombre del jugador y el tiempo en el archivo correspondiente.
    private void guardarNombreYTiempo(String nombre, int tiempo, String dificultad) {
        try {
            String archivo = obtenerArchivoDificultad(dificultad); // Obtener el nombre del archivo según la dificultad.

            FileWriter writer = new FileWriter(archivo, true);
            BufferedWriter bufferedWriter = new BufferedWriter(writer);
            bufferedWriter.write(nombre + "," + tiempo); // Escribir el nombre y el tiempo en el archivo.
            bufferedWriter.newLine();
            bufferedWriter.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

// Este método devuelve el nombre del archivo según la dificultad seleccionada.
    private String obtenerArchivoDificultad(String dificultad) {
        switch (dificultad) {
            case "Facil":
                return "Facil.txt";
            case "Medio":
                return "Medio.txt";
            case "Dificil":
                return "Dificil.txt";
            default:
                return "Personalizado.txt";
        }
    }

}
