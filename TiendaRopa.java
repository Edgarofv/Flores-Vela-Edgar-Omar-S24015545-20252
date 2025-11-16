import java.util.Scanner;

public class TiendaRopa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[][] articulos = new String[3][3];

        System.out.println("Ingrese la informacion de los articulos:");

        for (int i = 0; i < articulos.length; i++) {
            System.out.println("\nArticulo " + (i + 1) + ":");
            System.out.print("Nombre del articulo (Camisa, Zapato, Pantalon): ");
            articulos[i][0] = sc.nextLine(); 

            System.out.print("Talla: ");
            articulos[i][1] = sc.nextLine(); 

            System.out.print("Color: ");
            articulos[i][2] = sc.nextLine(); 
        }

        System.out.println("\nTabla de artículos:");
        System.out.println("Nombre\t\tTalla\t\tColor");
        for (int i = 0; i < articulos.length; i++) {
            for (int j = 0; j < articulos[i].length; j++) {
                System.out.print(articulos[i][j] + "\t\t");
            }
            System.out.println();
        }

        sc.close();
    }
}