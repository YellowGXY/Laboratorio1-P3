import java.util.Locale;

public class medirTiempoPromedio {

    private static final int REPETICIONES = 10;
    private static final int[] TAMANOS = {10_000, 100_000, 1_000_000};

    @FunctionalInterface
    private interface Ordenamiento {
        int ordenar(int[] arreglo);
    }

    private static final class ResultadoMedicion {
        private final long tiempoPromedioNs;
        private final int alturaMaxima;

        private ResultadoMedicion(long tiempoPromedioNs, int alturaMaxima) {
            this.tiempoPromedioNs = tiempoPromedioNs;
            this.alturaMaxima = alturaMaxima;
        }
    }

    private static final class ResultadoFila {
        private final String nombre;
        private final String[] tiempos;
        private final String[] alturas;

        private ResultadoFila(String nombre) {
            this.nombre = nombre;
            this.tiempos = new String[TAMANOS.length];
            this.alturas = new String[TAMANOS.length];

            for (int i = 0; i < TAMANOS.length; i++) {
                this.tiempos[i] = "N/A";
                this.alturas[i] = "N/A";
            }
        }
    }

    public static void main(String[] args) {
        Locale.setDefault(Locale.US);

        ResultadoFila bubbleSortAleatorio = new ResultadoFila("Bubble Sort (Aleatorio)");
        ResultadoFila mergeSortAleatorio = new ResultadoFila("Merge Sort (Aleatorio)");
        ResultadoFila quickSortAleatorio = new ResultadoFila("Quick Sort (Aleatorio)");
        ResultadoFila quickSortOrdenado = new ResultadoFila("Quick Sort (Ordenado)");

        for (int n : TAMANOS) {
            int indiceTamano = indiceTamano(n);
            int[] arregloAleatorio = GeneradorDatos.generarArregloAleatorio(n);
            int[] arregloOrdenado = GeneradorDatos.generarArregloOrdenado(n);

            ResultadoMedicion bubbleSortResultado = medirBubbleSortPromedioOmitiendoMillon(arregloAleatorio, n, "Aleatorio");
            bubbleSortAleatorio.tiempos[indiceTamano] = formatearTiempo(bubbleSortResultado.tiempoPromedioNs);
            mergeSortAleatorio.tiempos[indiceTamano] = formatearTiempo(medirMetrica(arregloAleatorio, n, "MergeSort", "Aleatorio", arr -> {
                MergeSort.mergeSort(arr);
                return 0;
            }).tiempoPromedioNs);
            int alturaMerge = (int) Math.ceil(Math.log(n) / Math.log(2));
            mergeSortAleatorio.alturas[indiceTamano] = String.valueOf(alturaMerge);

            ResultadoMedicion quickAleatorio = medirMetrica(arregloAleatorio, n, "QuickSort", "Aleatorio", arr -> QuickSort.quickSort(arr, 0, arr.length - 1, 1));
            quickSortAleatorio.tiempos[indiceTamano] = formatearTiempo(quickAleatorio.tiempoPromedioNs);
            quickSortAleatorio.alturas[indiceTamano] = String.valueOf(quickAleatorio.alturaMaxima);

            ResultadoMedicion quickOrdenado = medirQuickSortPromedioOmitiendoMillon(arregloOrdenado, n, "Ordenado");
            quickSortOrdenado.tiempos[indiceTamano] = formatearTiempo(quickOrdenado.tiempoPromedioNs);
            if (n != 1_000_000) {
                quickSortOrdenado.alturas[indiceTamano] = String.valueOf(quickOrdenado.alturaMaxima);
            }
        }

        imprimirTablaFinal(bubbleSortAleatorio, mergeSortAleatorio, quickSortAleatorio, quickSortOrdenado);
    }

    private static void imprimirTablaFinal(ResultadoFila bubbleSortAleatorio, ResultadoFila mergeSortAleatorio, ResultadoFila quickSortAleatorio, ResultadoFila quickSortOrdenado) {
        System.out.println();
        System.out.println("=== RESULTADOS FINALES ===");
        System.out.printf("%-24s | %-12s | %-6s | %-12s | %-6s | %-12s | %-6s%n", "Algoritmo", "n=10,000", "h", "n=100,000", "h", "n=1,000,000", "h");
        System.out.println("-------------------------+--------------+--------+--------------+--------+--------------+--------");

        imprimirFila(bubbleSortAleatorio);
        imprimirFila(mergeSortAleatorio);
        imprimirFila(quickSortAleatorio);
        imprimirFila(quickSortOrdenado);
        }

        private static void imprimirFila(ResultadoFila fila) {
        System.out.printf("%-24s | %-12s | %-6s | %-12s | %-6s | %-12s | %-6s%n",
            fila.nombre,
            fila.tiempos[0], fila.alturas[0],
            fila.tiempos[1], fila.alturas[1],
            fila.tiempos[2], fila.alturas[2]);
    }

    private static ResultadoMedicion medirMetrica(int[] arregloOriginal, int n, String nombreAlgoritmo, String detalleEstado, Ordenamiento ordenamiento) {
        long tiempoTotal = 0L;
        int alturaMaxima = 0;

        for (int i = 0; i < REPETICIONES; i++) {
            int[] copiaArreglo = arregloOriginal.clone();

            String detalleLog;
            if (detalleEstado.isEmpty()) {
                detalleLog = "";
            } else {
                detalleLog = " - " + detalleEstado;
            }

            System.out.printf("\r[Ejecutando] %s - n=%s%s - Iteración %d/%d",
                    nombreAlgoritmo,
                    formatearTamano(n),
                    detalleLog,
                    i + 1,
                    REPETICIONES);
            long inicio = System.nanoTime();
            int altura = ordenamiento.ordenar(copiaArreglo);
            long fin = System.nanoTime();

            tiempoTotal += (fin - inicio);
            if (altura > alturaMaxima) {
                alturaMaxima = altura;
            }
        }

        System.out.println();

        return new ResultadoMedicion(tiempoTotal / REPETICIONES, alturaMaxima);
    }

    private static ResultadoMedicion medirQuickSortPromedioOmitiendoMillon(int[] arregloOriginal, int n, String detalleEstado) {
        if (n == 1_000_000) {
            System.out.printf("[Salto] QuickSort - n=%s - %s - omitido por seguridad%n", formatearTamano(n), detalleEstado);
            return new ResultadoMedicion(0L, 0);
        }

        return medirMetrica(arregloOriginal, n, "QuickSort", detalleEstado, arr -> QuickSort.quickSort(arr, 0, arr.length - 1, 1));
    }

    private static ResultadoMedicion medirBubbleSortPromedioOmitiendoMillon(int[] arregloOriginal, int n, String detalleEstado) {
        if (n == 1_000_000) {
            System.out.printf("[Salto] BubbleSort - n=%s - %s - omitido por seguridad%n", formatearTamano(n), detalleEstado);
            return new ResultadoMedicion(0L, 0);
        }

        return medirMetrica(arregloOriginal, n, "BubbleSort", detalleEstado, arr -> {
            BubbleSort.bubbleSort(arr);
            return 0;
        });
    }

    private static int indiceTamano(int n) {
        for (int i = 0; i < TAMANOS.length; i++) {
            if (TAMANOS[i] == n) {
                return i;
            }
        }

        throw new IllegalArgumentException("Tamaño no soportado: " + n);
    }

    private static String formatearTiempo(long tiempoNs) {
        if (tiempoNs == 0L) {
            return "Omitido";
        }

        if (tiempoNs < 1_000_000L) {
            return String.format("%,d ns", tiempoNs);
        }

        if (tiempoNs < 1_000_000_000L) {
            double milisegundos = ((double) tiempoNs) / 1_000_000.0;
            return String.format(Locale.US, "%.2f ms", milisegundos);
        }

        double segundos = ((double) tiempoNs) / 1_000_000_000.0;
        return String.format(Locale.US, "%.2f s", segundos);
    }

    private static String formatearTamano(int n) {
        return String.format("%,d", n);
    }

}