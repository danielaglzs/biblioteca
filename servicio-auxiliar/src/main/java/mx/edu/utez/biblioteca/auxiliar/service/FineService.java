package mx.edu.utez.biblioteca.auxiliar.service;

import mx.edu.utez.biblioteca.auxiliar.dto.FineRequest;
import mx.edu.utez.biblioteca.auxiliar.dto.FineResponse;
import mx.edu.utez.biblioteca.auxiliar.enums.Section;
import org.springframework.stereotype.Service;

@Service
public class FineService {


    public FineResponse calculate(FineRequest request) {

        Section section;

        try {
            section = Section.valueOf(
                    request.section().trim().toUpperCase()
            );
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException(
                    "La sección indicada no es válida"
            );
        }

        int finePerDay = switch (section) {
            case INFANTIL -> 4;
            case LITERATURA -> 5;
            case JUVENIL -> 8;
            case TECNOLOGIA -> 10;
        };

        int totalFine = finePerDay * request.daysLate();

        return new FineResponse(
                section.name(),
                request.daysLate(),
                finePerDay,
                totalFine
        );
    }

}
