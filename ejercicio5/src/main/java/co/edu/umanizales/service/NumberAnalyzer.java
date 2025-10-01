package co.edu.umanizales.service;

import java.util.Scanner;

public class NumberAnalyzer {
    private int[] numbers;
    private Scanner scanner;

    public NumberAnalyzer() {
        this.numbers = new int[10];
        this.scanner = new Scanner(System.in);
        // Usar un único Scanner para System.in
        if (System.console() == null) {
            System.out.println("Advertencia: La consola podría no estar disponible en este entorno.");
        }
    }

    public void readNumbers() {
        System.out.println("Por favor ingrese 10 números enteros (uno por línea):");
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
    }

    public int findMaxNumber() {
        if (numbers.length == 0) return Integer.MIN_VALUE;
        
        int max = numbers[0];
        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
            }
        }
        return max;
    }

    public int countOccurrences(int number) {
        int count = 0;
        for (int num : numbers) {
            if (num == number) {
                count++;
            }
        }
        return count;
    }

    public void printResults() {
        int max = findMaxNumber();
        int count = countOccurrences(max);
        
        System.out.println("\nEl número mayor es: " + max);
        System.out.println("Se repite " + count + " vez/veces en el arreglo.");
    }

    public void close() {
        scanner.close();
    }
}
