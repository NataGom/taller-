public class EjemploCompleto {
    // Clase Estudiante anidada
    static class Estudiante {
        private String cedula;
        private int sexo; // 1 - Masculino, 2 - Femenino
        private int trabaja; // 1 - Sí, 2 - No
        private int sueldo;

        public Estudiante(String cedula, int sexo, int trabaja, int sueldo) {
            this.cedula = cedula;
            this.sexo = sexo;
            this.trabaja = trabaja;
            this.sueldo = sueldo;
        }

        public int getSexo() { return sexo; }
        public int getTrabaja() { return trabaja; }
        public int getSueldo() { return sueldo; }
    }

    public static void main(String[] args) {
        // Crear un arreglo con 5 estudiantes de ejemplo
        Estudiante[] estudiantes = {
            new Estudiante("123456789", 1, 1, 1_500_000),  // Hombre que trabaja
            new Estudiante("987654321", 2, 1, 1_300_000),  // Mujer que trabaja
            new Estudiante("456789123", 1, 2, 0),          // Hombre que no trabaja
            new Estudiante("321654987", 2, 2, 0),          // Mujer que no trabaja
            new Estudiante("789123456", 1, 1, 1_800_000)   // Hombre que trabaja
        };
        
        // Mostrar los datos de ejemplo
        System.out.println("=== DATOS DE EJEMPLO ===");
        System.out.println("1. Cédula: 123456789, Sexo: 1 (Hombre), Trabaja: 1 (Sí), Sueldo: 1,500,000");
        System.out.println("2. Cédula: 987654321, Sexo: 2 (Mujer),  Trabaja: 1 (Sí), Sueldo: 1,300,000");
        System.out.println("3. Cédula: 456789123, Sexo: 1 (Hombre), Trabaja: 2 (No),  Sueldo: 0");
        System.out.println("4. Cédula: 321654987, Sexo: 2 (Mujer),  Trabaja: 2 (No),  Sueldo: 0");
        System.out.println("5. Cédula: 789123456, Sexo: 1 (Hombre), Trabaja: 1 (Sí), Sueldo: 1,800,000");
        
        // Procesar los datos
        int totalEstudiantes = estudiantes.length;
        int totalHombres = 0;
        int totalMujeres = 0;
        int hombresTrabajan = 0;
        int mujeresTrabajan = 0;
        int sumaSueldoHombres = 0;
        int sumaSueldoMujeres = 0;

        // Contar y sumar datos
        for (Estudiante e : estudiantes) {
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
        double porcHombres = (double) totalHombres / totalEstudiantes * 100;
        double porcMujeres = (double) totalMujeres / totalEstudiantes * 100;
        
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
        System.out.printf("Total de estudiantes encuestados: %d%n", totalEstudiantes);
        System.out.printf("\nPorcentaje de hombres: %.2f%%%n", porcHombres);
        System.out.printf("Porcentaje de mujeres: %.2f%%%n", porcMujeres);
        
        System.out.println("\nHOMBRES QUE TRABAJAN");
        System.out.println("-------------------");
        System.out.printf("Cantidad: %d de %d hombres%n", hombresTrabajan, totalHombres);
        System.out.printf("Porcentaje: %.2f%%%n", porcHombresTrabajan);
        System.out.printf("Sueldo promedio: $%,.2f%n", sueldoPromedioHombres);
        
        System.out.println("\nMUJERES QUE TRABAJAN");
        System.out.println("-------------------");
        System.out.printf("Cantidad: %d de %d mujeres%n", mujeresTrabajan, totalMujeres);
        System.out.printf("Porcentaje: %.2f%%%n", porcMujeresTrabajan);
        System.out.printf("Sueldo promedio: $%,.2f%n", sueldoPromedioMujeres);
    }
}
