import java.util.Scanner;

public class Calificaciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int aprobados = 0, reprobados = 0;
        double sumaCalificaciones = 0;

        System.out.println("Ingrese las calificaciones de 5 alumnos:");

        for (int i = 1; i <= 5; i++) {
            System.out.print("Calificacion del alumno " + i + ": ");
            double calificacion = sc.nextDouble();

            sumaCalificaciones += calificacion; 

            if (calificacion >= 6) {
                aprobados++; 
            } else {
                reprobados++; 
            }
        }

        double promedio = sumaCalificaciones / 5; 

        System.out.println("\nResultados:");
        System.out.println("Total de aprobados: " + aprobados);
        System.out.println("Total de reprobados: " + reprobados);
        System.out.println("Calificacion promedio del grupo: " + promedio);

        sc.close();
    }
}