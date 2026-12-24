# REVIEW — `Video/quicksort_explicacion.mp4`

## Decisiones creativas
- Se eligió la línea narrativa **A (El Taller Tipográfico de QuickSort)** sobre papel crema (`#FAF9F5`), superficies `#EFE9DE`, tinta `#141413`, acento terracota (`#CC785C` en bloques y `#A95439` en texto sobre crema para contraste WCAG AA) y ventanas de código `#181715` con fuentes locales `EB Garamond`, `Inter` y `JetBrains Mono`.
- Líneas descartadas (documentadas en `Video/STORYLINES.md`):
  - **B — Duelo de Laboratorio (Blueprint Cobalto)**: pantalla dividida dos colores (`#F0EBDE` + `#1F2BE0`) en cuadrícula milimetrada.
  - **C — La Máquina de Ordenar**: poster cinético industrial con cortes de compás y bloques de hierro estampado.
- Se analizó exclusivamente el código en `src/` (`Main.java`, `ParticionadorLomuto.java`, `QuickSortPivotes.java`, `MetricasQuickSort.java`). Cada métrica fue verificada compilando y ejecutando `java Main`:
  - `muestra = {18, 7, 25, 4, 15, 10}` → `pivoteIdx=2 -> [7, 4, 10, 18, 15, 25]` (`comp=5`, `intercambios=3`).
  - `aleatorio = {38, 27, 43, 3, 9, 82, 10}` → pivote final: `comp=11, intercambios=5`; pivote central: `comp=17, intercambios=9`.
  - `ordenado = {1, 2, 3, 4, 5, 6, 7, 8}` → pivote final: `comp=28, intercambios=0`; pivote central: `comp=13, intercambios=8` (`-53.6%` comparaciones).

## Qué se midió y qué se inspeccionó
- **`hyperframes check --json`** (revisión `79a57fff-c3a3-45be-93e6-47e2d3d1f287`):
  - `lint`: `ok: true` (0 errores, 0 advertencias)
  - `runtime`: `ok: true` (0 errores, 0 advertencias)
  - `layout`: `ok: true` (0 errores, 0 advertencias)
  - `contrast`: `ok: true` (**157 / 157** comprobaciones aprobadas)
  - `audio` (fuentes): `ok: true` (0 errores, 0 advertencias)
- **Inspección visual**:
  - Se revisaron `review-beats.jpg`, `review-phone.jpg`, `review-seam-02.jpg`, `review-seam-04.jpg` y capturas puntuales (`3.3s`, `13.9s`, `14.1s`, `23.5s`, `37.5s`, `41.9s`, `42.1s`, `59.75s`).
  - Se corrigieron: solapamiento/z-order en el swap de `pivotes.html`, transición rápida entre escenas para evitar flash crema, wrapping de la nota inferior de `lomuto.html`, contraste AA del terracota sobre crema y desborde en `quicksort.html`.
- **Archivo renderizado (`Video/quicksort_explicacion.mp4`)**:
  - `ffprobe`: H.264 `1920x1080` a `30 fps`, audio AAC estéreo `48000 Hz`, duración exacta `60.000 s`, tamaño `4.55 MB` (`4550669` bytes).
  - **`hyperframes audio quicksort_explicacion.mp4 --json`** *(medido por señal, no escuchado manualmente)*:
    - Tipo detectado: `music` (confianza `0.90`).
    - Sonoridad: `-22.7 LUFS` integrada, pico máximo `-4.7 dBTP`, **0 clipping**.
    - Cola de silencio: únicamente el fade-out final (`59.48 s – 60.0 s`).
    - Transitorios fuertes sincronizados: `16.425 s` (`j=0`), `18.625 s` (`j=1`), `21.625 s` (`j=2`), `23.625 s` (`j=3`), `26.625 s` (`j=4`) y `43.825 s` (inicio de barras comparativas).

## Advertencias conservadas a propósito y puntos de mejora
- Las 4 advertencias menores de `craft` (`text_below_floor` en chips de archivos `26 px` en `hook.html`, texto `pivoteIdx` animado a `0.9x` durante 0.5 s en `quicksort.html`, y brevedad de `lm-s2`/`lm-s5` antes del swap) se conservaron porque en la captura real y en `review-phone.jpg` siguen siendo nítidos y el ritmo acompaña el intercambio.
- **Toma más débil / mejora futura**: el audio se sintetizó localmente en Node.js (piano eléctrico minimalista + efectos táctiles sincronizados) al no haber música de catálogo ni MusicGen/HeyGen configurado en el entorno; con más tiempo se podría normalizar a `-16 LUFS` y añadir una pista acústica de catálogo o narración en español.
