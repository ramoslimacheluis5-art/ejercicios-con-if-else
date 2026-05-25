import java.util.Scanner;

public class Ejercicio05_LoginConBloqueo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        final String USUARIO_CORRECTO = "admin";
        final String PASSWORD_CORRECTA = "java2024";
        final int MAX_INTENTOS = 3;
        int intentos = 0;
        boolean accesoOtorgado = false;

        System.out.println("========================================");
        System.out.println("       SISTEMA DE INICIO DE SESIÓN      ");
        System.out.println("========================================");

        while (intentos < MAX_INTENTOS && !accesoOtorgado) {
            System.out.print("Usuario   : ");
            String usuario = scanner.next();

            System.out.print("Contraseña: ");
            String password = scanner.next();

            intentos++;

            if (usuario.equals(USUARIO_CORRECTO) && password.equals(PASSWORD_CORRECTA)) {
                accesoOtorgado = true;
                System.out.println("\n✔ Acceso CONCEDIDO. Bienvenido, " + usuario + "!");
            } else {
                int restantes = MAX_INTENTOS - intentos;
                if (restantes > 0) {
                    System.out.println("✘ Usuario o contraseña incorrectos. Intentos restantes: " + restantes + "\n");
                } else {
                    System.out.println("✘ Usuario o contraseña incorrectos.");
                }
            }
        }

        if (!accesoOtorgado) {
            System.out.println("\n⛔ CUENTA BLOQUEADA: Se superó el número máximo de intentos.");
            System.out.println("   Contacte al administrador del sistema.");
        }

        scanner.close();
    }
}
