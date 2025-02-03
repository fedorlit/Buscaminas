/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.buscaminas;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author pablo
 */
/**
 * Clase de utilidad para la lectura y escritura de datos de jugadores.
 */
public class auxiliar {

    // Lee los datos de los jugadores desde un archivo y los devuelve como una lista de objetos Jugador.

    public static ArrayList<Jugador> leerPersonasJugadores(String filePath) {
        ArrayList<Jugador> personas = new ArrayList<>();

        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] datos = line.split(",");
                if (datos.length == 2) {
                    String nombre = datos[0];
                    String imagen = datos[1];

                    personas.add(new Jugador(nombre, imagen));
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return personas;
    }

    //Guarda los datos de los jugadores en un archivo.
    public static void guardarPersonasJugadores(List<Jugador> personas) {

        String archivo = "Jugadores.txt";
        try {
            FileWriter fw = new FileWriter(archivo);
            for (Jugador persona : personas) {
                fw.write(persona.getNombre() + "," + persona.getImagen());
                fw.write("\n");
            }
            fw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    //Lee los datos de los jugadores de un archivo de ranking y los devuelve como una lista de objetos Jugador.
    public static ArrayList<Jugador> leerPersonasJugadoresRanking(String filePath) {
        ArrayList<Jugador> personas = new ArrayList<>();

        try {
            File file = new File(filePath);
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] datos = line.split(",");
                if (datos.length == 2) {
                    String nombre = datos[0];
                    int tiempo = Integer.parseInt(datos[1]); // Convertir la cadena a un entero

                    personas.add(new Jugador(nombre, tiempo));
                }
            }
            scanner.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
        return personas;
    }
}

