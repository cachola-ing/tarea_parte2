/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tareajuegos2;

import java.util.Scanner;

/**
 *
 * @author Carlos Antonio
 */
public class TareaJuegos2 {

    static final int tamano = 6;
    static final int bombas = 5;

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        char[][] tablero;
        char[][] visible;

        System.out.println("=== BUSCA MINAS ===");
        System.out.println("1. Modo estatico");
        System.out.println("2. Modo dinamico");
        int modo = scanner.nextInt();

        System.out.println("=== MODO DE VISUALIZACION ===");
        System.out.println("1. Modo simple");
        System.out.println("2. Modo silencioso(Tryhard)");
        int ver = scanner.nextInt();

        tablero = crearTablero(modo);
        visible = crearTableroVacio();

        boolean seAcabo = false;

        while (!seAcabo) {

            imprimirTablero(visible, ver);

            int fila = leerNumero(scanner, "Fila (0-5): ");
            int columna = leerNumero(scanner, "Columna (0-5): ");

            if (!validarPosicion(fila, columna)) {
                System.out.println("Coordenada invalida, ingerese de nuevo");
                continue;
            }

            if (visible[fila][columna] == 'X') {
                System.out.println("Ya atacaste esa posicion");
                continue;
            }

            if (tablero[fila][columna] == '*') {
                System.out.println("BOOM!");
                visible[fila][columna] = 'X';
                seAcabo = true;
            } else {
                System.out.println("Uff, no era una bomba");
                visible[fila][columna] = 'X';
            }
        }

        System.out.println("=== GAME OVER ===");
        imprimirTablero(tablero, 1);

    }//fin clase

    public static char[][] crearTablero(int modo) {

        char[][] tab = new char[tamano][tamano];

        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                tab[i][j] = '#';
            }
        }

        if (modo == 1) {

            tab[0][0] = '*';
            tab[1][0] = '*';
            tab[2][0] = '*';
            tab[3][0] = '*';
            tab[5][0] = '*';
            tab[5][1] = '*';
        } else {

            int puesto = 0;

            while (puesto < bombas) {
                int fila = (int) (Math.random() * tamano);
                int columna = (int) (Math.random() * tamano);

                if (tab[fila][columna] != '*') {
                    tab[fila][columna] = '*';
                    puesto++;
                }
            }
        }

        return tab;
    }

    public static char[][] crearTableroVacio() {
        char[][] crearTablero = new char[tamano][tamano];

        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {
                crearTablero[i][j] = '#';
            }
        }

        return crearTablero;
    }

    public static boolean validarPosicion(int fila, int columna) {
        return fila >= 0 && fila < tamano && columna >= 0 && columna < tamano;
    }

    public static int leerNumero(Scanner scanner, String msg) {
        System.out.print(msg);
        return scanner.nextInt();
    }

    public static void imprimirTablero(char[][] tab, int modo) {

        System.out.println("TABLERO:");

        for (int i = 0; i < tamano; i++) {
            for (int j = 0; j < tamano; j++) {

                if (modo == 2) {

                    if (tab[i][j] == '*') {
                        System.out.print(" ");
                    } else {
                        System.out.print(tab[i][j]);
                    }
                } else {
                    System.out.print(tab[i][j]);
                }

                System.out.print(" ");
            }
            System.out.println();
        }
    }

}//fin del main
