package mx.edu.utez.biblioteca.dto.auxiliary;

public record AuxFineRequest(
        String section,
        Integer daysLate
) {}
