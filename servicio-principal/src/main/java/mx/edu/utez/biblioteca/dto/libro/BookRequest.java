package mx.edu.utez.biblioteca.dto.libro;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import mx.edu.utez.biblioteca.model.Section;

public record BookRequest(
        @NotBlank(message = "El título es obligatorio")
        @Size(max = 150, message = "El título no puede superar los 150 caracteres")
        String title,

        @NotNull(message = "La sección es obligatoria")
        Section section,

        @NotNull(message = "El año de publicación es obligatorio")
        @Positive(message = "El año de publicación debe ser positivo")
        Integer yearPublication,

        @NotNull(message = "Debes seleccionar un autor")
        @Positive(message = "El ID del autor debe ser positivo")
        Long authorId
) {
}