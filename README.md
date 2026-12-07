# Kata 2 — Entrada, salida y carga de datos

Ingeniería de Software 2 · Escuela de Ingeniería Informática (ULPGC)

## Objetivo

Leer un pequeño dataset de películas desde un `InputStream`, convertir cada fila en un objeto `Movie`, calcular cuántas películas tiene cada director y escribir ese resumen en un `OutputStream`.

La lógica es la misma sea cual sea el origen de los datos (fichero o URL) y el destino del resumen (consola, fichero o memoria). Solo `Main` sabe de dónde vienen los datos y adónde van.

## Dependencias

- **JDK 27** (el proyecto usa `static void main()` sin `public` y `Reader.readAllLines()`, que necesitan JDK 25 o superior).
- **Maven 3.9+** (o el Maven que trae IntelliJ IDEA).
- **JUnit 5.13.4**, solo para los tests (Maven lo descarga).

## Compilar y ejecutar

```bash
mvn clean test                                   # compila y pasa los tests
java -cp target/classes software.ulpgc.katas.Main                 # lee movies.tsv
java -cp target/classes software.ulpgc.katas.Main otro.tsv        # lee otro fichero
java -cp target/classes software.ulpgc.katas.Main https://raw.githubusercontent.com/<tu-cuenta>/kata2/master/movies.tsv   # lee desde una URL
```

En IntelliJ IDEA basta con abrir el proyecto y ejecutar `Main`. El programa escribe el resumen en la consola y también en el fichero `summary.tsv`, que git ignora.

## Estructura

```
src/main/java/software/ulpgc/katas/
├── Movie.java                 entidad: una fila del dataset
├── MovieLoader.java           interfaz de carga: List<Movie> load(InputStream)
├── TsvMovieLoader.java        adaptador TSV: cabecera, separador \t y validación de filas
├── MovieFormatException.java  error controlado con el número de línea de la fila inválida
├── MovieSummary.java          transformación: películas por director (TreeMap → orden estable)
├── SummaryWriter.java         escritor: vuelca el resumen en cualquier OutputStream
└── Main.java                  conecta origen (fichero/URL), transformación y destinos
src/test/java/software/ulpgc/katas/
├── TsvMovieLoaderTest.java
└── MainTest.java
movies.tsv                     dataset (nombre, año, director, duración)
```

| Pieza | Origen o destino concreto | Clase |
|---|---|---|
| Entrada 1 | `FileInputStream` (ruta de fichero) | `Main.open` |
| Entrada 2 | `URL.openStream()` (`http://`, `https://` o `file:`) | `Main.open` |
| Entrada 3 (tests) | `ByteArrayInputStream` | `TsvMovieLoaderTest` |
| Salida 1 | `System.out` | `Main.main` |
| Salida 2 | `FileOutputStream` (`summary.tsv`) | `Main.main` |
| Salida 3 (tests) | `ByteArrayOutputStream` | `MainTest` |

Para añadir otro origen o destino solo hay que cambiar `Main`, que es quien abre el `InputStream` y el `OutputStream`. `TsvMovieLoader`, `MovieSummary` y `SummaryWriter` no cambian. Para otro formato (por ejemplo CSV) bastaría con una nueva implementación de `MovieLoader`.

## Ejemplo de salida

Dataset `movies.tsv`:

```
name	year	director	duration
Pulp Fiction	1994	Quentin Tarantino	154
Jackie Brown	1997	Quentin Tarantino	154
Alien	1979	Ridley Scott	117
```

Ejecución:

```
$ java -cp target/classes software.ulpgc.katas.Main
Quentin Tarantino	2
Ridley Scott	1
Summary also written to summary.tsv
```

## Repeticiones de la kata

La kata se ha repetido tres veces, una por rama. Cada repetición rehace los mismos pasos que `master` (mismos commits: entidad y dataset → `Main` → extraer métodos → `MovieLoader` con `InputStream` → resumen por director → `SummaryWriter` → `Main` con `run`) y solo cambia el origen o el destino:

| Rama | Entrada | Salida |
|---|---|---|
| `repeticion-1` | `FileInputStream` | `FileOutputStream` (`summary.tsv`) |
| `repeticion-2` | Recurso local (`getResourceAsStream`, dataset en `src/main/resources`) | `System.out` |
| `repeticion-3` | `URL.openStream()` | `ByteArrayOutputStream` (impreso después en consola) |

`master` contiene la versión final evaluable. Junta los dos orígenes (fichero y URL) y los dos destinos (consola y fichero), y añade los errores controlados y los tests.

## Verificación

Tests automáticos con JUnit (`mvn test`): 12 tests, todos en verde.

| Caso del enunciado | Test |
|---|---|
| Fichero correcto | `TsvMovieLoaderTest.loads_movies_from_file`, `MainTest.summary_from_file` |
| URL / `ByteArrayInputStream` | `MainTest.summary_from_url_is_the_same_as_from_file`, `TsvMovieLoaderTest.loads_movies_from_memory` |
| Escritura en `ByteArrayOutputStream` y en fichero | `MainTest.summary_from_file`, `MainTest.summary_is_written_to_a_file` |
| Ruta inexistente / URL inválida | `MainTest.missing_file_is_reported`, `MainTest.invalid_url_is_reported` |
| Fichero vacío | `TsvMovieLoaderTest.empty_file_gives_no_movies`, `MainTest.empty_file_gives_empty_summary` |
| Fila mal formada | `TsvMovieLoaderTest.row_with_missing_fields_is_reported`, `TsvMovieLoaderTest.row_with_text_instead_of_number_is_reported` |
| El resumen no cambia al reordenar o cambiar de origen | `MainTest.reordered_file_gives_the_same_summary`, `MainTest.summary_from_url_is_the_same_as_from_file` |

Pruebas manuales de los errores controlados:

```
$ java -cp target/classes software.ulpgc.katas.Main no-existe.tsv
Error: File not found: no-existe.tsv

$ java -cp target/classes software.ulpgc.katas.Main mal.tsv      # fila "Alien	19x9	Ridley Scott	117"
Error: Invalid row at line 2: year and duration must be numbers

$ java -cp target/classes software.ulpgc.katas.Main https://no-existe.invalid/movies.tsv
Error: Cannot read URL: https://no-existe.invalid/movies.tsv
```

## Vídeo explicativo

Vídeo (máximo 7 minutos): **[ver vídeo](PEGA_AQUI_EL_ENLACE_AL_VIDEO)**
