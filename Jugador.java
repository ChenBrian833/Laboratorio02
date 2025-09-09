package laboratorio02;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos  
 * Laboratorio 2 - Juego de Memoria
 * 
 * @author Brian Bolaños, 24846
 * Fecha de creación: Septiembre 2025
 * 
 * Clase Jugador: Representa a cada jugador del juego.
 * Almacena la información del jugador (nombre, puntuación) y 
 * proporciona métodos para actualizar su estado.
 */

public class Jugador {
    // Atributos de la clase Jugador
    private String nombre;  // Nombre del jugador
    private int puntos;     // Puntuación actual del jugador
    
    /**
     * Constructor de la clase Jugador
     * @param nombre El nombre del jugador
     */
    public Jugador(String nombre) {
        this.nombre = nombre;
        this.puntos = 0;  // Los jugadores inician con 0 puntos
    }
    
    /**
     * Método para incrementar la puntuación del jugador en 1
     * Se usa cuando el jugador encuentra un par correcto
     */
    public void incrementarPuntos() {
        this.puntos++;
    }
    
    /**
     * Método para reiniciar la puntuación del jugador a 0
     * Se usa para nuevas partidas
     */
    public void reiniciarPuntos() {
        this.puntos = 0;
    }
    
    /**
     * Getter para obtener el nombre del jugador
     * @return El nombre del jugador
     */
    public String getNombre() {
        return this.nombre;
    }
    
    /**
     * Getter para obtener los puntos del jugador
     * @return La puntuación actual del jugador
     */
    public int getPuntos() {
        return this.puntos;
    }
}