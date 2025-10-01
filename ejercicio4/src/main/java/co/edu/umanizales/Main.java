package co.edu.umanizales;

import co.edu.umanizales.service.NumberProcessor;

public class Main {
    public static void main(String[] args) {
        NumberProcessor processor = new NumberProcessor();
        
        try {
            // Leer los números
            processor.readNumbers();
            
            // Mostrar resultados
            processor.printResults();
        } finally {
            // Cerrar recursos
            processor.close();
        }
    }
}
