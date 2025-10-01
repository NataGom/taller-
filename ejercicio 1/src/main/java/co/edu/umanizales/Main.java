package co.edu.umanizales;

import co.edu.umanizales.service.ArrayProcessor;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            ArrayProcessor processor = new ArrayProcessor(scanner);
            
            System.out.println("Bienvenido al programa que encuentra el número mayor en un arreglo");
            System.out.println("Por favor, ingrese 10 números enteros cuando se le solicite.");
            
            // Leer los números
            processor.readNumbers();
            
            // Mostrar el arreglo
            processor.printArray();
            
            // Encontrar y mostrar la posición del número mayor
            int maxPosition = processor.findMaxPosition();
            System.out.println("La posición del número más grande es: " + (maxPosition + 1));
            
        } catch (Exception e) {
            System.out.println("Ocurrió un error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
        
        System.out.println("¡Gracias por usar el programa!");
    }
}
