public class NumerosPares {
    public static void main(String[] args) {
        int numero = 1; 

        System.out.println("Numeros pares entre 1 y 20:");

        while (numero <= 20) { 
            if (numero % 2 == 0) { 
                System.out.println(numero); 
            }
            numero++; 
        }
    }
}