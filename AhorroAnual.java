public class AhorroAnual {
    public static void main(String[] args) {
        double ahorro = 0;
        for (int mes = 1; mes <= 12; mes++) {
            ahorro = (ahorro + 500) * 1.09;  //En esta parte tengo duda a la hora de sacar el 9% de interes de ganancia
            System.out.printf("Mes %d: %.2f\n", mes, ahorro);
        }
        System.out.printf("Total ahorrado al final del año: %.2f\n", ahorro);
    }
}
