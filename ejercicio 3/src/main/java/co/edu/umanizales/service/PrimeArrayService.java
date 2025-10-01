package co.edu.umanizales.service;

public class PrimeArrayService {
    private static final int ARRAY_SIZE = 10;
    private final PrimeNumberService primeService;
    private final int[] primeNumbers;

    public PrimeArrayService() {
        this.primeService = new PrimeNumberService();
        this.primeNumbers = new int[ARRAY_SIZE];
        fillWithPrimes();
    }

    private void fillWithPrimes() {
        int count = 0;
        int number = 100; // Start checking from 100

        while (count < ARRAY_SIZE && number <= 300) {
            if (primeService.isPrime(number)) {
                primeNumbers[count] = number;
                count++;
            }
            number++;
        }
    }

    public int[] getPrimeNumbers() {
        return primeNumbers.clone();
    }

    public void printPrimes() {
        System.out.println("Los 10 números primos entre 100 y 300 son:");
        for (int i = 0; i < primeNumbers.length; i++) {
            System.out.println((i + 1) + ". " + primeNumbers[i]);
        }
    }
}
