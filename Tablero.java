package laboratorio02;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Tablero {
    // Atributos de la clase Tablero
    private Ficha[][] fichas;      // Array bidimensional que representa el tablero
    private int filas;             // Número de filas del tablero
    private int columnas;          // Número de columnas del tablero
    private int paresRestantes;    // Pares que aún no han sido emparejados
    
    // Array de emojis disponibles para las fichas
    private String[] emojisDisponibles = {"🐶", "🐱", "🐭", "🐰", "🦊", "🐻", "🐼", "🐯", 
                                         "🦁", "🐸", "🐧", "🦄", "🦋", "🌟", "🌈", "⚡", 
                                         "🔥", "❄️", "🌸", "🌺", "🍎", "🍌", "🍓", "🍇",
                                         "🎈", "🎁", "🎉", "🎊", "🏆", "⚽", "🏀", "🎯"};
    
    /**
     * Constructor del tablero
     * @param filas Número de filas del tablero
     * @param columnas Número de columnas del tablero
     */
    public Tablero(int filas, int columnas) {
        this.filas = filas;
        this.columnas = columnas;
        this.fichas = new Ficha[filas][columnas];
        this.paresRestantes = (filas * columnas) / 2;
        inicializarFichas();
    }
    
    /**
     * Método para inicializar las fichas del tablero
     * Distribuye los emojis en pares de forma aleatoria
     */
    private void inicializarFichas() {
        // Verificar que hay suficientes emojis disponibles
        int totalCasillas = filas * columnas;
        if (totalCasillas % 2 != 0) {
            throw new IllegalArgumentException("El tablero debe tener un número par de casillas");
        }
        
        int paresNecesarios = totalCasillas / 2;
        if (paresNecesarios > emojisDisponibles.length) {
            throw new IllegalArgumentException("No hay suficientes emojis para un tablero de este tamaño");
        }
        
        // Crear lista con pares de emojis
        List<String> emojisParaTablero = new ArrayList<>();
        for (int i = 0; i < paresNecesarios; i++) {
            emojisParaTablero.add(emojisDisponibles[i]);
            emojisParaTablero.add(emojisDisponibles[i]); // Añadir el par
        }
        
        // Mezclar los emojis aleatoriamente
        Collections.shuffle(emojisParaTablero);
        
        // Asignar emojis a las fichas del tablero
        int indice = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                fichas[i][j] = new Ficha(emojisParaTablero.get(indice));
                indice++;
            }
        }
    }
    
    /**
     * Método para mostrar el estado actual del tablero
     * @return String con la representación visual del tablero
     */
    public String mostrarTablero() {
        StringBuilder tablero = new StringBuilder();
        
        // Mostrar números de columnas
        tablero.append("   ");
        for (int j = 0; j < columnas; j++) {
            tablero.append(String.format("%3d", j + 1));
        }
        tablero.append("\n");
        
        // Mostrar filas con números
        for (int i = 0; i < filas; i++) {
            tablero.append(String.format("%2d ", i + 1));
            for (int j = 0; j < columnas; j++) {
                if (fichas[i][j].isVisible() || fichas[i][j].isEmparejada()) {
                    tablero.append(" ").append(fichas[i][j].getSimbolo()).append(" ");
                } else {
                    tablero.append(" ▢ "); // Símbolo para fichas ocultas
                }
            }
            tablero.append("\n");
        }
        return tablero.toString();
    }
    
    /**
     * Método para seleccionar y mostrar una ficha
     * @param fila Fila de la ficha a seleccionar (base 0)
     * @param columna Columna de la ficha a seleccionar (base 0)
     * @return true si la ficha pudo ser seleccionada, false si no
     */
    public boolean seleccionarFicha(int fila, int columna) {
        if (!validarCoordenadas(fila, columna)) {
            return false;
        }
        
        fichas[fila][columna].mostrar();
        return true;
    }
    
    /**
     * Método para validar que las coordenadas sean válidas
     * @param fila Fila a validar
     * @param columna Columna a validar
     * @return true si las coordenadas son válidas, false si no
     */
    public boolean validarCoordenadas(int fila, int columna) {
        // Verificar que esté dentro del tablero
        if (fila < 0 || fila >= filas || columna < 0 || columna >= columnas) {
            return false;
        }
        
        // Verificar que la ficha no esté emparejada
        if (fichas[fila][columna].isEmparejada()) {
            return false;
        }
        
        return true;
    }
    
    /**
     * Método para verificar si dos fichas forman un par
     * @param fila1 Fila de la primera ficha
     * @param col1 Columna de la primera ficha
     * @param fila2 Fila de la segunda ficha
     * @param col2 Columna de la segunda ficha
     * @return true si forman un par, false si no
     */
    public boolean verificarPar(int fila1, int col1, int fila2, int col2) {
        // Verificar que las coordenadas sean diferentes
        if (fila1 == fila2 && col1 == col2) {
            return false;
        }
        
        String emoji1 = fichas[fila1][col1].getSimbolo();
        String emoji2 = fichas[fila2][col2].getSimbolo();
        
        if (emoji1.equals(emoji2)) {
            // Son iguales, emparejar las fichas
            fichas[fila1][col1].emparejar();
            fichas[fila2][col2].emparejar();
            paresRestantes--;
            return true;
        }
        
        return false;
    }
    
    /**
     * Método para ocultar las fichas que no formaron par
     */
    public void ocultarFichasSinPar() {
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (!fichas[i][j].isEmparejada()) {
                    fichas[i][j].ocultar();
                }
            }
        }
    }
    
    /**
     * Método para verificar si el juego está completo
     * @return true si todas las fichas fueron emparejadas, false si no
     */
    public boolean juegoCompleto() {
        return paresRestantes == 0;
    }
    
    /**
     * Getter para obtener el número de filas
     * @return Número de filas del tablero
     */
    public int getFilas() {
        return filas;
    }
    
    /**
     * Getter para obtener el número de columnas
     * @return Número de columnas del tablero
     */
    public int getColumnas() {
        return columnas;
    }
}