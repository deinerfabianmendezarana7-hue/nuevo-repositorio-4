public class Main {
    public static void main(String[] args) {

        GestorCalificaciones g = new GestorCalificaciones(10);

        double[] notas = {3.5, 4.2, 2.8, 5.0, 3.0, 4.8, 2.5, 3.7, 4.0, 3.3};

        for (double nota : notas) {
            g.agregar(nota);
        }

        System.out.println("Calificaciones:");
        g.mostrar();

        System.out.println("Promedio: " + g.promedio());
        System.out.println("Mayor: " + g.mayor());
        System.out.println("Menor: " + g.menor());

        System.out.println("Aprobados (>= 3.0): " + g.contarAprobados(3.0));

        // Ordenar
        g.ordenarBurbuja();
        System.out.println("Ordenadas:");
        g.mostrar();

        // Buscar
        System.out.println("Índice de 4.2: " + g.buscarNota(4.2));

        // RETO
        double[] grupo1 = {3.5, 4.0, 2.5};
        double[] grupo2 = {4.0, 5.0, 3.5};

        double[] union = GestorCalificaciones.unirSinDuplicados(grupo1, grupo2);

        System.out.println("Unión sin duplicados:");
        for (double n : union) {
            System.out.print(n + " ");
            }    }
}