package co.edu.umanizales;

import co.edu.umanizales.service.ArrayProcessor;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayProcessor processor = new ArrayProcessor(scanner);
        
        System.out.println("Bienvenido al programa que encuentra el número primo más grande en un arreglo");
        
        try {
            // Leer los números
            processor.readNumbers();
            
            // Mostrar el arreglo
            processor.printArray();
            
            // Encontrar y mostrar la posición del número primo más grande
            int primePosition = processor.findLargestPrimePosition();
            System.out.println("La posición del número primo más grande es: " + (primePosition + 1));
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
