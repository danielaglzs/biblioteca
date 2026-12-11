package mx.edu.utez.biblioteca.dto.autor;

import jakarta.validation.constraints.NotBlank;

public record AuthorRequest(
        @NotBlank(message = "El nombre del autor es obligatorio")
        String name,

        @NotBlank(message = "La nacionalidad es obligatoria")
        String nacionality
) {
}