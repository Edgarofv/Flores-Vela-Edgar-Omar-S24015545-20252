import java.util.Scanner;

public class CalificacionesEstudiantes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] calificaciones = new double[6]; 
        double suma = 0; 

        System.out.println("Ingrese las calificaciones de 6 estudiantes:");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.print("Calificacion del estudiante " + (i + 1) + ": ");
            calificaciones[i] = sc.nextDouble();
            suma += calificaciones[i]; 
        }

        double promedio = suma / calificaciones.length;

        System.out.println("\nCalificaciones ingresadas:");
        for (int i = 0; i < calificaciones.length; i++) {
            System.out.println("Estudiante " + (i + 1) + ": " + calificaciones[i]);
        }
        System.out.println("\nPromedio general del grupo: " + promedio);

        sc.close();
    }
}