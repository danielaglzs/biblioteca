package mx.edu.utez.biblioteca.auxiliar.dto;

public record FineResponse(
        String section,
        Integer daysLate,
        Integer finePerDay,
        Integer totalFine
) {}
