import java.util.Scanner;
import java.util.Arrays;

public class InvertirArreglo6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[6];

        // Leer los 6 numeros y almacenarlos en el arreglo.
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        System.out.println("\nArreglo original: " + Arrays.toString(numeros));

        // Intercambiar los extremos hasta llegar al centro del arreglo.
        for (int i = 0; i < numeros.length / 2; i++) {
            int auxiliar = numeros[i];
            numeros[i] = numeros[numeros.length - 1 - i];
            numeros[numeros.length - 1 - i] = auxiliar;
        }

        System.out.println("Arreglo invertido: " + Arrays.toString(numeros));
        teclado.close();
    }
}
