import java.util.Scanner;

public class Ejercicio08_TarifasTransporte {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la distancia en km: ");
        double distancia = scanner.nextDouble();

        System.out.print("Tipo de usuario (estudiante/adulto/adulto_mayor): ");
        String tipoUsuario = scanner.next().toLowerCase();

        System.out.print("Horario (normal/nocturno): ");
        String horario = scanner.next().toLowerCase();

        if (distancia <= 0) {
            System.out.println("✘ La distancia debe ser mayor a 0.");
            scanner.close();
            return;
        }

        if (!tipoUsuario.equals("estudiante") && !tipoUsuario.equals("adulto") && !tipoUsuario.equals("adulto_mayor")) {
            System.out.println("✘ Tipo de usuario inválido.");
            scanner.close();
            return;
        }

        if (!horario.equals("normal") && !horario.equals("nocturno")) {
            System.out.println("✘ Horario inválido.");
            scanner.close();
            return;
        }

        // Tarifa base por km
        double tarifaBase;
        if (distancia <= 5) {
            tarifaBase = 2.50;
        } else if (distancia <= 15) {
            tarifaBase = 2.50 + (distancia - 5) * 0.40;
        } else {
            tarifaBase = 2.50 + 10 * 0.40 + (distancia - 15) * 0.30;
        }

        // Descuento por tipo de usuario
        double descuento = 0;
        if (tipoUsuario.equals("estudiante")) {
            descuento = 0.25; // 25% descuento
        } else if (tipoUsuario.equals("adulto_mayor")) {
            descuento = 0.30; // 30% descuento
        }

        double tarifaConDescuento = tarifaBase * (1 - descuento);

        // Recargo nocturno
        double recargo = 0;
        if (horario.equals("nocturno")) {
            recargo = tarifaConDescuento * 0.20; // 20% recargo nocturno
        }

        double tarifaFinal = tarifaConDescuento + recargo;

        System.out.println("\n--- RESUMEN DE TARIFA ---");
        System.out.printf("Distancia          : %.1f km%n", distancia);
        System.out.println("Tipo de usuario    : " + tipoUsuario);
        System.out.println("Horario            : " + horario);
        System.out.printf("Tarifa base        : S/. %.2f%n", tarifaBase);
        System.out.printf("Descuento          : %.0f%% (S/. -%.2f)%n", descuento * 100, tarifaBase * descuento);
        System.out.printf("Recargo nocturno   : S/. %.2f%n", recargo);
        System.out.printf("TOTAL A PAGAR      : S/. %.2f%n", tarifaFinal);

        scanner.close();
    }
}
