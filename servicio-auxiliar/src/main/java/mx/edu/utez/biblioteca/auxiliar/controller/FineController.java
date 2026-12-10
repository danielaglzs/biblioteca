package mx.edu.utez.biblioteca.auxiliar.controller;

import jakarta.validation.Valid;
import mx.edu.utez.biblioteca.auxiliar.dto.FineRequest;
import mx.edu.utez.biblioteca.auxiliar.dto.FineResponse;
import mx.edu.utez.biblioteca.auxiliar.service.FineService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/fines")
public class FineController {

    private final FineService fineService;

    public FineController(FineService fineService) {
        this.fineService = fineService;
    }

    @PostMapping("/calculate")
    public ResponseEntity<FineResponse> calculate(
            @Valid @RequestBody FineRequest request) {

        FineResponse response = fineService.calculate(request);

        return ResponseEntity.ok(response);
    }
}
