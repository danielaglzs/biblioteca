package mx.edu.utez.biblioteca.auxiliar.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record FineRequest(

        @NotBlank(message = "La sección es obligatoria")
        String section,

        @NotNull(message = "Los días de retraso son obligatorios")
        @PositiveOrZero(message = "Los días de retraso no pueden ser negativos")
        Integer daysLate

) {}
