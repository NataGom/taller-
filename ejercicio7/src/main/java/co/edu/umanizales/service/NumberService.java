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
        int position = findPositionWithMaxDigitSum();
        
        System.out.println("\nEl número con la mayor suma de dígitos es: " + numbers[position]);
        System.out.println("Se encuentra en la posición: " + (position + 1));
        System.out.println("Suma de sus dígitos: " + sumOfDigits(numbers[position]));
        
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

    private int sumOfDigits(int number) {
        int sum = 0;
        int num = Math.abs(number); // Para manejar números negativos
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    private int findPositionWithMaxDigitSum() {
        int maxSum = -1;
        int position = 0;
        
        for (int i = 0; i < numbers.length; i++) {
            int currentSum = sumOfDigits(numbers[i]);
            if (currentSum > maxSum) {
                maxSum = currentSum;
                position = i;
            }
        }
        
        return position;
    }
}
