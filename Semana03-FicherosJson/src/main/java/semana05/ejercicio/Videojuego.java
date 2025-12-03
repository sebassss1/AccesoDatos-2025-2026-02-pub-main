package semana05.ejercicio;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

/**
 * CLASE VIDEOJUEGO - Clase principal que representa un videojuego
 *
 * ESTRUCTURA JERÁRQUICA:
 * Videojuego (1) → Platforma (1)           (relación uno-a-uno)
 * Videojuego (1) → Desarrolladores (N)    (relación uno-a-muchos)
 * Videojuego (1) → Reviews (N)            (relación uno-a-muchos)
 *
 * Jackson maneja automáticamente estas relaciones anidadas
 */
@Data
@NoArgsConstructor  // Constructor vacío OBLIGATORIO para Jackson
public class Videojuego {

    /**
     * PROPIEDADES SIMPLES (valores primitivos o String)
     */
    @JsonProperty("title")
    private String titulo;

    @JsonProperty("genre")
    private String genero;

    /**
     * PROPIEDAD COMPLEJA (Objeto anidado)
     * Jackson buscará en el JSON un objeto "platform"
     * y lo convertirá a un objeto Platforma
     */
    @JsonProperty("platform")
    private Plataforma plataforma;

    /**
     * PROPIEDAD COMPLEJA (Lista de objetos)
     * Jackson buscará en el JSON un array "developers"
     * y lo convertirá a List<Desarrollador>
     *
     * IMPORTANTE: La lista puede estar vacía o ser null
     */
    @JsonProperty("developers")
    private List<Desarrollador> desarrolladores;

    /**
     * FECHA CON FORMATO ESPECÍFICO
     * Sin @JsonFormat, Jackson lanzaría una excepción
     * porque no sabría cómo convertir la cadena a LocalDate
     */
    @JsonProperty("releaseDate")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fechaLanzamiento;

    /**
     * OTRA LISTA DE OBJETOS COMPLEJOS
     */
    @JsonProperty("reviews")
    private List<Review> reviews;

    // ========== CONSTRUCTORES ADICIONALES ==========

    /**
     * CONSTRUCTOR COMPLETO
     * Útil para crear objetos manualmente en el código
     *
     * @param titulo          Título del videojuego
     * @param plataforma      Objeto Platforma
     * @param genero          Género del juego
     * @param desarrolladores Lista de desarrolladores
     * @param fechaLanzamiento Fecha de lanzamiento
     * @param reviews         Lista de reseñas
     */
    public Videojuego(String titulo, Plataforma plataforma, String genero,
                      List<Desarrollador> desarrolladores, LocalDate fechaLanzamiento,
                      List<Review> reviews) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.genero = genero;
        this.desarrolladores = desarrolladores;
        this.fechaLanzamiento = fechaLanzamiento;
        this.reviews = reviews;
    }

    /**
     * CONSTRUCTOR SIN REVIEWS
     * Ejemplo de sobrecarga de constructores para flexibilidad
     */
    public Videojuego(String titulo, Plataforma plataforma, String genero,
                      List<Desarrollador> desarrolladores, LocalDate fechaLanzamiento) {
        this(titulo, plataforma, genero, desarrolladores, fechaLanzamiento, null);
    }

    // ========== MÉTODOS PERSONALIZADOS ==========

    /**
     * MÉTODO PARA OBTENER INFO RESUMIDA
     * Estos métodos NO afectan la serialización/deserialización
     * Solo son para uso interno del programa
     */
    public String getInfoResumida() {
        return String.format("%s - %s (%s)",
                titulo,
                plataforma.getNombre(),
                fechaLanzamiento.getYear());
    }

    /**
     * MÉTODO PARA CALCULAR PUNTUACIÓN PROMEDIO
     * Ejemplo de lógica de negocio en la clase modelo
     */
    public double getPuntuacionPromedio() {
        if (reviews == null || reviews.isEmpty()) {
            return 0.0;
        }

        double suma = 0.0;
        for (Review review : reviews) {
            suma += review.getPuntuacion();
        }
        return suma / reviews.size();
    }
}