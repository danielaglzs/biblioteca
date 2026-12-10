package mx.edu.utez.biblioteca.dto.autor;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @NotBlank(message = "El nombre del autor es obligatorio")
        @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
        String name,

        @NotBlank(message = "La nacionalidad es obligatoria")
        @Size(max = 60, message = "La nacionalidad no puede superar los 60 caracteres")
        String nacionality
) {
}