public class serie3estudiantesUMG {
    // Función para calcular el promedio
        public static double calcularPromedio(double[] notas) {
            double suma = 0;
            for (double nota : notas) {
                suma += nota;
            }
            return Math.round((suma / notas.length) * 100.0) / 100.0;
        }

        // Función para obtener la calificación literal
        public static char obtenerLiteral(double promedio) {
            if (promedio >= 90) return 'A';
            else if (promedio >= 80) return 'B';
            else if (promedio >= 70) return 'C';
            else if (promedio >= 60) return 'D';
            else return 'F';
        }

        // Función para verificar si está aprobado
        public static boolean estaAprobado(char literal) {
            return literal == 'A' || literal == 'B' || literal == 'C';
        }

        // Procedimiento para mostrar el resultado de un estudiante
        public static void mostrarResultado(String nombre, double[] notas) {
            double promedio = calcularPromedio(notas);
            char literal = obtenerLiteral(promedio);
            boolean aprobado = estaAprobado(literal);

            System.out.println("Estudiante: " + nombre);
            System.out.print("Notas: [");
            for (int i = 0; i < notas.length; i++) {
                System.out.print(notas[i]);
                if (i < notas.length - 1) System.out.print(", ");
            }
            System.out.println("]");
            System.out.println("Promedio: " + promedio);
            System.out.println("Literal: " + literal);
            System.out.println("Resultado: " + (aprobado ? "Aprobado ✅" : "Reprobado ❌"));
            System.out.println("----------------------------------");
        }

        // Método principal para evaluar múltiples estudiantes
        public static void main(String[] args) {
            String[] nombres = {
                    "Ana Castillo",
                    "Luis Pérez",
                    "María Gómez"
            };

            double[][] notasEstudiantes = {
                    {95.5, 87.0, 90.0},     // Ana
                    {72.0, 68.5, 70.0},     // Luis
                    {55.0, 60.0, 58.5}      // María
            };

            for (int i = 0; i < nombres.length; i++) {
                mostrarResultado(nombres[i], notasEstudiantes[i]);
            }
        }
    }