import java.util.Scanner;

public class SueldosEmpleados {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] empleados = new String[4]; 
        double[][] sueldos = new double[4][3]; 
        double[] acumulados = new double[4]; 
        double totalSueldos = 0; 
        String empleadoMayorIngreso = ""; 
        double mayorIngreso = 0; 

        System.out.println("Ingrese la informacion de los empleados:");
        for (int i = 0; i < empleados.length; i++) {
            System.out.print("Nombre del empleado " + (i + 1) + ": ");
            empleados[i] = sc.nextLine();

            System.out.println("Ingrese los sueldos de los ultimos 3 meses:");
            for (int j = 0; j < 3; j++) {
                System.out.print("Mes " + (j + 1) + ": ");
                sueldos[i][j] = sc.nextDouble();
                acumulados[i] += sueldos[i][j]; 
                totalSueldos += sueldos[i][j]; 
            }
            sc.nextLine(); 
        }

        for (int i = 0; i < acumulados.length; i++) {
            if (acumulados[i] > mayorIngreso) {
                mayorIngreso = acumulados[i];
                empleadoMayorIngreso = empleados[i];
            }
        }

        System.out.println("\nResultados:");
        System.out.println("Total pagado en sueldos: $" + totalSueldos);
        System.out.println("Empleado con mayor ingreso acumulado: " + empleadoMayorIngreso + " ($" + mayorIngreso + ")");
        System.out.println("\nIngresos acumulados por empleado:");
        for (int i = 0; i < empleados.length; i++) {
            System.out.println(empleados[i] + ": $" + acumulados[i]);
        }

        sc.close();
    }
}