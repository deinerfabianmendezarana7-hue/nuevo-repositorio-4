public class GestorCalificaciones {

    private double[] calificaciones;
    private int totalEstudiantes;

    public GestorCalificaciones(int capacidad) {
        this.calificaciones = new double[capacidad];
        this.totalEstudiantes = 0;
    }

    public boolean agregar(double nota) {
        if (totalEstudiantes >= calificaciones.length) {
            System.out.println("No hay más espacio en el array.");
            return false;
        }
        calificaciones[totalEstudiantes] = nota;
        totalEstudiantes++;
        return true;
    }

    public double obtener(int indice) {
        if (indice < 0 || indice >= totalEstudiantes)
            throw new IndexOutOfBoundsException("Índice inválido");
        return calificaciones[indice];
    }

    public double promedio() {
        if (totalEstudiantes == 0) return 0;
        double suma = 0;
        for (int i = 0; i < totalEstudiantes; i++)
            suma += calificaciones[i];
        return suma / totalEstudiantes;
    }

    public double mayor() {
        if (totalEstudiantes == 0) return 0;
        double max = calificaciones[0];
        for (int i = 1; i < totalEstudiantes; i++)
            if (calificaciones[i] > max) max = calificaciones[i];
        return max;
    }

    // ✅ menor
    public double menor() {
        if (totalEstudiantes == 0) return 0;
        double min = calificaciones[0];
        for (int i = 1; i < totalEstudiantes; i++)
            if (calificaciones[i] < min) min = calificaciones[i];
        return min;
    }

    // ✅ buscarNota
    public int buscarNota(double nota) {
        for (int i = 0; i < totalEstudiantes; i++) {
            if (calificaciones[i] == nota)
                return i;
        }
        return -1;
    }

    // ✅ ordenarBurbuja
    public void ordenarBurbuja() {
        for (int i = 0; i < totalEstudiantes - 1; i++) {
            for (int j = 0; j < totalEstudiantes - 1 - i; j++) {
                if (calificaciones[j] > calificaciones[j + 1]) {
                    double temp = calificaciones[j];
                    calificaciones[j] = calificaciones[j + 1];
                    calificaciones[j + 1] = temp;
                }
            }
        }
    }

    // ✅ contarAprobados
    public int contarAprobados(double minAprobatoria) {
        int contador = 0;
        for (int i = 0; i < totalEstudiantes; i++) {
            if (calificaciones[i] >= minAprobatoria)
                contador++;
        }
        return contador;
    }

    // ✅ mostrar
    public void mostrar() {
        for (int i = 0; i < totalEstudiantes; i++) {
            System.out.print(calificaciones[i] + " ");
        }
        System.out.println();
    }

    // ✅ RETO (STATIC)
    public static double[] unirSinDuplicados(double[] a, double[] b) {
        double[] temp = new double[a.length + b.length];
        int k = 0;

        for (int i = 0; i < a.length; i++) {
            boolean existe = false;
            for (int j = 0; j < k; j++) {
                if (temp[j] == a[i]) {
                    existe = true;
                    break;
                }
            }
            if (!existe) temp[k++] = a[i];
        }

        for (int i = 0; i < b.length; i++) {
            boolean existe = false;
            for (int j = 0; j < k; j++) {
                if (temp[j] == b[i]) {
                    existe = true;
                    break;
                }
            }
            if (!existe) temp[k++] = b[i];
        }

        double[] resultado = new double[k];
        for (int i = 0; i < k; i++) {
            resultado[i] = temp[i];
        }

        return resultado;
    }
}