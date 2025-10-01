package co.edu.umanizales.service;

import java.util.Scanner;

public class NumberRangeService {
    private int[] numbers;
    private Scanner scanner;

    public NumberRangeService() {
        this.numbers = new int[10];
        this.scanner = new Scanner(System.in);
    }

    public void processNumbers() {
        readNumbers();
        displayRanges();
        scanner.close();
    }

    private void readNumbers() {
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

    private void displayRanges() {
        System.out.println("\nRangos de números:");
        System.out.println("===================");
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.println("\nNúmero " + (i + 1) + ": " + numbers[i]);
            System.out.print("Rango: ");
            
            if (numbers[i] > 1) {
                // Para números positivos mayores que 1
                for (int j = 1; j <= numbers[i]; j++) {
                    System.out.print(j);
                    if (j < numbers[i]) System.out.print(", ");
                }
            } else if (numbers[i] < 1) {
                // Para números negativos
                for (int j = 1; j >= numbers[i]; j--) {
                    System.out.print(j);
                    if (j > numbers[i]) System.out.print(", ");
                }
            } else {
                // Para el número 1
                System.out.print("1");
            }
            
            System.out.println();
        }
    }
}
