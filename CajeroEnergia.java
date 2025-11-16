import java.util.Scanner;

public class CajeroEnergia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double adeudo = 1000.00; 
        int opcion;

        do {
            System.out.println("\n--- Cajero Automatico - Servicio de Energia Electrica ---");
            System.out.println("1. Consulta de adeudo");
            System.out.println("2. Pago del mes");
            System.out.println("3. Pago de adeudo");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opcion: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Su adeudo actual es: $" + adeudo);
                    break;
                case 2:
                    System.out.print("Ingrese el monto a pagar: ");
                    double pagoMes = sc.nextDouble();
                    if (pagoMes <= adeudo) {
                        adeudo -= pagoMes;
                        System.out.println("Pago realizado. Su adeudo actual es: $" + adeudo);
                    } else {
                        System.out.println("El monto ingresado excede el adeudo actual.");
                    }
                    break;
                case 3:
                    System.out.println("Pagando el adeudo completo...");
                    adeudo = 0;
                    System.out.println("Su adeudo ha sido liquidado. Gracias.");
                    break;
                case 4:
                    System.out.println("Gracias por usar el cajero automatico. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opcion no valida. Por favor, seleccione una opcion entre 1 y 4.");
            }
        } while (opcion != 4);

        sc.close();
    }
}