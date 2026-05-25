import java.util.Scanner;

public class Ejercicio09_ValidacionContrasenaSegura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese una contraseña para validar: ");
        String contrasena = scanner.nextLine();

        boolean tieneLongitud = contrasena.length() >= 8;
        boolean tieneMayuscula = false;
        boolean tieneNumero = false;
        boolean tieneSimbolo = false;

        for (int i = 0; i < contrasena.length(); i++) {
            char c = contrasena.charAt(i);

            if (Character.isUpperCase(c)) {
                tieneMayuscula = true;
            } else if (Character.isDigit(c)) {
                tieneNumero = true;
            } else if (!Character.isLetterOrDigit(c)) {
                tieneSimbolo = true;
            }
        }

        boolean esSegura = tieneLongitud && tieneMayuscula && tieneNumero && tieneSimbolo;

        System.out.println("\n--- RESULTADO DE VALIDACIÓN ---");
        System.out.println("Mínimo 8 caracteres : " + (tieneLongitud   ? "✔ Sí (" + contrasena.length() + " caracteres)" : "✘ No (tiene " + contrasena.length() + ")"));
        System.out.println("Contiene mayúscula  : " + (tieneMayuscula  ? "✔ Sí" : "✘ No"));
        System.out.println("Contiene número     : " + (tieneNumero     ? "✔ Sí" : "✘ No"));
        System.out.println("Contiene símbolo    : " + (tieneSimbolo    ? "✔ Sí" : "✘ No"));

        if (esSegura) {
            System.out.println("\n✔ Contraseña SEGURA. Cumple todos los requisitos.");
        } else {
            System.out.println("\n✘ Contraseña INSEGURA. Corrija lo siguiente:");
            if (!tieneLongitud)   System.out.println("  - Debe tener al menos 8 caracteres.");
            if (!tieneMayuscula)  System.out.println("  - Debe incluir al menos una letra mayúscula.");
            if (!tieneNumero)     System.out.println("  - Debe incluir al menos un número.");
            if (!tieneSimbolo)    System.out.println("  - Debe incluir al menos un símbolo (ej: @, #, !, %).");
        }

        scanner.close();
    }
}
