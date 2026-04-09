import java.util.Scanner;
import java.util.ArrayList;


public class Juego {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Tablero tablero = new Tablero();
        GestorArchivos gestor = new GestorArchivos();
        
        Jugador jugador1 = null;
        Jugador jugador2 = null;
        Jugador jugadorActual = null;
        boolean juegoTerminado = false;

        System.out.println("=====================================");
        System.out.println("   ¡BIENVENIDO AL TOTITO 10x10!   ");
        System.out.println("=====================================");
        System.out.println("1. Nuevo Juego");
        System.out.println("2. Cargar Partida Guardada");
        System.out.print("Elige una opción (1 o 2): ");
        int opcion = scanner.nextInt();
        scanner.nextLine(); 

      
        if (opcion == 2) {
            ArrayList<String> datos = gestor.cargarPartida();
            if (!datos.isEmpty() && datos.size() >= 13) {
               
                String[] datosJ1 = datos.get(0).split(",");
                jugador1 = new Jugador(datosJ1[0], datosJ1[1].charAt(0));
                
                
                String[] datosJ2 = datos.get(1).split(",");
                jugador2 = new Jugador(datosJ2[0], datosJ2[1].charAt(0));
                
          
                char simboloTurno = datos.get(2).charAt(0);
                jugadorActual = (simboloTurno == jugador1.getSimbolo()) ? jugador1 : jugador2;

               
                char[][] nuevaMatriz = new char[10][10];
                for (int i = 0; i < 10; i++) {
                    String filaStr = datos.get(i + 3); 
                    for (int j = 0; j < 10; j++) {
                        nuevaMatriz[i][j] = filaStr.charAt(j);
                    }
                }
                tablero.setMatriz(nuevaMatriz);
                System.out.println("\n✅ ¡Partida cargada con éxito! Retomando el juego...");
            } else {
                System.out.println("\n❌ No se pudo cargar. Iniciando un Nuevo Juego por defecto...");
                opcion = 1; 
            }
        }

        
        if (opcion == 1) {
            System.out.print("Ingrese el nombre del Jugador 1: ");
            String nombre1 = scanner.nextLine();
            System.out.print("Ingrese el símbolo para " + nombre1 + " (ejemplo X): ");
            char sim1 = scanner.nextLine().charAt(0);
            jugador1 = new Jugador(nombre1, sim1);

            System.out.print("Ingrese el nombre del Jugador 2: ");
            String nombre2 = scanner.nextLine();
            System.out.print("Ingrese el símbolo para " + nombre2 + " (ejemplo O): ");
            char sim2 = scanner.nextLine().charAt(0);
            jugador2 = new Jugador(nombre2, sim2);

            jugadorActual = jugador1;
        }

        
        while (!juegoTerminado) {
            tablero.imprimirTablero();
            System.out.println("Turno de: " + jugadorActual.getNombre() + " (" + jugadorActual.getSimbolo() + ")");
            System.out.println("💡 TIP: Escribe '-1' en la FILA para GUARDAR la partida y SALIR.");
            
            System.out.print("Ingresa el número de FILA (0 al 9): ");
            int fila = scanner.nextInt();

            
            if (fila == -1) {
                gestor.guardarPartida(jugador1, jugador2, jugadorActual, tablero.getMatriz());
                System.out.println("Saliendo del juego. ¡Hasta pronto!");
                break; 
            }

            System.out.print("Ingresa el número de COLUMNA (0 al 9): ");
            int columna = scanner.nextInt();

            
            boolean jugadaExitosa = tablero.colocarSimbolo(fila, columna, jugadorActual.getSimbolo());

            if (jugadaExitosa) {
                
                if (tablero.verificarGanador(jugadorActual.getSimbolo())) {
                    tablero.imprimirTablero();
                    System.out.println("🎉 ¡FELICIDADES! " + jugadorActual.getNombre() + " HA GANADO EL JUEGO! 🎉");
                    juegoTerminado = true;
                } else {
                    
                    jugadorActual = (jugadorActual == jugador1) ? jugador2 : jugador1;
                }
            }
        }
        
        scanner.close();
    }
}