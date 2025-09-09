package laboratorio02;
/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos  
 * Laboratorio 2 -
 * 
 *  Brian Bolaños, 24846

 */

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    
    /**
     * Método principal del programa
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        System.out.println("=================================");
        System.out.println("  BIENVENIDO AL JUEGO DE MEMORIA  ");
        System.out.println("=================================");
        
        boolean continuarJugando = true;
        
        // Bucle principal del programa
        while (continuarJugando) {
            try {
                // Mostrar menú y obtener configuración del juego
                mostrarMenu();
                int[] dimensiones = pedirDimensiones();
                String[] nombres = pedirNombres();
                
                // Crear e iniciar el juego
                Juego juego = new Juego(dimensiones[0], dimensiones[1], nombres[0], nombres[1]);
                jugarPartida(juego);
                
                // Mostrar resultados
                mostrarResultados(juego);
                
                // Preguntar si desea continuar
                continuarJugando = preguntarNuevaPartida();
                
            } catch (Exception e) {
                System.out.println("Error inesperado: " + e.getMessage());
                System.out.println("Reiniciando el programa...\n");
            }
        }
        
        System.out.println("\n¡Gracias por jugar! ¡Hasta la próxima!");
        scanner.close();
    }
    
    /**
     * Muestra el menú principal del juego
     */
    public static void mostrarMenu() {
        System.out.println("\n=== CONFIGURACIÓN DEL JUEGO ===");
        System.out.println("Instrucciones:");
        System.out.println("- Dos jugadores se turnan para encontrar pares de emojis");
        System.out.println("- En cada turno, selecciona dos casillas");
        System.out.println("- Si coinciden, ganas un punto y conservas el turno");
        System.out.println("- Si no coinciden, pierdes el turno");
        System.out.println("- Gana quien encuentre más pares\n");
    }
    
    /**
     * Solicita al usuario las dimensiones del tablero
     * @return Array con [filas, columnas]
     */
    public static int[] pedirDimensiones() {
        int filas = 0, columnas = 0;
        boolean dimensionesValidas = false;
        
        while (!dimensionesValidas) {
            try {
                System.out.println("=== TAMAÑO DEL TABLERO ===");
                System.out.println("El tablero debe tener un número par de casillas");
                System.out.println("Tamaño mínimo: 2x2, Tamaño máximo: 20x20");
                
                System.out.print("Ingresa el número de filas (2-20): ");
                filas = scanner.nextInt();
                
                System.out.print("Ingresa el número de columnas (2-20): ");
                columnas = scanner.nextInt();
                
                // Validaciones
                if (filas < 2 || filas > 20 || columnas < 2 || columnas > 20) {
                    System.out.println("Error: Las dimensiones deben estar entre 2 y 20.\n");
                    continue;
                }
                
                if ((filas * columnas) % 2 != 0) {
                    System.out.println("Error: El tablero debe tener un número par de casillas.\n");
                    continue;
                }
                
                if ((filas * columnas) / 2 > 32) {
                    System.out.println("Error: Tablero muy grande. Máximo 32 pares (64 casillas).\n");
                    continue;
                }
                
                dimensionesValidas = true;
                
            } catch (InputMismatchException e) {
                System.out.println("Error: Por favor ingresa números enteros válidos.\n");
                scanner.nextLine(); // Limpiar buffer
            }
        }
        
        return new int[]{filas, columnas};
    }
    
    /**
     * Solicita los nombres de los jugadores
     * @return Array con los nombres de los jugadores
     */
    public static String[] pedirNombres() {
        scanner.nextLine(); // Limpiar buffer del scanner
        
        System.out.println("\n=== NOMBRES DE JUGADORES ===");
        
        System.out.print("Nombre del Jugador 1: ");
        String nombre1 = scanner.nextLine().trim();
        if (nombre1.isEmpty()) {
            nombre1 = "Jugador 1";
        }
        
        System.out.print("Nombre del Jugador 2: ");
        String nombre2 = scanner.nextLine().trim();
        if (nombre2.isEmpty()) {
            nombre2 = "Jugador 2";
        }
        
        return new String[]{nombre1, nombre2};
    }
    
    /**
     * Controla el flujo de una partida completa
     * @param juego La instancia del juego a jugar
     */
    public static void jugarPartida(Juego juego) {
        System.out.println("\n🎮 ¡COMIENZA EL JUEGO! 🎮\n");
        
        while (!juego.getTablero().juegoCompleto()) {
            // Mostrar estado actual
            mostrarEstadoJuego(juego);
            
            // Procesar turno del jugador actual
            boolean encontroPar = procesarTurnoJugador(juego);
            
            // Si no encontró par, cambiar turno
            if (!encontroPar) {
                juego.cambiarTurno();
            }
            
            // Pausa para que el usuario pueda ver el resultado
            if (!juego.getTablero().juegoCompleto()) {
                System.out.println("\nPresiona Enter para continuar...");
                scanner.nextLine();
            }
        }
    }
    
    /**
     * Muestra el estado actual del juego
     * @param juego La instancia del juego
     */
    public static void mostrarEstadoJuego(Juego juego) {
        System.out.println("=".repeat(50));
        System.out.println("TABLERO ACTUAL:");
        System.out.println(juego.getTablero().mostrarTablero());
        
        System.out.println("PUNTUACIONES:");
        System.out.println(juego.getJugador1().getNombre() + ": " + juego.getJugador1().getPuntos() + " pares");
        System.out.println(juego.getJugador2().getNombre() + ": " + juego.getJugador2().getPuntos() + " pares");
        
        System.out.println("\n🎯 Turno de: " + juego.getJugadorActual().getNombre());
        System.out.println("=".repeat(50));
    }
    
    /**
     * Procesa el turno de un jugador
     * @param juego La instancia del juego
     * @return true si el jugador encontró un par, false si no
     */
    public static boolean procesarTurnoJugador(Juego juego) {
        int[] coordenadas1 = null;
        int[] coordenadas2 = null;
        boolean jugadaValida = false;
        
        while (!jugadaValida) {
            try {
                // Pedir primera casilla
                coordenadas1 = pedirCoordenadas("primera", juego.getTablero());
                if (coordenadas1 == null) continue;
                
                // Mostrar primera ficha
                juego.getTablero().seleccionarFicha(coordenadas1[0], coordenadas1[1]);
                System.out.println("\nTablero después de seleccionar la primera ficha:");
                System.out.println(juego.getTablero().mostrarTablero());
                
                // Pedir segunda casilla
                coordenadas2 = pedirCoordenadas("segunda", juego.getTablero());
                if (coordenadas2 == null) {
                    // Si cancela la segunda, ocultar la primera
                    juego.getTablero().ocultarFichasSinPar();
                    continue;
                }
                
                // Verificar que no sea la misma casilla
                if (coordenadas1[0] == coordenadas2[0] && coordenadas1[1] == coordenadas2[1]) {
                    System.out.println("❌ No puedes seleccionar la misma casilla dos veces.");
                    juego.getTablero().ocultarFichasSinPar();
                    continue;
                }
                
                jugadaValida = true;
                
            } catch (Exception e) {
                System.out.println("❌ Error en la jugada: " + e.getMessage());
                juego.getTablero().ocultarFichasSinPar();
            }
        }
        
        // Procesar la jugada
        boolean esPar = juego.procesarJugada(coordenadas1[0], coordenadas1[1], 
                                           coordenadas2[0], coordenadas2[1]);
        
        // Mostrar resultado
        System.out.println("\nTablero después de la jugada:");
        System.out.println(juego.getTablero().mostrarTablero());
        
        if (esPar) {
            System.out.println("🎉 ¡Excelente! " + juego.getJugadorActual().getNombre() + 
                             " encontró un par. Conservas el turno.");
        } else {
            System.out.println("😔 Las fichas no coinciden. Las fichas se ocultan y pierdes el turno.");
            // Dar tiempo para ver las fichas antes de ocultarlas
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            juego.getTablero().ocultarFichasSinPar();
        }
        
        return esPar;
    }
    
    /**
     * Solicita coordenadas al usuario
     * @param orden "primera" o "segunda" para mostrar al usuario
     * @param tablero El tablero del juego para validar
     * @return Array con [fila, columna] o null si la entrada es inválida
     */
    public static int[] pedirCoordenadas(String orden, Tablero tablero) {
        int fila = -1, columna = -1;
        boolean coordinadasValidas = false;
        
        while (!coordinadasValidas) {
            try {
                System.out.println("\nSelecciona la " + orden + " casilla:");
                System.out.print("Fila (1-" + tablero.getFilas() + "): ");
                fila = scanner.nextInt();
                
                System.out.print("Columna (1-" + tablero.getColumnas() + "): ");
                columna = scanner.nextInt();
                
                // Convertir a índices base 0
                fila--;
                columna--;
                
                // Validar coordenadas
                if (!tablero.validarCoordenadas(fila, columna)) {
                    if (fila < 0 || fila >= tablero.getFilas() || 
                        columna < 0 || columna >= tablero.getColumnas()) {
                        System.out.println("❌ Coordenadas fuera del tablero.");
                    } else {
                        System.out.println("❌ Esa ficha ya fue emparejada.");
                    }
                    continue;
                }
                
                coordinadasValidas = true;
                
            } catch (InputMismatchException e) {
                System.out.println("❌ Por favor ingresa números enteros válidos.");
                scanner.nextLine(); // Limpiar buffer
            }
        }
        
        return new int[]{fila, columna};
    }
    
    /**
     * Muestra los resultados finales del juego
     * @param juego La instancia del juego terminado
     */
    public static void mostrarResultados(Juego juego) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🏆 ¡JUEGO TERMINADO! 🏆");
        System.out.println("=".repeat(50));
        
        System.out.println("TABLERO FINAL:");
        System.out.println(juego.getTablero().mostrarTablero());
        
        System.out.println("PUNTUACIONES FINALES:");
        System.out.println("🔹 " + juego.getJugador1().getNombre() + ": " + 
                          juego.getJugador1().getPuntos() + " pares");
        System.out.println("🔹 " + juego.getJugador2().getNombre() + ": " + 
                          juego.getJugador2().getPuntos() + " pares");
        
        System.out.println("\n🎊 " + juego.ganador() + " 🎊");
        System.out.println("=".repeat(50));
    }
    
    /**
     * Pregunta al usuario si desea jugar una nueva partida
     * @return true si desea continuar, false si no
     */
    public static boolean preguntarNuevaPartida() {
        scanner.nextLine(); // Limpiar buffer
        String respuesta = "";
        
        while (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n")) {
            System.out.print("\n¿Deseas jugar otra partida? (s/n): ");
            respuesta = scanner.nextLine().trim();
            
            if (respuesta.isEmpty()) {
                respuesta = "n";
            }
            
            if (!respuesta.equalsIgnoreCase("s") && !respuesta.equalsIgnoreCase("n")) {
                System.out.println("Por favor, responde 's' para sí o 'n' para no.");
            }
        }
        
        return respuesta.equalsIgnoreCase("s");
    }
}