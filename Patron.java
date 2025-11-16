public class Patron {
    public static void main(String[] args) {
        for (int i = 1; i <= 6; i++) { // Controla las filas del patrón
            for (int j = 1; j <= i; j++) { // Controla los asteriscos en cada fila
                System.out.print("*"); // Imprime un asterisco
            }
            System.out.println(); // Salta a la siguiente línea después de cada fila
        }
    }
}