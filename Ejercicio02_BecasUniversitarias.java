import java.util.Scanner;

public class Ejercicio02_BecasUniversitarias {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el promedio del estudiante (0–20): ");
        double promedio = scanner.nextDouble();

        System.out.print("¿Los ingresos familiares son bajos? (si/no): ");
        String ingresosBajos = scanner.next().toLowerCase();

        System.out.print("Número de cursos desaprobados: ");
        int cursosDesaprobados = scanner.nextInt();

        boolean tieneIngresosBajos = ingresosBajos.equals("si");

        System.out.println("\n--- RESULTADO DE EVALUACIÓN DE BECA ---");

        if (promedio >= 16 && tieneIngresosBajos && cursosDesaprobados == 0) {
            System.out.println("✔ BECA COMPLETA: Cumple todos los requisitos.");
        } else if (promedio >= 16 && (tieneIngresosBajos || cursosDesaprobados == 0)) {
            System.out.println("✔ BECA PARCIAL: Cumple promedio y al menos otra condición.");
        } else if (promedio >= 16 && !tieneIngresosBajos && cursosDesaprobados > 0) {
            System.out.println("✘ SIN BECA: Buen promedio, pero no cumple condiciones económicas/académicas.");
        } else if (promedio < 16 && tieneIngresosBajos && cursosDesaprobados == 0) {
            System.out.println("✘ SIN BECA: Ingresos bajos y sin cursos reprobados, pero promedio insuficiente.");
        } else {
            System.out.println("✘ SIN BECA: No cumple los requisitos mínimos.");
        }

        System.out.println("\nDetalle:");
        System.out.println("  Promedio           : " + promedio + (promedio >= 16 ? " ✔" : " ✘ (requiere ≥ 16)"));
        System.out.println("  Ingresos bajos     : " + (tieneIngresosBajos ? "Sí ✔" : "No ✘"));
        System.out.println("  Cursos desaprobados: " + cursosDesaprobados + (cursosDesaprobados == 0 ? " ✔" : " ✘ (requiere 0)"));

        scanner.close();
    }
}
