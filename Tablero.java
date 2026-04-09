
public class Tablero {
    private char[][] matriz;
    private final int TAMANO = 10; 

   
    public Tablero() {
        matriz = new char[TAMANO][TAMANO];
        inicializarTablero();
    }

    
    public void inicializarTablero() {
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j < TAMANO; j++) {
                matriz[i][j] = '-';
            }
        }
    }

    
    public void imprimirTablero() {
        System.out.println("\n  0 1 2 3 4 5 6 7 8 9"); 
        for (int i = 0; i < TAMANO; i++) {
            System.out.print(i + " "); 
            for (int j = 0; j < TAMANO; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
        
        
        System.out.println("------------------------------------------------");
        System.out.println("Desarrollado por: Luis castillo - Carnet: 7690-21-16207");
        System.out.println("------------------------------------------------\n");
    }

    
    public boolean colocarSimbolo(int fila, int columna, char simbolo) {
        
        if (fila >= 0 && fila < TAMANO && columna >= 0 && columna < TAMANO && matriz[fila][columna] == '-') {
            matriz[fila][columna] = simbolo;
            return true; 
        }
        System.out.println("Movimiento inválido. Casilla ocupada o fuera de rango.");
        return false; 
    }

    public boolean verificarGanador(char simbolo) {
        // Revisar Horizontal (-)
        for (int i = 0; i < TAMANO; i++) {
            for (int j = 0; j <= TAMANO - 3; j++) {
                if (matriz[i][j] == simbolo && matriz[i][j+1] == simbolo && matriz[i][j+2] == simbolo) {
                    return true;
                }
            }
        }

    
        for (int i = 0; i <= TAMANO - 3; i++) {
            for (int j = 0; j < TAMANO; j++) {
                if (matriz[i][j] == simbolo && matriz[i+1][j] == simbolo && matriz[i+2][j] == simbolo) {
                    return true;
                }
            }
        }

       
        for (int i = 0; i <= TAMANO - 3; i++) {
            for (int j = 0; j <= TAMANO - 3; j++) {
                if (matriz[i][j] == simbolo && matriz[i+1][j+1] == simbolo && matriz[i+2][j+2] == simbolo) {
                    return true;
                }
            }
        }

        
        for (int i = 2; i < TAMANO; i++) {
            for (int j = 0; j <= TAMANO - 3; j++) {
                if (matriz[i][j] == simbolo && matriz[i-1][j+1] == simbolo && matriz[i-2][j+2] == simbolo) {
                    return true;
                }
            }
        }

        return false; 
    }
    public char[][] getMatriz() {
        return matriz;
    }

    
    public void setMatriz(char[][] nuevaMatriz) {
        this.matriz = nuevaMatriz;
    }}