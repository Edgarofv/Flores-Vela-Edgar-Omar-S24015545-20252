import java.util.Scanner;

public class Atletismo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] atletas = new String[5][4]; 
        double[] tiempos = new double[5]; 
        double mejorTiempo = Double.MAX_VALUE; 
        int indiceMejorTiempo = -1; 

        System.out.println("Ingrese la informacion de los atletas:");
        for (int i = 0; i < atletas.length; i++) {
            System.out.println("\nAtleta " + (i + 1) + ":");
            System.out.print("Nombre: ");
            atletas[i][0] = sc.nextLine();

            System.out.print("Apellido: ");
            atletas[i][1] = sc.nextLine();

            System.out.print("Especialidad (100 m, 200 m, etc.): ");
            atletas[i][2] = sc.nextLine();

            System.out.print("Tiempo registrado (segundos): ");
            tiempos[i] = sc.nextDouble();
            sc.nextLine(); 

            if (tiempos[i] < mejorTiempo) {
                mejorTiempo = tiempos[i];
                indiceMejorTiempo = i;
            }
        }

        System.out.println("\nTabla de atletas:");
        System.out.println("Nombre\t\tApellido\tEspecialidad\tTiempo (s)");
        for (int i = 0; i < atletas.length; i++) {
            System.out.print(atletas[i][0] + "\t\t" + atletas[i][1] + "\t\t" + atletas[i][2] + "\t\t" + tiempos[i]);
            if (i == indiceMejorTiempo) {
                System.out.print(" <-- Mejor tiempo");
            }
            System.out.println();
        }

        System.out.println("\nEl atleta con el mejor tiempo es: " + atletas[indiceMejorTiempo][0] + " " + atletas[indiceMejorTiempo][1] +
                " con un tiempo de " + mejorTiempo + " segundos.");

        sc.close();
    }
}