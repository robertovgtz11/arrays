import java.util.Scanner;

public class MayorMenor8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int[] numeros = new int[8];

        // Leer los 8 numeros y guardarlos en el arreglo.
        for (int i = 0; i < numeros.length; i++) {
            System.out.print("Ingresa el numero " + (i + 1) + ": ");
            numeros[i] = teclado.nextInt();
        }

        // Tomar el primer elemento como valor inicial de mayor y menor.
        int mayor = numeros[0];
        int menor = numeros[0];

        // Comparar los demas elementos del arreglo.
        for (int i = 1; i < numeros.length; i++) {
            if (numeros[i] > mayor) {
                mayor = numeros[i];
            }
            if (numeros[i] < menor) {
                menor = numeros[i];
            }
        }

        System.out.println("\nEl numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);
        teclado.close();
    }
}
