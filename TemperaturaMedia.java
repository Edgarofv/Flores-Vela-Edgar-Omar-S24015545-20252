import java.util.Scanner;

public class TemperaturaMedia {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] paises = new String[4]; 
        double[][] temperaturas = new double[4][3]; 
        double[] mediasTrimestrales = new double[4]; 

        System.out.println("Ingrese el nombre de los paises y sus temperaturas medias mensuales:");
        for (int i = 0; i < paises.length; i++) {
            System.out.print("Nombre del pais " + (i + 1) + ": ");
            paises[i] = sc.nextLine();

            System.out.println("Ingrese las temperaturas medias mensuales para " + paises[i] + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("Mes " + (j + 1) + ": ");
                temperaturas[i][j] = sc.nextDouble();
            }
            sc.nextLine(); 
        }

        double mayorMedia = Double.MIN_VALUE;
        String paisMayorMedia = "";
        for (int i = 0; i < paises.length; i++) {
            double suma = 0;
            for (int j = 0; j < 3; j++) {
                suma += temperaturas[i][j];
            }
            mediasTrimestrales[i] = suma / 3;

            if (mediasTrimestrales[i] > mayorMedia) {
                mayorMedia = mediasTrimestrales[i];
                paisMayorMedia = paises[i];
            }
        }

        System.out.println("\nTemperaturas ingresadas:");
        for (int i = 0; i < paises.length; i++) {
            System.out.print(paises[i] + ": ");
            for (int j = 0; j < 3; j++) {
                System.out.print(temperaturas[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nTemperatura media trimestral:");
        for (int i = 0; i < paises.length; i++) {
            System.out.println(paises[i] + ": " + mediasTrimestrales[i]);
        }

        System.out.println("\nEl pais con la temperatura media trimestral mas alta es: " + paisMayorMedia + " (" + mayorMedia + ")");

        sc.close();
    }
}