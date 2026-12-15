import java.util.Scanner;

public class SumaElementos5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[5];
        int suma = 0;

        // Leer los 5 numeros y almacenarlos en el arreglo.
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
            suma += numeros[i];
        }

        System.out.println("\nLa suma total de los elementos es: " + suma);
        teclado.close();
    }
}
