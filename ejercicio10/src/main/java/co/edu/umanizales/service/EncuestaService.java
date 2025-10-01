package co.edu.umanizales.service;

import co.edu.umanizales.model.Estudiante;
import java.util.Scanner;

public class EncuestaService {
    private Estudiante[] estudiantes;
    private int cantidadEstudiantes;
    private Scanner scanner;
    private static final int MAX_ESTUDIANTES = 50;

    public EncuestaService() {
        this.estudiantes = new Estudiante[MAX_ESTUDIANTES];
        this.cantidadEstudiantes = 0;
        this.scanner = new Scanner(System.in);
    }

    public void realizarEncuesta() {
        System.out.println("=== ENCUESTA UNIVERSITARIA ===");
        System.out.print("Ingrese la cantidad de estudiantes a encuestar (máximo 50): ");
        int n = leerEntero(1, MAX_ESTUDIANTES);
        
        for (int i = 0; i < n; i++) {
            System.out.println("\nEstudiante #" + (i + 1));
            registrarEstudiante();
        }
        
        mostrarResultados();
        scanner.close();
    }

    private void registrarEstudiante() {
        System.out.print("Cédula: ");
        String cedula = scanner.nextLine();
        
        System.out.print("Sexo (1 - Masculino, 2 - Femenino): ");
        int sexo = leerEntero(1, 2);
        
        System.out.print("¿Trabaja? (1 - Sí, 2 - No): ");
        int trabaja = leerEntero(1, 2);
        
        int sueldo = 0;
        if (trabaja == 1) {
            System.out.print("Sueldo: ");
            sueldo = leerEntero(0, Integer.MAX_VALUE);
        }
        
        estudiantes[cantidadEstudiantes++] = new Estudiante(cedula, sexo, trabaja, sueldo);
    }

    private int leerEntero(int min, int max) {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine());
                if (valor >= min && valor <= max) {
                    return valor;
                }
                System.out.println("Por favor ingrese un valor entre " + min + " y " + max);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número entero válido.");
            }
        }
    }

    private void mostrarResultados() {
        if (cantidadEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        int totalHombres = 0;
        int totalMujeres = 0;
        int hombresTrabajan = 0;
        int mujeresTrabajan = 0;
        int sumaSueldoHombres = 0;
        int sumaSueldoMujeres = 0;

        // Contar y sumar datos
        for (int i = 0; i < cantidadEstudiantes; i++) {
            Estudiante e = estudiantes[i];
            if (e.getSexo() == 1) { // Hombre
                totalHombres++;
                if (e.getTrabaja() == 1) {
                    hombresTrabajan++;
                    sumaSueldoHombres += e.getSueldo();
                }
            } else { // Mujer
                totalMujeres++;
                if (e.getTrabaja() == 1) {
                    mujeresTrabajan++;
                    sumaSueldoMujeres += e.getSueldo();
                }
            }
        }

        // Cálculo de porcentajes
        double porcHombres = (double) totalHombres / cantidadEstudiantes * 100;
        double porcMujeres = (double) totalMujeres / cantidadEstudiantes * 100;
        
        double porcHombresTrabajan = totalHombres > 0 ? 
            (double) hombresTrabajan / totalHombres * 100 : 0;
        double porcMujeresTrabajan = totalMujeres > 0 ? 
            (double) mujeresTrabajan / totalMujeres * 100 : 0;
            
        double sueldoPromedioHombres = hombresTrabajan > 0 ? 
            (double) sumaSueldoHombres / hombresTrabajan : 0;
        double sueldoPromedioMujeres = mujeresTrabajan > 0 ? 
            (double) sumaSueldoMujeres / mujeresTrabajan : 0;

        // Mostrar resultados
        System.out.println("\n=== RESULTADOS DE LA ENCUESTA ===");
        System.out.printf("Total de estudiantes encuestados: %d%n", cantidadEstudiantes);
        System.out.printf("\nPorcentaje de hombres: %.2f%%%n", porcHombres);
        System.out.printf("Porcentaje de mujeres: %.2f%%%n", porcMujeres);
        
        System.out.println("\nHOMBRES QUE TRABAJAN");
        System.out.println("-------------------");
        System.out.printf("Porcentaje: %.2f%%%n", porcHombresTrabajan);
        System.out.printf("Sueldo promedio: $%,.2f%n", sueldoPromedioHombres);
        
        System.out.println("\nMUJERES QUE TRABAJAN");
        System.out.println("-------------------");
        System.out.printf("Porcentaje: %.2f%%%n", porcMujeresTrabajan);
        System.out.printf("Sueldo promedio: $%,.2f%n", sueldoPromedioMujeres);
    }
}
