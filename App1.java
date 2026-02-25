public interface Caja_Registradora {

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        System.out.println("Programa Caja Registradora");

        Scanner sc = new Scanner(System.in);

        // Arreglos de denominaciones
        int[] denominaciones = {50000, 20000, 10000, 5000, 2000, 1000, 500, 200, 100, 50};
        int[] existencia = new int[denominaciones.length];
        int[] devolver = new int[denominaciones.length];

        // Leer existencia
        System.out.println("Ingrese la existencia de cada denominación:");

        for (int i = 0; i < denominaciones.length; i++) {
            System.out.print("Denominación $" + denominaciones[i] + ": ");
            existencia[i] = sc.nextInt();
        }

        // Leer valor a devolver
        System.out.print("\nIngrese el valor a devolver: ");
        int valor = sc.nextInt();

        if (valor > 0) {

            int valorRestante = valor;
            int posicion = 0;

            while (valorRestante > 0 && posicion < denominaciones.length) {

                if (valorRestante >= denominaciones[posicion] && existencia[posicion] > 0) {

                    devolver[posicion]++;
                    valorRestante -= denominaciones[posicion];
                    existencia[posicion]--;

                } else {
                    posicion++;
                }
            }

            if (valorRestante > 0) {
                System.out.println("\nNo es posible dar la devuelta exacta.");
            } else {
                System.out.println("\nLa devuelta se compone de:");

                for (int i = 0; i < denominaciones.length; i++) {
                    if (devolver[i] > 0) {

                        if (denominaciones[i] >= 1000) {
                            System.out.println(devolver[i] + " billete(s) de $" + denominaciones[i]);
                        } else {
                            System.out.println(devolver[i] + " moneda(s) de $" + denominaciones[i]);
                        }
                    }
                }
            }

        } else {
            System.out.println("Debe ingresar un valor positivo.");
        }

        sc.close();
    }
}
