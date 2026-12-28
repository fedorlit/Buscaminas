<h1 align="center">Buscaminas</h1>

<p align="center">El clásico buscaminas en versión de escritorio, con varias dificultades, jugadores y rankings.</p>

<p align="center">
  <img alt="Java" src="https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="JavaFX" src="https://img.shields.io/badge/JavaFX-1B6AC6?style=for-the-badge&logo=openjdk&logoColor=white">
  <img alt="Maven" src="https://img.shields.io/badge/Maven-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white">
</p>

<p align="center"><img src="docs/demo.gif" width="500" alt="Partida de buscaminas: menú, tablero, banderas y final"></p>

## Funciones

- Cuatro dificultades: fácil (8×8, 10 minas), medio (16×16, 40), difícil (16×30, 99) y personalizada (hasta 35×35).
- Clic izquierdo para descubrir y derecho para marcar con una bandera.
- Las zonas sin minas se despejan solas.
- Cronómetro y ranking de tiempos por dificultad.
- Gestión de jugadores, guardada en archivos de texto.

| Menú | Partida |
| :---: | :---: |
| <img src="docs/menu.png" width="380" alt="Menú principal"> | <img src="docs/juego.png" width="380" alt="Tablero durante una partida"> |

## Cómo ejecutarlo

Necesitas JDK 11 o superior y Maven.

```bash
git clone https://github.com/fedorlit/Buscaminas.git
cd Buscaminas/Buscaminas
mvn clean javafx:run
```

Ejecútalo desde esa carpeta: ahí están los archivos de jugadores y rankings.

## Estructura

Dentro de la carpeta `Buscaminas/`:

```
src/main/java/       controladores de cada pantalla y modelo Jugador
src/main/resources/  vistas FXML e imágenes
*.txt                jugadores y rankings por dificultad
```

---

Proyecto académico de JavaFX.
