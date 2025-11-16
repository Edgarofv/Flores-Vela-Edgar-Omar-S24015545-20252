import java.util.Scanner;

public class Academia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[][] alumnos = new int[3][4];

        System.out.println("Ingrese los datos de los 12 estudiantes:");
        for (int i = 0; i < 12; i++) {
            System.out.println("\nEstudiante " + (i + 1) + ":");
            System.out.print("Ingrese el nivel (0 = Basico, 1 = Medio, 2 = Perfeccionamiento): ");
            int nivel = sc.nextInt();

            System.out.print("Ingrese el idioma (0 = Ingles, 1 = Frances, 2 = Aleman, 3 = Ruso): ");
            int idioma = sc.nextInt();

            if (nivel >= 0 && nivel < 3 && idioma >= 0 && idioma < 4) {
                alumnos[nivel][idioma]++;
            } else {
                System.out.println("Nivel o idioma invalido. Intente nuevamente.");
                i--; 
            }
        }

        System.out.println("\nMatriz de alumnos por nivel e idioma:");
        System.out.println("Idiomas: 0 = Ingles, 1 = Frances, 2 = Aleman, 3 = Ruso");
        for (int nivel = 0; nivel < 3; nivel++) {
            System.out.print("Nivel " + nivel + ": ");
            for (int idioma = 0; idioma < 4; idioma++) {
                System.out.print(alumnos[nivel][idioma] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}