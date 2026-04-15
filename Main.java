import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();

        int cantidad = 500;
        int suma = 0;

        for (int i = 1; i <= cantidad; i++) {
            int numero = random.nextInt(991) + 10; // números entre 10 y 1000
            suma += numero;
        }

        double promedio = (double) suma / cantidad;

        System.out.println("Cantidad de números generados: " + cantidad);
        System.out.println("Suma total: " + suma);
        System.out.println("Promedio: " + promedio);
    }
}
