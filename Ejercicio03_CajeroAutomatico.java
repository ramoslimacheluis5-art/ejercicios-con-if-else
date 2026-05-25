import java.util.Scanner;

public class Ejercicio03_CajeroAutomatico {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final int PIN_CORRECTO = 1234;
        final double LIMITE_DIARIO = 2000.0;
        double saldo = 5000.0;
        double retiradoHoy = 0.0;
        int intentosPin = 0;
        boolean pinVerificado = false;

        System.out.println("========================================");
        System.out.println("       BIENVENIDO AL CAJERO AUTOMÁTICO  ");
        System.out.println("========================================");

        // Validación del PIN (máximo 3 intentos)
        while (intentosPin < 3 && !pinVerificado) {
            System.out.print("Ingrese su PIN: ");
            int pinIngresado = scanner.nextInt();
            intentosPin++;

            if (pinIngresado == PIN_CORRECTO) {
                pinVerificado = true;
                System.out.println("✔ PIN correcto. Acceso concedido.\n");
            } else {
                int intentosRestantes = 3 - intentosPin;
                if (intentosRestantes > 0) {
                    System.out.println("✘ PIN incorrecto. Le quedan " + intentosRestantes + " intento(s).");
                } else {
                    System.out.println("✘ PIN incorrecto.");
                }
            }
        }

        if (!pinVerificado) {
            System.out.println("⛔ Cuenta BLOQUEADA por seguridad. Demasiados intentos fallidos.");
            scanner.close();
            return;
        }

        // Menú de operaciones
        boolean continuar = true;
        while (continuar) {
            System.out.println("--- MENÚ PRINCIPAL ---");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Retirar dinero");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();

            if (opcion == 1) {
                System.out.printf("Saldo disponible: S/. %.2f%n", saldo);
                System.out.printf("Retiro acumulado hoy: S/. %.2f / S/. %.2f%n%n", retiradoHoy, LIMITE_DIARIO);

            } else if (opcion == 2) {
                System.out.print("Ingrese el monto a retirar: S/. ");
                double monto = scanner.nextDouble();

                if (monto <= 0) {
                    System.out.println("✘ El monto debe ser mayor a 0.\n");
                } else if (monto > saldo) {
                    System.out.println("✘ Fondos insuficientes. Saldo actual: S/. " + saldo + "\n");
                } else if ((retiradoHoy + monto) > LIMITE_DIARIO) {
                    double disponibleHoy = LIMITE_DIARIO - retiradoHoy;
                    System.out.printf("✘ Límite diario superado. Puede retirar como máximo S/. %.2f hoy.%n%n", disponibleHoy);
                } else {
                    saldo -= monto;
                    retiradoHoy += monto;
                    System.out.printf("✔ Retiro exitoso de S/. %.2f%n", monto);
                    System.out.printf("   Saldo restante: S/. %.2f%n%n", saldo);
                }

            } else if (opcion == 3) {
                System.out.println("Gracias por usar nuestro cajero. ¡Hasta luego!");
                continuar = false;

            } else {
                System.out.println("✘ Opción no válida. Intente nuevamente.\n");
            }
        }

        scanner.close();
    }
}
