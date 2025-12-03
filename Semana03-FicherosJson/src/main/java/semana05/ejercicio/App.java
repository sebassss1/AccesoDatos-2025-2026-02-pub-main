package semana05.ejercicio;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * CLASE APP - Punto de entrada de la aplicación
 *
 * Esta clase DEMUESTRA el flujo completo de trabajo con JSON:
 * 1. Leer JSON existente (o crear si no existe)
 * 2. Procesar los datos (añadir, modificar)
 * 3. Guardar los cambios en nuevo JSON
 *
 * PATRÓN: LEER → PROCESAR → ESCRIBIR
 */
public class App {

    /**
     * CONSTANTES PARA RUTAS DE ARCHIVOS
     *
     * Por qué usar constantes:
     * 1. Evita "magic strings" repetidos en el código
     * 2. Fácil de cambiar en un solo lugar
     * 3. Más legible
     */
    private static final String RUTA_JSON_ENTRADA = "src/main/resources/videojuegos.json";
    private static final String RUTA_JSON_SALIDA = "src/main/resources/videojuegos_actualizados.json";

    /**
     * MÉTODO MAIN - Punto de entrada del programa
     *
     * @param args Argumentos de línea de comandos (no usados aquí)
     *
     * FLUJO DEL PROGRAMA:
     * 1. Configurar/verificar archivos
     * 2. Leer datos existentes
     * 3. Crear nuevo videojuego
     * 4. Añadir a la lista
     * 5. Guardar lista actualizada
     * 6. Mostrar resultados
     */
    public static void main(String[] args) {
        System.out.println("🎮 INICIANDO EJERCICIO DE JSON CON VIDEOJUEGOS 🎮\n");

        // ========== FASE 1: PREPARACIÓN ==========
        System.out.println("📋 FASE 1: PREPARANDO ARCHIVOS");

        // Asegurar que el archivo de entrada existe
        VideojuegoUtilidades.crearArchivoEjemploSiNoExiste(RUTA_JSON_ENTRADA);

        // ========== FASE 2: LECTURA DE DATOS ==========
        System.out.println("\n📖 FASE 2: LEYENDO DATOS DEL ARCHIVO JSON");

        // Leer la lista de videojuegos desde el archivo JSON
        List<Videojuego> videojuegos = VideojuegoUtilidades.leerVideojuegosDesdeJSON(RUTA_JSON_ENTRADA);

        // Mostrar lo que se ha leído
        mostrarVideojuegos(videojuegos, "VIDEOJUEGOS LEÍDOS DEL ARCHIVO");

        // ========== FASE 3: CREACIÓN DE NUEVO DATO ==========
        System.out.println("\n✨ FASE 3: CREANDO NUEVO VIDEOJUEGO");

        // Crear un videojuego nuevo manualmente
        Videojuego nuevoVideojuego = crearNuevoVideojuego();

        // Mostrar información del nuevo videojuego
        System.out.println("Nuevo videojuego creado:");
        System.out.println("  Título: " + nuevoVideojuego.getTitulo());
        System.out.println("  Plataforma: " + nuevoVideojuego.getPlataforma().getNombre());
        System.out.println("  Desarrolladores: " + nuevoVideojuego.getDesarrolladores().size());
        System.out.println("  Reseñas: " +
                (nuevoVideojuego.getReviews() != null ? nuevoVideojuego.getReviews().size() : 0));

        // ========== FASE 4: MODIFICACIÓN DE DATOS ==========
        System.out.println("\n📝 FASE 4: MODIFICANDO LA LISTA");

        // Añadir el nuevo videojuego a la lista
        videojuegos.add(nuevoVideojuego);
        System.out.println("✅ Nuevo videojuego añadido a la lista");
        System.out.println("📊 Total de videojuegos ahora: " + videojuegos.size());

        // Ejemplo: Modificar el primer videojuego de la lista
        if (!videojuegos.isEmpty()) {
            Videojuego primerJuego = videojuegos.get(0);
            String generoOriginal = primerJuego.getGenero();
            primerJuego.setGenero(generoOriginal + " - Edición Especial");
            System.out.println("✏️  Primer juego modificado:");
            System.out.println("   Género cambiado de '" + generoOriginal +
                    "' a '" + primerJuego.getGenero() + "'");
        }

        // ========== FASE 5: GUARDADO DE DATOS ==========
        System.out.println("\n💾 FASE 5: GUARDANDO DATOS ACTUALIZADOS");

        // Guardar la lista completa en un nuevo archivo JSON
        VideojuegoUtilidades.escribirVideojuegosAJSON(videojuegos, RUTA_JSON_SALIDA);

        // ========== FASE 6: VERIFICACIÓN ==========
        System.out.println("\n🔍 FASE 6: VERIFICANDO RESULTADOS");

        // Verificar que el archivo se creó correctamente
        Path rutaSalida = Paths.get(RUTA_JSON_SALIDA);
        if (Files.exists(rutaSalida)) {
            System.out.println("✅ Archivo creado exitosamente en:");
            System.out.println("   " + rutaSalida.toAbsolutePath());

            // Leer el archivo recién creado para verificar
            List<Videojuego> videojuegosVerificados =
                    VideojuegoUtilidades.leerVideojuegosDesdeJSON(RUTA_JSON_SALIDA);
            System.out.println("📊 Videojuegos en archivo nuevo: " + videojuegosVerificados.size());
        } else {
            System.out.println("❌ Error: No se pudo crear el archivo");
        }

        // ========== FASE 7: DEMOSTRACIONES ADICIONALES ==========
        System.out.println("\n🎓 FASE 7: DEMOSTRACIONES ADICIONALES");

        // Demostrar conversión objeto → JSON string
        if (!videojuegos.isEmpty()) {
            String jsonString = VideojuegoUtilidades.videojuegoAJsonString(videojuegos.get(0));
            System.out.println("\n🔁 Conversión Objeto → JSON String (primeros 150 caracteres):");
            System.out.println(jsonString.substring(0, Math.min(150, jsonString.length())) + "...");
        }

        // Mostrar información final
        System.out.println("\n" + "=".repeat(50));
        System.out.println("🏁 EJERCICIO COMPLETADO EXITOSAMENTE");
        System.out.println("=".repeat(50));
        System.out.println("📁 Archivo original: " + RUTA_JSON_ENTRADA);
        System.out.println("📁 Archivo actualizado: " + RUTA_JSON_SALIDA);
        System.out.println("🎮 Total videojuegos procesados: " + videojuegos.size());
        System.out.println("\n💡 RECUERDA: Revisa los archivos JSON creados para ver el resultado.");
    }

    /**
     * MÉTODO PARA CREAR UN NUEVO VIDEOJUEGO
     *
     * @return Un objeto Videojuego nuevo con datos de ejemplo
     *
     * Este método demuestra cómo construir un objeto complejo
     * con relaciones anidadas (Platforma, List<Desarrollador>, List<Review>)
     */
    private static Videojuego crearNuevoVideojuego() {
        System.out.println("Construyendo nuevo videojuego paso a paso...");

        // PASO 1: Crear la plataforma (objeto anidado)
        System.out.println("  1. Creando plataforma...");
        Plataforma plataforma = new Plataforma("PlayStation 5", "Sony");

        // PASO 2: Crear lista de desarrolladores
        System.out.println("  2. Creando desarrolladores...");
        List<Desarrollador> desarrolladores = new ArrayList<>();
        desarrolladores.add(new Desarrollador("Naughty Dog", "United States"));
        desarrolladores.add(new Desarrollador("Santa Monica Studio", "United States"));

        // PASO 3: Crear lista de reseñas
        System.out.println("  3. Creando reseñas...");
        List<Review> reviews = new ArrayList<>();
        reviews.add(new Review("Incredible visuals and story. Masterpiece!",
                LocalDate.of(2022, 8, 5), 5));
        reviews.add(new Review("Best graphics ever! The gameplay is revolutionary.",
                LocalDate.of(2022, 9, 15), 5));
        reviews.add(new Review("Good game but too short.",
                LocalDate.of(2022, 10, 1), 4));

        // PASO 4: Crear y retornar el videojuego completo
        System.out.println("  4. Ensamblando videojuego completo...");
        return new Videojuego(
                "God of War: Ragnarok",
                plataforma,
                "Action-Adventure",
                desarrolladores,
                LocalDate.of(2022, 11, 9),
                reviews
        );
    }

    /**
     * MÉTODO PARA MOSTRAR UNA LISTA DE VIDEOJUEGOS
     *
     * @param videojuegos Lista a mostrar
     * @param titulo Título de la sección
     *
     * Este método muestra cómo acceder a los datos de objetos complejos
     */
    private static void mostrarVideojuegos(List<Videojuego> videojuegos, String titulo) {
        System.out.println("\n" + "=".repeat(50));
        System.out.println(titulo);
        System.out.println("=".repeat(50));

        if (videojuegos.isEmpty()) {
            System.out.println("No hay videojuegos para mostrar.");
            return;
        }

        // Recorrer la lista con un índice
        for (int i = 0; i < videojuegos.size(); i++) {
            Videojuego v = videojuegos.get(i);

            System.out.println("\n" + (i + 1) + ". " + v.getTitulo().toUpperCase());
            System.out.println("   └─ Plataforma: " + v.getPlataforma().getNombre());
            System.out.println("   └─ Género: " + v.getGenero());
            System.out.println("   └─ Fecha: " + v.getFechaLanzamiento());

            // Mostrar desarrolladores
            if (v.getDesarrolladores() != null && !v.getDesarrolladores().isEmpty()) {
                System.out.print("   └─ Desarrolladores: ");
                for (int j = 0; j < v.getDesarrolladores().size(); j++) {
                    System.out.print(v.getDesarrolladores().get(j).getNombre());
                    if (j < v.getDesarrolladores().size() - 1) {
                        System.out.print(", ");
                    }
                }
                System.out.println();
            }

            // Mostrar reseñas
            if (v.getReviews() != null && !v.getReviews().isEmpty()) {
                System.out.println("   └─ Reseñas: " + v.getReviews().size());

                // Opcional: Mostrar la primera reseña
                Review primeraReview = v.getReviews().get(0);
                System.out.println("      → '" + primeraReview.getComentario() +
                        "' (" + primeraReview.getPuntuacion() + "/5)");
            }
        }

        System.out.println("\n📊 Total: " + videojuegos.size() + " videojuego(s)");
    }
}