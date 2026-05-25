import java.util.Scanner;

public class Ejercicio06_ClasificacionTriangulos {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el lado A: ");
        double a = scanner.nextDouble();

        System.out.print("Ingrese el lado B: ");
        double b = scanner.nextDouble();

        System.out.print("Ingrese el lado C: ");
        double c = scanner.nextDouble();

        System.out.println("\n--- RESULTADO ---");

        if (a <= 0 || b <= 0 || c <= 0) {
            System.out.println("✘ INVÁLIDO: Los lados deben ser mayores a 0.");
        } else if (a + b <= c || a + c <= b || b + c <= a) {
            System.out.println("✘ INVÁLIDO: Los lados ingresados NO forman un triángulo.");
            System.out.println("  (La suma de dos lados siempre debe ser mayor al tercero)");
        } else {
            System.out.println("✔ Los lados SÍ forman un triángulo.");

            if (a == b && b == c) {
                System.out.println("Tipo: EQUILÁTERO (los tres lados son iguales).");
            } else if (a == b || a == c || b == c) {
                System.out.println("Tipo: ISÓSCELES (exactamente dos lados son iguales).");
            } else {
                System.out.println("Tipo: ESCALENO (todos los lados son distintos).");
            }
        }

        scanner.close();
    }
}
