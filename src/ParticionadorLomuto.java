public class ParticionadorLomuto {
    private int comparaciones = 0;
    private int intercambios = 0;

    public void reiniciar() {
        comparaciones = 0;
        intercambios = 0;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public int getIntercambios() {
        return intercambios;
    }

    public void intercambiar(int[] arr, int a, int b) {
        if (a != b) {
            int temp = arr[a];
            arr[a] = arr[b];
            arr[b] = temp;
            intercambios++;
        }
    }

    // TODO 1: Implementar el particionamiento Lomuto usando arr[der] como pivote.
    // - Mantener i = izq - 1.
    // - Recorrer j desde izq hasta der - 1 incrementando comparaciones en cada evaluacion.
    // - Si arr[j] <= pivote, incrementar i y llamar intercambiar(arr, i, j).
    // - Al terminar, llamar intercambiar(arr, i + 1, der) y retornar i + 1..
    public int particionar(int[] arr, int izq, int der) {
    int pivote = arr[der];
    int i = izq - 1;

    for (int j = izq; j < der; j++) {
        comparaciones++;
        if (arr[j] <= pivote) {
            i++;
            intercambiar(arr, i, j);
        }
    }

    intercambiar(arr, i + 1, der);
    return i + 1;
}
}
