package co.edu.umanizales.service;

import java.util.Scanner;

public class ArrayProcessor {
    private static final int SIZE = 10;
    private final int[] numbers;
    private final Scanner scanner;

    public ArrayProcessor(Scanner scanner) {
        this.numbers = new int[SIZE];
        this.scanner = scanner;
    }

    public void readNumbers() {
        System.out.println("Ingrese 10 números enteros (presione Enter después de cada número):");
        for (int i = 0; i < SIZE; i++) {
            boolean validInput = false;
            while (!validInput) {
                try {
                    System.out.print("Número " + (i + 1) + ": ");
                    if (scanner.hasNextLine()) {
                        String input = scanner.nextLine().trim();
                        if (input.isEmpty()) {
                            System.out.println("Error: No se ingresó ningún número. Intente de nuevo.");
                            continue;
                        }
                        numbers[i] = Integer.parseInt(input);
                        validInput = true;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Error: Por favor ingrese un número entero válido.");
                    if (scanner.hasNextLine()) {
                        scanner.nextLine(); // Clear the invalid input
                    }
                } catch (Exception e) {
                    System.out.println("Error inesperado: " + e.getMessage());
                    return;
                }
            }
        }
    }
    
    public void printArray() {
        System.out.print("Arreglo: [");
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i]);
            if (i < numbers.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    public int findMaxPosition() {
        if (numbers.length == 0) {
            return -1;
        }

        int max = numbers[0];
        int position = 0;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > max) {
                max = numbers[i];
                position = i;
            }
        }
        
        return position;
    }
}
