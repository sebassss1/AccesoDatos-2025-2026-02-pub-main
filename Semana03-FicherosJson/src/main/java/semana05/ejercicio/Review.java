package semana05.ejercicio;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

/**
 * CLASE REVIEW - Representa una reseña de un videojuego
 *
 * IMPORTANTE PARA JACKSON:
 * 1. @Data (Lombok): Genera automáticamente:
 *    - Getters: getComentario(), getFecha(), getPuntuacion()
 *    - Setters: setComentario(), setFecha(), setPuntuacion()
 *    - equals(), hashCode(), toString()
 *
 * 2. @NoArgsConstructor: Constructor sin parámetros (OBLIGATORIO)
 *    Jackson necesita este constructor para crear objetos vacíos
 *    y luego llenarlos con los datos del JSON
 *
 * 3. @AllArgsConstructor: Constructor con todos los parámetros
 *    Útil para crear objetos manualmente en el código
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Review {

    /**
     * @JsonProperty: Mapea este campo con la propiedad "comment" en el JSON
     * Si en el JSON la propiedad se llama "comment", Jackson buscará aquí
     * Si no usamos @JsonProperty, Jackson buscará un campo llamado "comment"
     * pero como nuestro campo se llama "comentario", necesitamos el mapeo
     */
    @JsonProperty("comment")
    private String comentario;

    /**
     * @JsonFormat: Especifica el formato de la fecha
     * shape = STRING: Indica que la fecha se maneja como cadena en JSON
     * pattern = "yyyy-MM-dd": Formato año-mes-día (ej: "2023-12-31")
     *
     * Sin esto, Jackson no sabría cómo convertir la cadena "2023-12-31"
     * a un objeto LocalDate
     */
    @JsonProperty("date")
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
    private LocalDate fecha;

    /**
     * Campo simple: Se mapea directamente con "rating" en el JSON
     * No necesita anotaciones especiales porque el nombre coincide
     * y el tipo (int) es compatible con números en JSON
     */
    @JsonProperty("rating")
    private int puntuacion;
}