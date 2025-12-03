package semana05.ejercicio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CLASE DESARROLLADOR - Representa un desarrollador de videojuegos
 *
 * Esta clase será usada dentro de Videojuego como una lista
 * Ejemplo en JSON: "developers": [{"name": "Naughty Dog", "country": "USA"}]
 *
 * PRINCIPIO: Cada clase debe tener su responsabilidad única
 * El desarrollador solo sabe sobre su nombre y país
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Desarrollador {

    /**
     * IMPORTANTE: El orden de las anotaciones no importa
     * Pero es buena práctica poner @JsonProperty arriba del campo
     *
     * Mapeo: Campo Java 'nombre' ↔ Propiedad JSON 'name'
     */
    @JsonProperty("name")
    private String nombre;

    @JsonProperty("country")
    private String pais;

    /**
     * NOTA: Podríamos tener más campos como:
     * - @JsonProperty("foundationYear") private int anioFundacion;
     * - @JsonProperty("website") private String sitioWeb;
     *
     * Jackson los convertiría automáticamente si existen en el JSON
     */
}