package laboratorio02;

public class Juego {
    // Atributos de la clase Juego
    private Tablero tablero;        // Instancia del tablero de juego
    private Jugador jugador1;       // Primer jugador
    private Jugador jugador2;       // Segundo jugador
    private int turnoActual;        // Indica qué jugador tiene el turno (1 o 2)
    private boolean juegoTerminado; // Indica si el juego ha terminado
    
    /**
     * Constructor del juego
     * @param filas Número de filas del tablero
     * @param columnas Número de columnas del tablero
     * @param nombre1 Nombre del primer jugador
     * @param nombre2 Nombre del segundo jugador
     */
    public Juego(int filas, int columnas, String nombre1, String nombre2) {
        this.tablero = new Tablero(filas, columnas);
        this.jugador1 = new Jugador(nombre1);
        this.jugador2 = new Jugador(nombre2);
        this.turnoActual = 1; // Inicia el jugador 1
        this.juegoTerminado = false;
    }
    
    /**
     * Método principal que controla el flujo del juego
     * Maneja los turnos, jugadas y determina el final
     */
    public void jugar() {
        while (!juegoTerminado) {
            Jugador jugadorActual = (turnoActual == 1) ? jugador1 : jugador2;
            boolean mantenerTurno = procesarTurno(jugadorActual);
            
            // Si el jugador no encontró un par, cambiar turno
            if (!mantenerTurno) {
                cambiarTurno();
            }
            
            // Verificar si el juego terminó
            if (tablero.juegoCompleto()) {
                juegoTerminado = true;
            }
        }
    }
    
    /**
     * Método que maneja la lógica del turno para cada jugador
     * @param jugador El jugador que está jugando
     * @return true si el jugador mantiene el turno (encontró un par), false si no
     */
    public boolean procesarTurno(Jugador jugador) {
        // Este método será llamado desde Main, que manejará la interfaz
        // Aquí solo verificamos las coordenadas y procesamos el resultado
        return false; // Valor por defecto, se sobrescribirá desde Main
    }
    
    /**
     * Método para procesar un intento de jugada
     * @param fila1 Fila de la primera ficha
     * @param col1 Columna de la primera ficha
     * @param fila2 Fila de la segunda ficha
     * @param col2 Columna de la segunda ficha
     * @return true si las fichas forman un par, false si no
     */
    public boolean procesarJugada(int fila1, int col1, int fila2, int col2) {
        // Validar que las coordenadas sean diferentes
        if (fila1 == fila2 && col1 == col2) {
            return false; // No puede seleccionar la misma casilla dos veces
        }
        
        // Seleccionar las fichas
        if (!tablero.seleccionarFicha(fila1, col1) || !tablero.seleccionarFicha(fila2, col2)) {
            return false; // Una de las fichas no pudo ser seleccionada
        }
        
        // Verificar si forman un par
        if (tablero.verificarPar(fila1, col1, fila2, col2)) {
            // Es un par, el jugador gana un punto
            Jugador jugadorActual = (turnoActual == 1) ? jugador1 : jugador2;
            jugadorActual.incrementarPuntos();
            return true;
        } else {
            // No es un par, ocultar las fichas después de mostrarlas
            return false;
        }
    }
    
    /**
     * Método para cambiar el turno entre jugadores
     */
    public void cambiarTurno() {
        turnoActual = (turnoActual == 1) ? 2 : 1;
    }
    
    /**
     * Método para determinar el ganador del juego
     * @return String con el resultado del juego
     */
    public String ganador() {
        int puntos1 = jugador1.getPuntos();
        int puntos2 = jugador2.getPuntos();
        
        if (puntos1 > puntos2) {
            return "¡" + jugador1.getNombre() + " es el ganador!";
        } else if (puntos2 > puntos1) {
            return "¡" + jugador2.getNombre() + " es el ganador!";
        } else {
            return "¡Es un empate!";
        }
    }
    
    /**
     * Método para reiniciar el juego para una nueva partida
     */
    public void reiniciarJuego() {
        jugador1.reiniciarPuntos();
        jugador2.reiniciarPuntos();
        this.tablero = new Tablero(tablero.getFilas(), tablero.getColumnas());
        this.turnoActual = 1;
        this.juegoTerminado = false;
    }
    
    /**
     * Getter para obtener el tablero
     * @return El tablero del juego
     */
    public Tablero getTablero() {
        return tablero;
    }
    
    /**
     * Getter para obtener el primer jugador
     * @return El jugador 1
     */
    public Jugador getJugador1() {
        return jugador1;
    }
    
    /**
     * Getter para obtener el segundo jugador
     * @return El jugador 2
     */
    public Jugador getJugador2() {
        return jugador2;
    }
    
    /**
     * Getter para obtener el turno actual
     * @return 1 si es turno del jugador 1, 2 si es turno del jugador 2
     */
    public int getTurnoActual() {
        return turnoActual;
    }
    
    /**
     * Getter para verificar si el juego terminó
     * @return true si el juego terminó, false si no
     */
    public boolean isJuegoTerminado() {
        return juegoTerminado;
    }
    
    /**
     * Método para obtener el jugador actual
     * @return El jugador que tiene el turno actual
     */
    public Jugador getJugadorActual() {
        return (turnoActual == 1) ? jugador1 : jugador2;
    }
}