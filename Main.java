import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int cantidad = 500;
        int minimo = 10;
        int maximo = 1000;

        long suma = 0;

        for (int i = 0; i < cantidad; i++) {
            int numero = random.nextInt(maximo - minimo + 1) + minimo;
            suma += numero;
        }

        double promedio = (double) suma / cantidad;

        System.out.println("Cantidad de números generados: " + cantidad);
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}