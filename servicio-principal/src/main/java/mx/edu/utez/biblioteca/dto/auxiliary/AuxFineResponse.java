package mx.edu.utez.biblioteca.dto.auxiliary;

public record AuxFineResponse(
        String section,
        Integer daysLate,
        Integer finePerDay,
        Integer totalFine
) {}
