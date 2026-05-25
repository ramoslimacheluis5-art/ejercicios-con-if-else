import java.util.Scanner;

public class Ejercicio07_RendimientoLaboral {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Evalúe cada criterio del 1 al 10:");

        System.out.print("Puntualidad   (1–10): ");
        int puntualidad = scanner.nextInt();

        System.out.print("Productividad (1–10): ");
        int productividad = scanner.nextInt();

        System.out.print("Cumplimiento  (1–10): ");
        int cumplimiento = scanner.nextInt();

        if (puntualidad < 1 || puntualidad > 10 ||
            productividad < 1 || productividad > 10 ||
            cumplimiento < 1 || cumplimiento > 10) {
            System.out.println("✘ Valores inválidos. Cada criterio debe estar entre 1 y 10.");
            scanner.close();
            return;
        }

        double promedio = (puntualidad + productividad + cumplimiento) / 3.0;
        String clasificacion;
        String descripcion;

        if (promedio >= 9) {
            clasificacion = "EXCELENTE";
            descripcion = "Rendimiento sobresaliente. Candidato a reconocimiento.";
        } else if (promedio >= 7) {
            clasificacion = "BUENO";
            descripcion = "Buen desempeño general. Pequeñas áreas de mejora.";
        } else if (promedio >= 5) {
            clasificacion = "REGULAR";
            descripcion = "Desempeño aceptable. Se requiere plan de mejora.";
        } else {
            clasificacion = "DEFICIENTE";
            descripcion = "Rendimiento bajo. Se requiere intervención inmediata.";
        }

        System.out.println("\n--- REPORTE DE RENDIMIENTO LABORAL ---");
        System.out.println("Puntualidad   : " + puntualidad + "/10");
        System.out.println("Productividad : " + productividad + "/10");
        System.out.println("Cumplimiento  : " + cumplimiento + "/10");
        System.out.printf("Promedio      : %.2f/10%n", promedio);
        System.out.println("Clasificación : " + clasificacion);
        System.out.println("Observación   : " + descripcion);

        scanner.close();
    }
}
