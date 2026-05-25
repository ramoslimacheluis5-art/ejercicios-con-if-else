import java.util.Scanner;

public class Ejercicio10_EvaluadorNumeroComplejo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese un número entero: ");
        int numero = scanner.nextInt();

        System.out.println("\n--- ANÁLISIS DEL NÚMERO: " + numero + " ---");

        // 1. Positivo, negativo o cero
        if (numero > 0) {
            System.out.println("Signo    : POSITIVO");
        } else if (numero < 0) {
            System.out.println("Signo    : NEGATIVO");
        } else {
            System.out.println("Signo    : CERO");
        }

        // 2. Par o impar (solo si no es cero)
        if (numero != 0) {
            if (numero % 2 == 0) {
                System.out.println("Paridad  : PAR");
            } else {
                System.out.println("Paridad  : IMPAR");
            }
        } else {
            System.out.println("Paridad  : El cero no es par ni impar en este contexto.");
        }

        // 3. Múltiplos de 3, 5 o ambos (FizzBuzz)
        if (numero != 0) {
            boolean mult3 = numero % 3 == 0;
            boolean mult5 = numero % 5 == 0;

            if (mult3 && mult5) {
                System.out.println("Múltiplo : FIZZBUZZ (múltiplo de 3 y de 5)");
            } else if (mult3) {
                System.out.println("Múltiplo : FIZZ (múltiplo de 3)");
            } else if (mult5) {
                System.out.println("Múltiplo : BUZZ (múltiplo de 5)");
            } else {
                System.out.println("Múltiplo : No es múltiplo de 3 ni de 5");
            }
        } else {
            System.out.println("Múltiplo : El cero es múltiplo de todos los números.");
        }

        scanner.close();
    }
}
