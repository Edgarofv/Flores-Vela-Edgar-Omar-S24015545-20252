import java.util.Scanner;

public class VentasSemana {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] ventas = new double[7]; 
        double totalVentas = 0; 
        double mayorVenta = 0; 
        int diaMayorVenta = 0; 

        System.out.println("Ingrese las ventas diarias de la semana:");
        for (int i = 0; i < ventas.length; i++) {
            System.out.print("Venta del dia " + (i + 1) + ": ");
            ventas[i] = sc.nextDouble();
            totalVentas += ventas[i]; 

            if (ventas[i] > mayorVenta) {
                mayorVenta = ventas[i];
                diaMayorVenta = i + 1; 
            }
        }

        System.out.println("\nResultados:");
        System.out.println("Venta total de la semana: $" + totalVentas);
        System.out.println("El dia con mayor venta fue el dia " + diaMayorVenta + " con $" + mayorVenta);

        sc.close();
    }
}