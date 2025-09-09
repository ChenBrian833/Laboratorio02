package laboratorio02;

/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos  
 * Laboratorio 2 - Juego de Memoria
 * 
 * @author Brian Bolaños, 24846
 * Fecha de creación: Septiembre 2025
 * 
 * Clase Ficha: Representa cada ficha individual del tablero de juego.
 * Encapsula la información de cada ficha (símbolo, visibilidad, estado de emparejamiento).
 */

public class Ficha {
    // Atributos de la clase Ficha
    private String emoji;        // Emoji que representa la ficha
    private boolean visible;     // Indica si la ficha está visible o no
    private boolean emparejada;  // Indica si la ficha ya fue emparejada
    
    /**
     * Constructor de la clase Ficha
     * @param emoji El emoji que representará esta ficha
     */
    public Ficha(String emoji) {
        this.emoji = emoji;
        this.visible = false;    // Por defecto las fichas inician ocultas
        this.emparejada = false; // Por defecto no están emparejadas
    }
    
    /**
     * Método para mostrar la ficha (hacerla visible)
     */
    public void mostrar() {
        if (!emparejada) {  // Solo se puede mostrar si no está emparejada
            this.visible = true;
        }
    }
    
    /**
     * Método para ocultar la ficha si no fue emparejada
     */
    public void ocultar() {
        if (!emparejada) {  // Solo se puede ocultar si no está emparejada
            this.visible = false;
        }
    }
    
    /**
     * Método para emparejar la ficha y marcarla como tal
     */
    public void emparejar() {
        this.emparejada = true;
        this.visible = true;  // Una ficha emparejada siempre está visible
    }
    
    /**
     * Getter para obtener el símbolo de la ficha
     * @return El emoji de la ficha
     */
    public String getSimbolo() {
        return this.emoji;
    }
    
    /**
     * Getter para verificar si la ficha está visible
     * @return true si la ficha está visible, false si no
     */
    public boolean isVisible() {
        return this.visible;
    }
    
    /**
     * Getter para verificar si la ficha está emparejada
     * @return true si la ficha está emparejada, false si no
     */
    public boolean isEmparejada() {
        return this.emparejada;
    }
}