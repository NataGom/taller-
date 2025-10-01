package co.edu.umanizales;

import co.edu.umanizales.service.PrimeArrayService;

public class Main {
    public static void main(String[] args) {
        System.out.println("Bienvenido al programa de números primos");
        
        // Crear el servicio que manejará el arreglo de números primos
        PrimeArrayService primeService = new PrimeArrayService();
        
        // Mostrar los números primos encontrados
        primeService.printPrimes();
    }
}
