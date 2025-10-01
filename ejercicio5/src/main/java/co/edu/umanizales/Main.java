package co.edu.umanizales;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int[] numbers = new int[10];
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Por favor ingrese 10 números enteros (uno por línea):");
        
        // Leer los 10 números
        for (int i = 0; i < 10; i++) {
            while (true) {
                try {
                    System.out.print("Número " + (i + 1) + ": ");
                    numbers[i] = Integer.parseInt(scanner.nextLine());
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Por favor ingrese un número entero válido.");
                }
            }
        }
        
        // Encontrar el número mayor
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        
        // Contar cuántas veces aparece el mayor
        int count = 0;
        for (int num : numbers) {
            if (num == max) {
                count++;
            }
        }
        
        // Mostrar resultados
        System.out.println("\nEl número mayor es: " + max);
        System.out.println("Se repite " + count + " vez/veces en el arreglo.");
        
        scanner.close();
    }
}
