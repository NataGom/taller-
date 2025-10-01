package co.edu.umanizales.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class NumberProcessor {
    private int[] numbers;
    private Scanner scanner;

    public NumberProcessor() {
        this.numbers = new int[10];
        this.scanner = new Scanner(System.in);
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

    public List<Integer> findPositionsEndingWithFour() {
        List<Integer> positions = new ArrayList<>();
        for (int i = 0; i < numbers.length; i++) {
            if (Math.abs(numbers[i] % 10) == 4) { // Usamos valor absoluto para manejar números negativos
                positions.add(i);
            }
        }
        return positions;
    }

    public void printResults() {
        List<Integer> positions = findPositionsEndingWithFour();
        
        if (positions.isEmpty()) {
            System.out.println("No se encontraron números terminados en 4.");
        } else {
            System.out.println("\nLos números terminados en 4 se encuentran en las posiciones:");
            for (int pos : positions) {
                System.out.println("Posición " + (pos + 1) + ": " + numbers[pos]);
            }
        }
    }

    public void close() {
        scanner.close();
    }
}
