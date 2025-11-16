import java.util.Scanner;

public class Nombres {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[10]; 

        System.out.println("Ingrese los nombres de 10 personas:");

        int i = 0;
        while (i < nombres.length) { 
            System.out.print("Nombre " + (i + 1) + ": ");
            nombres[i] = sc.nextLine();
            i++;
        }

        System.out.println("\nLos nombres ingresados son:");
        i = 0;
        while (i < nombres.length) { 
            System.out.println(nombres[i]);
            i++;
        }

        sc.close();
    }
}