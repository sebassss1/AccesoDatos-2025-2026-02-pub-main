package semana05.ejercicio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CLASE MODELO COMPONENTE
 *
 * Propósito: Representa un objeto secundario que será parte del objeto principal.
 * Ejemplo: Si Modelo es "Libro", Componente podría ser "Autor" o "Editorial".
 *
 * IMPORTANTE: Para que Jackson funcione correctamente:
 * 1. Anotación @Data: Genera automáticamente getters, setters, equals, hashCode, toString
 * 2. @NoArgsConstructor: Constructor sin argumentos (OBLIGATORIO para Jackson)
 * 3. @AllArgsConstructor: Constructor con todos los argumentos
 * 4. @JsonProperty: Mapea el campo Java con la propiedad del JSON
 */

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Componente {

    /**
     * @JsonProperty("nombre")
     * Mapea este campo con la propiedad "nombre" en el JSON.
     * Si el campo Java se llama "nombre" y en JSON también, no sería necesario,
     * pero es buena práctica para claridad.
     */
    @JsonProperty("nombre")
    private String nombre;

    @JsonProperty("pais")
    private String pais;

    @JsonProperty("fundacion")
    private Integer anioFundacion;
}