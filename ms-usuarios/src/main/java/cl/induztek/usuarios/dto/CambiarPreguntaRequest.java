package cl.induztek.usuarios.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CambiarPreguntaRequest(
        @NotBlank(message = "Ingresa tu contraseña actual")
        String contrasena,

        @NotBlank(message = "Elige una pregunta de seguridad")
        String pregunta,

        @NotBlank(message = "Escribe la respuesta de seguridad")
        @Size(max = 100, message = "La respuesta no puede superar los 100 caracteres")
        String respuesta) {
}
