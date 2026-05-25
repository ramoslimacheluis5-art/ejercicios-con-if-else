import java.util.Scanner;

public class Ejercicio04_ImpuestoProgresivo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su ingreso anual (S/.): ");
        double ingreso = scanner.nextDouble();

        if (ingreso < 0) {
            System.out.println("✘ El ingreso no puede ser negativo.");
            scanner.close();
            return;
        }

        double impuesto = 0;
        double porcentajeAplicado = 0;
        String tramo;

        if (ingreso == 0) {
            impuesto = 0;
            porcentajeAplicado = 0;
            tramo = "Sin ingreso";
        } else if (ingreso <= 1000) {
            impuesto = ingreso * 0.05;
            porcentajeAplicado = 5;
            tramo = "Tramo 1: S/. 0 – S/. 1,000 (5%)";
        } else if (ingreso <= 5000) {
            double base = 1000 * 0.05;
            double resto = (ingreso - 1000) * 0.10;
            impuesto = base + resto;
            porcentajeAplicado = 10;
            tramo = "Tramo 2: S/. 1,001 – S/. 5,000 (10% sobre excedente)";
        } else {
            double base1 = 1000 * 0.05;
            double base2 = 4000 * 0.10;
            double resto = (ingreso - 5000) * 0.20;
            impuesto = base1 + base2 + resto;
            porcentajeAplicado = 20;
            tramo = "Tramo 3: más de S/. 5,000 (20% sobre excedente)";
        }

        System.out.println("\n--- RESUMEN DE IMPUESTO ---");
        System.out.printf("Ingreso declarado : S/. %.2f%n", ingreso);
        System.out.println("Tramo aplicado    : " + tramo);
        System.out.printf("Impuesto total    : S/. %.2f%n", impuesto);
        System.out.printf("Ingreso neto      : S/. %.2f%n", ingreso - impuesto);

        scanner.close();
    }
}
