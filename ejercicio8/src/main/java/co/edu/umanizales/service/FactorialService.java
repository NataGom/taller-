package co.edu.umanizales.service;

import java.math.BigInteger;
import java.util.Scanner;

public class FactorialService {
    private int[] numbers;
    private BigInteger[] factorials;
    private Scanner scanner;

    public FactorialService() {
        this.numbers = new int[10];
        this.factorials = new BigInteger[10];
        this.scanner = new Scanner(System.in);
    }

    public void processNumbers() {
        readNumbers();
        calculateFactorials();
        displayResults();
        scanner.close();
    }

    private void readNumbers() {
        System.out.println("Por favor ingrese 10 números enteros no negativos (uno por línea):");
        for (int i = 0; i < 10; i++) {
            while (true) {
                try {
                    System.out.print("Número " + (i + 1) + ": ");
                    int num = Integer.parseInt(scanner.nextLine());
                    if (num < 0) {
                        System.out.println("Por favor ingrese un número no negativo.");
                        continue;
                    }
                    numbers[i] = num;
                    break;
                } catch (NumberFormatException e) {
                    System.out.println("Por favor ingrese un número entero válido.");
                }
            }
        }
    }

    private void calculateFactorials() {
        for (int i = 0; i < numbers.length; i++) {
            factorials[i] = calculateFactorial(numbers[i]);
        }
    }

    private BigInteger calculateFactorial(int n) {
        if (n == 0 || n == 1) {
            return BigInteger.ONE;
        }
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= n; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    private void displayResults() {
        System.out.println("\nResultados:");
        System.out.println("-------------------");
        System.out.printf("%-10s | %-20s%n", "Número", "Factorial");
        System.out.println("-------------------");
        
        for (int i = 0; i < numbers.length; i++) {
            System.out.printf("%-10d | %-20s%n", numbers[i], factorials[i]);
        }
        
        System.out.println("-------------------");
    }
}
