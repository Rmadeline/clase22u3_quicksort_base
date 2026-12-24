import java.util.Arrays;

public class QuickSortPivotes {
    private final ParticionadorLomuto particionador;

    public QuickSortPivotes(ParticionadorLomuto particionador) {
        this.particionador = particionador;
    }

    // TODO 2: Implementar QuickSort con pivote final y con pivote central.
    // - En ambos métodos: copiar el arreglo original, reiniciar el particionador,
    //   ordenar recursivamente usando particionador.particionar(copia, izq, der)
    //   y retornar new MetricasQuickSort(copia, comparaciones, intercambios).
    // - Para pivote central: antes de particionar, calcular medio = izq + (der - izq) / 2
    //   e intercambiar copia[medio] con copia[der]....
    public MetricasQuickSort ordenarPivoteFinal(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();
        quickSortFinal(copia, 0, copia.length - 1);
        return new MetricasQuickSort(
            copia,
            particionador.getComparaciones(),
            particionador.getIntercambios()
        );
    }

    public MetricasQuickSort ordenarPivoteCentral(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();
        quickSortCentral(copia, 0, copia.length - 1);
        return new MetricasQuickSort(
            copia,
            particionador.getComparaciones(),
            particionador.getIntercambios()
        );
    }

    private void quickSortFinal(int[] arr, int izq, int der) {
        if (izq < der) {
            int pivoteIdx = particionador.particionar(arr, izq, der);
            quickSortFinal(arr, izq, pivoteIdx - 1);
            quickSortFinal(arr, pivoteIdx + 1, der);
        }
    }

    private void quickSortCentral(int[] arr, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;
            particionador.intercambiar(arr, medio, der);
            int pivoteIdx = particionador.particionar(arr, izq, der);
            quickSortCentral(arr, izq, pivoteIdx - 1);
            quickSortCentral(arr, pivoteIdx + 1, der);
        }
    }
}
