/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package parcial2;

import java.util.Scanner;

/**
 *
 * @author valex
 */
public class parcia2serie2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    int opc;
        Scanner lector = new Scanner(System.in);
        do {
            System.out.println("+++++++++++Ccalculadora de matrices parcial IIserie+++++++++++");
            System.out.println("1. (5a) + (3b)");
            System.out.println("2. a + b");
            System.out.println("3. (2a) - (2b)");
            System.out.println("4. Salir");
            opc = lector.nextInt();
            switch (opc) {
                case 1: {
                    opcion1();
                    System.out.println("opc 1");
                    break;
                }
                case 2: {
                    opcion2();
                    System.out.println("opc 2");
                    break;
                }
                case 3: {
                opcion3();
                    System.out.println("opc 3");
                    break;
                }
                case 4: {
                    break;
                }
                default: {
                    System.out.println("Revise operación");
                }
            }

        } while (opc != 4);
    }

    public static void opcion1() {
        int[][] B = new int[3][1];
        int[][] A = new int[3][1];
        int[][] R = new int[3][1];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                R[i][j] = 5 * A[i][j] + 3 * B[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }
    }

    public static void opcion2() {
        int[][] A = new int[3][1];
        int[][] B = new int[3][1];
        int[][] R = new int[3][1];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                R[i][j] = A[i][j] + B[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }
    }
        public static void opcion3() {
        int[][] A = new int[3][1];
        int[][] B = new int[3][1];
        int[][] R = new int[3][1];
        int i, j;
        Scanner lector = new Scanner(System.in);
        System.out.println("Ingrese los valres de A");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                A[i][j] = lector.nextInt();
            }
        }
        System.out.println("Ingrese los valres de B");
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                B[i][j] = lector.nextInt();
            }
        }
        for (i = 0; i < 3; i++) {
            for (j = 0; j < 1; j++) {
                R[i][j] = 2*A[i][j] - 2*B[i][j];
                System.out.println("|" + R[i][j] + "|");
            }
            System.out.println("");
        }

    }
        
}