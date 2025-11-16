import java.util.Scanner;

public class BuscarNumero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] numeros = new int[8]; 

        System.out.println("Ingrese 8 numeros:");
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            numeros[i] = sc.nextInt();
        }

        System.out.print("\nIngrese el numero que desea buscar: ");
        int numeroBuscado = sc.nextInt();

        boolean encontrado = false;
        for (int i = 0; i < numeros.length; i++) {
            if (numeros[i] == numeroBuscado) {
                encontrado = true;
                break;
            }
        }

        if (encontrado) {
            System.out.println("El numero " + numeroBuscado + " existe en el arreglo.");
        } else {
            System.out.println("El numero " + numeroBuscado + " no existe en el arreglo.");
        }

        sc.close();
    }
}