package co.edu.umanizales;

import co.edu.umanizales.service.EncuestaService;

public class Main {
    public static void main(String[] args) {
        EncuestaService encuestaService = new EncuestaService();
        encuestaService.realizarEncuesta();
    }
}
