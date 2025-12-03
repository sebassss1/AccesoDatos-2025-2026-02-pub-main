package semana05.ejercicio;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

/**
 * CLASE VIDEOJUEGOUTILIDADES - Utilidades para manejar JSON
 *
 * PATRÓN DE DISEÑO: Clase de utilidades con métodos estáticos
 * No necesita instanciarse: VideojuegoUtilidades.metodo()
 *
 * RESPONSABILIDAD: Solo manejar operaciones de lectura/escritura JSON
 */
public class VideojuegoUtilidades {

    /**
     * OBJECTMAPER - El corazón de Jackson
     *
     * Por qué es static final:
     * - static: Pertenece a la clase, no a instancias
     * - final: No se puede reasignar (inmutable después de configuración)
     *
     * ObjectMapper es THREAD-SAFE después de configurarse,
     * por lo que podemos reutilizar la misma instancia
     */
    private static final ObjectMapper objectMapper = new ObjectMapper()
            // Registrar módulo para fechas Java 8+ (LocalDate, LocalDateTime)
            .registerModule(new JavaTimeModule())
            // Formatear JSON con indentación (más legible para humanos)
            .enable(SerializationFeature.INDENT_OUTPUT);

    // ========== MÉTODO 1: LEER JSON DESDE ARCHIVO ==========

    /**
     * Convierte un archivo JSON en una lista de objetos Videojuego
     *
     * @param rutaArchivo Ruta del archivo JSON (ej: "src/main/resources/videojuegos.json")
     * @return Lista de Videojuegos (lista vacía si hay error)
     *
     * FLUJO DEL MÉTODO:
     * 1. Paths.get(rutaArchivo) → Convierte String a Path (manejo de rutas)
     * 2. Files.newBufferedReader(path) → Abre el archivo para lectura
     * 3. objectMapper.readValue() → Convierte JSON a objetos Java
     * 4. TypeReference → Indica el tipo genérico (List<Videojuego>)
     *
     * TRY-WITH-RESOURCES: Cierra automáticamente el Reader al final
     * incluso si ocurre una excepción
     */
    public static List<Videojuego> leerVideojuegosDesdeJSON(String rutaArchivo) {
        // Convertir la ruta String a objeto Path
        Path path = Paths.get(rutaArchivo);

        try (Reader reader = Files.newBufferedReader(path)) {
            // LEYENDO Y CONVIRTIENDO EL JSON
            // objectMapper.readValue() hace la magia de conversión
            List<Videojuego> videojuegos = objectMapper.readValue(
                    reader,  // Fuente de datos (archivo)
                    new TypeReference<List<Videojuego>>() {}  // Tipo destino
            );

            System.out.println("✅ Se leyeron " + videojuegos.size() +
                    " videojuegos desde: " + path.getFileName());
            return videojuegos;

        } catch (IOException e) {
            // MANEJO DE ERRORES: Nunca dejar que el programa crashee silenciosamente
            System.err.println("❌ Error al leer el archivo JSON: " + e.getMessage());

            // POR QUÉ new ArrayList<>() y no Collections.emptyList()?
            // - Collections.emptyList() devuelve lista INMUTABLE
            // - new ArrayList<>() devuelve lista MUTABLE (podemos añadir elementos después)
            return new ArrayList<>();
        }
    }

    // ========== MÉTODO 2: ESCRIBIR JSON A ARCHIVO ==========

    /**
     * Convierte una lista de Videojuegos a JSON y la guarda en un archivo
     *
     * @param videojuegos Lista de objetos a serializar
     * @param rutaArchivo Ruta donde guardar el archivo JSON
     *
     * FLUJO DEL MÉTODO:
     * 1. Files.newBufferedWriter(path) → Abre/Crea archivo para escritura
     * 2. objectMapper.writeValue() → Convierte objetos a JSON
     * 3. Se escribe automáticamente al archivo
     */
    public static void escribirVideojuegosAJSON(List<Videojuego> videojuegos, String rutaArchivo) {
        Path path = Paths.get(rutaArchivo);

        try (Writer writer = Files.newBufferedWriter(path)) {
            // ESCRIBIENDO EL JSON
            // objectMapper.writeValue() convierte objetos Java → JSON
            objectMapper.writeValue(writer, videojuegos);

            System.out.println("💾 Se guardaron " + videojuegos.size() +
                    " videojuegos en: " + path.getFileName());

        } catch (IOException e) {
            System.err.println("❌ Error al escribir el archivo JSON: " + e.getMessage());

            // Opcional: Imprimir el stack trace para debugging
            // e.printStackTrace();
        }
    }

    // ========== MÉTODO 3: CONVERTIR OBJETO A JSON STRING ==========

    /**
     * Convierte un objeto Videojuego a String JSON (para debug o APIs)
     *
     * @param videojuego Objeto a convertir
     * @return Representación JSON como String
     *
     * USO: Para ver cómo se serializa un objeto o para enviar a una API
     */
    public static String videojuegoAJsonString(Videojuego videojuego) {
        try {
            // writeValueAsString() convierte objeto → JSON String
            return objectMapper.writeValueAsString(videojuego);
        } catch (IOException e) {
            System.err.println("❌ Error convirtiendo objeto a JSON: " + e.getMessage());
            return "{}"; // JSON vacío en caso de error
        }
    }

    // ========== MÉTODO 4: CONVERTIR JSON STRING A OBJETO ==========

    /**
     * Convierte un String JSON a objeto Videojuego
     *
     * @param jsonString Cadena JSON válida
     * @return Objeto Videojuego (null si hay error)
     *
     * USO: Para recibir datos de una API REST
     */
    public static Videojuego jsonStringAVideojuego(String jsonString) {
        try {
            // readValue() también funciona con Strings
            return objectMapper.readValue(jsonString, Videojuego.class);
        } catch (IOException e) {
            System.err.println("❌ Error convirtiendo JSON a objeto: " + e.getMessage());
            return null;
        }
    }

    // ========== MÉTODO 5: CREAR ARCHIVO DE EJEMPLO SI NO EXISTE ==========

    /**
     * Crea un archivo JSON de ejemplo si no existe
     * Útil para pruebas y evitar errores de "archivo no encontrado"
     *
     * @param rutaArchivo Ruta donde crear el archivo
     */
    public static void crearArchivoEjemploSiNoExiste(String rutaArchivo) {
        Path path = Paths.get(rutaArchivo);

        // Verificar si el archivo ya existe
        if (Files.exists(path)) {
            System.out.println("📄 El archivo ya existe: " + path.getFileName());
            return;
        }

        System.out.println("🆕 Creando archivo de ejemplo...");

        // Crear datos de ejemplo
        List<Videojuego> videojuegosEjemplo = new ArrayList<>();

        // 1. Crear primer videojuego de ejemplo
        Plataforma plataforma1 = new Plataforma("Nintendo Switch", "Nintendo");
        List<Desarrollador> desarrolladores1 = new ArrayList<>();
        desarrolladores1.add(new Desarrollador("Nintendo EPD", "Japan"));

        List<Review> reviews1 = new ArrayList<>();
        reviews1.add(new Review("Excelente juego", java.time.LocalDate.of(2017, 3, 10), 5));

        Videojuego juego1 = new Videojuego(
                "The Legend of Zelda: Breath of the Wild",
                plataforma1,
                "Action-Adventure",
                desarrolladores1,
                java.time.LocalDate.of(2017, 3, 3),
                reviews1
        );

        videojuegosEjemplo.add(juego1);

        // 2. Crear segundo videojuego de ejemplo
        Plataforma plataforma2 = new Plataforma("PC", "Varios");
        List<Desarrollador> desarrolladores2 = new ArrayList<>();
        desarrolladores2.add(new Desarrollador("CD Projekt Red", "Poland"));

        Videojuego juego2 = new Videojuego(
                "Cyberpunk 2077",
                plataforma2,
                "RPG",
                desarrolladores2,
                java.time.LocalDate.of(2020, 12, 10)
                // Sin reviews intencionalmente
        );

        videojuegosEjemplo.add(juego2);

        // Guardar el ejemplo
        escribirVideojuegosAJSON(videojuegosEjemplo, rutaArchivo);
    }
}