import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;
import java.util.ArrayList;



public class GestorArchivos {
    
    
    private String nombreArchivo = "partida_totito.txt";

    
    public void guardarPartida(Jugador j1, Jugador j2, Jugador turnoActual, char[][] matriz) {
        try {
            FileWriter archivo = new FileWriter(nombreArchivo);
            PrintWriter escritor = new PrintWriter(archivo);

            
            escritor.println(j1.getNombre() + "," + j1.getSimbolo());
            escritor.println(j2.getNombre() + "," + j2.getSimbolo());
            
            
            escritor.println(turnoActual.getSimbolo());

            
            for (int i = 0; i < 10; i++) {
                for (int j = 0; j < 10; j++) {
                    escritor.print(matriz[i][j]);
                }
                escritor.println(); 
            }

            escritor.close();
            System.out.println("\n✅ ¡Partida guardada exitosamente en " + nombreArchivo + "!");
        } catch (Exception e) {
            System.out.println("\n❌ Error al guardar la partida: " + e.getMessage());
        }
    }

    
    public ArrayList<String> cargarPartida() {
        ArrayList<String> datos = new ArrayList<>();
        try {
            File archivo = new File(nombreArchivo);
            Scanner lector = new Scanner(archivo);
            
            
            while (lector.hasNextLine()) {
                datos.add(lector.nextLine());
            }
            lector.close();
        } catch (Exception e) {
            System.out.println("\n❌ No se encontró una partida guardada previa.");
        }
        return datos;
    }
}