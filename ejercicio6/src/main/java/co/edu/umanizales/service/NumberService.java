package co.edu.umanizales.service;

import java.util.Scanner;

public class NumberService {
    private int[] numbers;
    private Scanner scanner;

    public NumberService() {
        this.numbers = new int[10];
        this.scanner = new Scanner(System.in);
    }

    public void processNumbers() {
        readNumbers();
        int average = calculateAverage();
        boolean isAverageInArray = checkIfAverageIsInArray(average);
        
        System.out.println("\nEl promedio entero es: " + average);
        if (isAverageInArray) {
            System.out.println("El promedio SÍ se encuentra en el arreglo.");
        } else {
            System.out.println("El promedio NO se encuentra en el arreglo.");
        }
        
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

    private int calculateAverage() {
        int sum = 0;
        for (int num : numbers) {
            sum += num;
        }
        return sum / numbers.length;
    }

    private boolean checkIfAverageIsInArray(int average) {
        for (int num : numbers) {
            if (num == average) {
                return true;
            }
        }
        return false;
    }
}
