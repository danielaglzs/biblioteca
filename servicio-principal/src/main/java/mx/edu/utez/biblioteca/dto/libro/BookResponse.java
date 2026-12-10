package mx.edu.utez.biblioteca.dto.libro;

import mx.edu.utez.biblioteca.model.Section;

public record BookResponse(
        Long id,
        String title,
        Section section,
        Integer yearPublication,

        Long idAuthor,
        String nameAuthor,
        Integer finePerDay
) {
}