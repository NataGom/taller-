package co.edu.umanizales.service;

import java.util.Scanner;

public class ArrayProcessor {
    private static final int SIZE = 10;
    private final int[] numbers;
    private final Scanner scanner;
    private final PrimeNumberService primeService;

    public ArrayProcessor(Scanner scanner) {
        this.numbers = new int[SIZE];
        this.scanner = scanner;
        this.primeService = new PrimeNumberService();
    }

    public void readNumbers() {
        System.out.println("Ingrese 10 números enteros:");
        for (int i = 0; i < SIZE; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            numbers[i] = scanner.nextInt();
        }
    }

    public int findLargestPrimePosition() {
        int maxPrime = Integer.MIN_VALUE;
        int position = -1;
        boolean foundPrime = false;

        for (int i = 0; i < numbers.length; i++) {
            if (primeService.isPrime(numbers[i])) {
                foundPrime = true;
                if (numbers[i] > maxPrime) {
                    maxPrime = numbers[i];
                    position = i;
                }
            }
        }

        if (!foundPrime) {
            throw new RuntimeException("No se encontraron números primos en el arreglo");
        }

        return position;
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
}
