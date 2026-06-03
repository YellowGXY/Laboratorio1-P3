import java.util.Random;

public final class GeneradorDatos {
    private static final Random RANDOM = new Random(20260602L);

    private GeneradorDatos() {
    }

    public static int[] generarArregloAleatorio(int n) {
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            arreglo[i] = RANDOM.nextInt();
        }
        return arreglo;
    }

    public static int[] generarArregloOrdenado(int n) {
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            arreglo[i] = i;
        }
        return arreglo;
    }

    public static int[] generarArregloInverso(int n) {
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            arreglo[i] = n - i;
        }
        return arreglo;
    }
}