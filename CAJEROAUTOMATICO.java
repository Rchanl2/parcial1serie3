import java.util.ArrayList;
import java.util.Scanner;

public class CAJEROAUTOMATICO {

    static Scanner scanner = new Scanner(System.in);

    // Procedimiento para mostrar el menú
    public static void mostrarMenu() {
        System.out.println("\n1. Consultar saldo");
        System.out.println("2. Depositar dinero");
        System.out.println("3. Retirar dinero");
        System.out.println("4. Salir");
        System.out.print("\nOpción: ");
    }

    // Procedimiento para consultar saldo
    public static void consultarSaldo(double saldo, ArrayList<String> historial) {
        System.out.printf("Su saldo actual es: Q%.2f\n", saldo);
        historial.add("Consulta de saldo");
    }

    // Procedimiento para depositar dinero
    public static void depositarDinero(double[] saldo, ArrayList<String> historial) {
        System.out.print("Ingrese el monto a depositar: Q");
        double monto = scanner.nextDouble();
        if (monto > 0) {
            saldo[0] += monto;
            System.out.printf("Depósito exitoso. Nuevo saldo: Q%.2f\n", saldo[0]);
            historial.add("Depósito de Q" + String.format("%.2f", monto));
        } else {
            System.out.println("Monto inválido. Intente nuevamente.");
        }
    }

    // Procedimiento para retirar dinero
    public static void retirarDinero(double[] saldo, ArrayList<String> historial) {
        System.out.print("Ingrese el monto a retirar: Q");
        double monto = scanner.nextDouble();
        if (monto > 0 && monto <= saldo[0]) {
            saldo[0] -= monto;
            System.out.printf("Retiro exitoso. Nuevo saldo: Q%.2f\n", saldo[0]);
            historial.add("Retiro de Q" + String.format("%.2f", monto));
        } else if (monto > saldo[0]) {
            System.out.println("Error: Saldo insuficiente.");
        } else {
            System.out.println("Monto inválido. Intente nuevamente.");
        }
    }

    // Procedimiento para iniciar sesión y controlar el flujo
    public static void iniciarSesion() {
        double[] saldo = {1500.00}; // saldo inicial
        ArrayList<String> historial = new ArrayList<>();
        int opcion;

        System.out.println("Bienvenido al Cajero Automático");

        do {
            mostrarMenu();
            while (!scanner.hasNextInt()) {
                System.out.print("Opción inválida. Intente nuevamente: ");
                scanner.next(); // limpiar entrada
            }
            opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    consultarSaldo(saldo[0], historial);
                    break;
                case 2:
                    depositarDinero(saldo, historial);
                    break;
                case 3:
                    retirarDinero(saldo, historial);
                    break;
                case 4:
                    System.out.println("\nGracias por usar el cajero. Historial de transacciones:");
                    for (String transaccion : historial) {
                        System.out.println("- " + transaccion);
                    }
                    break;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.");
            }
        } while (opcion != 4);
    }

    // Método principal
    public static void main(String[] args) {
        iniciarSesion();
    }
}