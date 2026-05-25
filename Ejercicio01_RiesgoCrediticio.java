import java.util.Scanner;

public class Ejercicio01_RiesgoCrediticio {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese su ingreso mensual (S/.): ");
        double ingreso = scanner.nextDouble();

        System.out.print("Ingrese su historial crediticio (bueno/regular/malo): ");
        String historial = scanner.next().toLowerCase();

        System.out.print("Ingrese su edad: ");
        int edad = scanner.nextInt();

        String riesgo;

        if (historial.equals("bueno")) {
            if (ingreso >= 3000) {
                if (edad >= 25 && edad <= 65) {
                    riesgo = "BAJO";
                } else {
                    riesgo = "MEDIO";
                }
            } else if (ingreso >= 1500) {
                riesgo = "MEDIO";
            } else {
                riesgo = "ALTO";
            }
        } else if (historial.equals("regular")) {
            if (ingreso >= 3000 && edad >= 25 && edad <= 65) {
                riesgo = "MEDIO";
            } else {
                riesgo = "ALTO";
            }
        } else if (historial.equals("malo")) {
            riesgo = "ALTO";
        } else {
            riesgo = "DESCONOCIDO (historial inválido)";
        }

        System.out.println("\n--- RESULTADO DE EVALUACIÓN CREDITICIA ---");
        System.out.println("Ingreso mensual : S/. " + ingreso);
        System.out.println("Historial       : " + historial);
        System.out.println("Edad            : " + edad + " años");
        System.out.println("Riesgo          : " + riesgo);

        scanner.close();
    }
}
