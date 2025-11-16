import java.util.Scanner;

public class CajeroAutomatico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double saldo = 5000.00; 
        boolean continuar = true;

        while (continuar) {
            System.out.println("\n--- Cajero Automatico ---");
            System.out.println("Saldo disponible: $" + saldo);
            System.out.print("Ingrese el monto a retirar: ");
            double retiro = sc.nextDouble();

            if (retiro <= saldo) {
                saldo -= retiro; 
                System.out.println("Retiro realizado con exito.");
                System.out.println("Saldo actualizado: $" + saldo);
            } else {
                System.out.println("Saldo insuficiente.");
            }

            System.out.print("¿Desea realizar otra operacion?: ");
            char respuesta = sc.next().toLowerCase().charAt(0);
            if (respuesta != 's') {
                continuar = false;
                System.out.println("Gracias por usar el cajero automatico. ¡Hasta luego!");
            }
        }

        sc.close();
    }
}