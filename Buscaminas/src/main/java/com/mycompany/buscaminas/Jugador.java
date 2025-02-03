/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.buscaminas;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.StringProperty;
import javafx.beans.property.SimpleStringProperty;

/**
 *
 * @author pablo
 */
public class Jugador {
    // Propiedades del jugador
    private final StringProperty Nombre = new SimpleStringProperty();
    private final StringProperty pathImagen = new SimpleStringProperty();
    private final IntegerProperty tiempo = new SimpleIntegerProperty();

    // Constructor para crear un jugador con nombre e imagen
    public Jugador(String nombre, String imagen) {
        this.Nombre.setValue(nombre);
        this.pathImagen.setValue(imagen);
    }

    // Constructor para crear un jugador con nombre y tiempo (para el ranking)
    public Jugador(String nombre, int tiempo) {
        this.Nombre.setValue(nombre);
        this.tiempo.setValue(tiempo);
    }

    // Métodos getter y setter para el nombre del jugador
    public final StringProperty NombreProperty() {
        return this.Nombre;
    }

    public final String getNombre() {
        return this.NombreProperty().get();
    }

    public final void setNombre(final String Nombre) {
        this.NombreProperty().set(Nombre);
    }

    // Métodos getter y setter para la ruta de la imagen del jugador
    public final StringProperty pathImagenProperty() {
        return this.pathImagen;
    }

    public final String getPathImagen() {
        return pathImagenProperty().get();
    }

    public final void setPathImagen(final String pathImagen) {
        this.pathImagenProperty().set(pathImagen);
    }

    // Método getter para la imagen del jugador
    public final String getImagen() {
        return this.pathImagenProperty().get();
    }

    // Métodos getter y setter para el tiempo del jugador
    public final IntegerProperty tiempoProperty() {
        return this.tiempo;
    }

    public final int getTiempo() {
        return this.tiempoProperty().get();
    }

    public final void setTiempo(final int tiempo) {
        this.tiempoProperty().set(tiempo);
    }
}
