package util.helpers;

import java.util.Scanner;

public class Validador {
    private Validador() {
    }

    public static int leerEnteroPositivo(Scanner scanner, String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine();
            try {
                int numero = Integer.parseInt(valor);
                if (numero > 1) {
                    return numero;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Ingresa un entero mayor a 1.");
        }
    }

    public static int leerEnteroEnRango(Scanner scanner, String mensaje, int min, int max) {
        while (true) {
            System.out.print(mensaje);
            String valor = scanner.nextLine();
            try {
                int numero = Integer.parseInt(valor);
                if (numero >= min && numero <= max) {
                    return numero;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Ingresa un numero entre " + min + " y " + max + ".");
        }
    }
}
