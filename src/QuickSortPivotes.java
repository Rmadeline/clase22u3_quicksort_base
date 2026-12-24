import java.util.Arrays;

public class QuickSortPivotes {
    private final ParticionadorLomuto particionador;

    public QuickSortPivotes(ParticionadorLomuto particionador) {
        this.particionador = particionador;
    }

    // TODO 2: Implementar QuickSort con pivote final y con pivote central.
    // - En ambos metodos: copiar el arreglo original, reiniciar el particionador,
    //   ordenar recursivamente usando particionador.particionar(copia, izq, der)
    //   y retornar new MetricasQuickSort(copia, comparaciones, intercambios).
    // - Para pivote central: antes de particionar, calcular medio = izq + (der - izq) / 2
    //   e intercambiar copia[medio] con copia[der]....
    public MetricasQuickSort ordenarPivoteFinal(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        return new MetricasQuickSort(copia, 0, 0);
    }

    public MetricasQuickSort ordenarPivoteCentral(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        return new MetricasQuickSort(copia, 0, 0);
    }
}
