# SPEC — QuickSort, Particionamiento Lomuto y Pivotes (`src/`)

GOAL:    Al terminar, el espectador entiende cómo QuickSort divide el arreglo, cómo Lomuto ejecuta cada comparación e intercambio en `ParticionadorLomuto.java`, y por qué elegir pivote final o central cambia drásticamente las comparaciones reales de `Main.java`.
OUTPUT:  HyperFrames, 1920 x 1080, 30 fps, H.264 + AAC stereo (.mp4 en Video/quicksort_explicacion.mp4)
TIME:    60.0 s x 30 fps = 1800 frames; 112 BPM (1 beat = 0.5357 s = 16.07 frames; 1 bar = 2.1429 s)
LOOK:    ground #FAF9F5 (papel crema cálido, grano SVG sutil 2%, sin degradados en contenido);
         tile #EFE9DE / #ECE3D4 (superficies medio tono);
         ink #141413; ink-muted #57534E;
         accent #CC785C (coral terracota, racionado al pivote activo, borde de llamada o dato ganador);
         code-surface #181715 (navy cálido, borde 1px rgba(250,249,245,0.14), sintaxis #CC785C / #5DB8A6 / #E8A55A);
         success #3E7B5B (solo estado <= pivote / ordenado);
         display: EB Garamond 400 (sentence case, tracking -0.02em, 56–112 px);
         body: Inter 400/700 (28–38 px);
         mono/code: JetBrains Mono 400/700 (22–30 px en código, 26–36 px en índices/valores);
         sombras: solo 0 1px 3px rgba(20,20,19,0.08), 0 4px 16px rgba(20,20,19,0.04) + hairline 1px rgba(20,20,19,0.14).
OBJECTS: fichas del arreglo (bloques #EFE9DE de 112x112 px con índice mono debajo y valor EB Garamond/Mono 44 px),
         puntero `i` (límite de menores, marcador inferior oscuro con flecha hairline),
         puntero `j` (explorador, marcador superior con barra de comparación),
         zona pivote (ficha coral #CC785C con texto #FAF9F5),
         ventana de código Java (`#181715` con barra de título y nombre real del archivo de `src/`),
         barras comparativas de métricas exactas (`comp` e `intercambios`).
MOTION:  enter: expo.out (0.28–0.45 s), move: power3.inOut (0.35–0.50 s), exit: power3.in (0.20–0.28 s),
         data bars: power4.out (0.65 s), swaps de fichas: arco parabólico suave + translateX (0.42 s, sin bounce exagerado),
         títulos quietos una vez aterrizados.
SHOTS:
  S1 hook        [0–180]     0.0–6.0s   Paradoja en frame 0: {1..8} ya ordenado muestra 28 comp vs 13 comp; entrada a los 4 archivos de `src/`.
  S2 quicksort   [180–420]   6.0–14.0s  Idea divide y vencerás de QuickSortPivotes.java: particionar, pivote fijo y recursión izq/der; Arrays.copyOf + reiniciar + MetricasQuickSort.
  S3 lomuto      [420–990]   14.0–33.0s Traza EXACTA de particionar([18,7,25,4,15,10], 0, 5): pivote=10, i=-1, cada paso j=0..4, swaps reales (0,1), (1,3), (2,5) -> [7,4,10,18,15,25], pivoteIdx=2, comp=5, intercambios=3, regla a != b.
  S4 pivotes     [990–1260]  33.0–42.0s Diferencia exacta en QuickSortPivotes.java: arr[der] vs medio = izq + (der - izq) / 2 + intercambiar(arr, medio, der); impacto visual de partición sobre [1..8] (árbol degenerado vs equilibrado).
  S5 comparacion [1260–1650] 42.0–55.0s Resultados reales de Main.java:
                                        - aleatorio {38,27,43,3,9,82,10}: final 11 comp / 5 intercambios vs central 17 comp / 9 intercambios.
                                        - ordenado {1,2,3,4,5,6,7,8}: final 28 comp / 0 intercambios vs central 13 comp / 8 intercambios (-53.6% comp).
  S6 cierre      [1650–1800] 55.0–60.0s Síntesis en una línea: «El pivote decide el equilibrio» + tres notas breves fieles a `src/`. Hold limpio final >= 2.2 s.
BANNED:  fondo negro o azul marino vacío con cosas flotando, glow/neón/partículas, degradados morados/azules,
         tarjetas de cristal, slides de viñetas, tres tarjetas genéricas en fila, títulos moviéndose tras aterrizar,
         cifras inventadas (todo número sale de ejecutar `java Main`), inglés en textos explicativos (salvo identificadores de Java).
QA:      Verificar en frames 0.2s, 3.5s, 8.5s, 12s, 16s, 21s, 26s, 31s, 36s, 40s, 45s, 51s, 54s, 58s:
         sin desbordes, sin solapamientos, texto legible en 360px, todos los valores coinciden con la salida real de Main.java.
