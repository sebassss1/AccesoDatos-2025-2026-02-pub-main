package semana05.ejercicio;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * CLASE PLATFORMA - Representa la plataforma de un videojuego
 *
 * Esta es una clase COMPUESTA dentro de Videojuego
 * No es una lista, es un OBJETO ÚNICO anidado
 *
 * Ejemplo en JSON:
 * "platform": {
 *     "name": "PlayStation 5",
 *     "company": "Sony"
 * }
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Plataforma {

    /**
     * La propiedad JSON "name" se asignará a este campo
     */
    @JsonProperty("name")
    private String nombre;

    @JsonProperty("company")
    private String empresa;

    /**
     * MÉTODO ADICIONAL (opcional):
     * Podemos añadir métodos personalizados que no están en el JSON
     * Estos NO interfieren con Jackson
     */
    public String getInfoCompleta() {
        return nombre + " (" + empresa + ")";
    }
}