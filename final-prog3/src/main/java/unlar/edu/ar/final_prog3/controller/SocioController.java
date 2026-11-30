package unlar.edu.ar.final_prog3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_prog3.dto.DepurarDnisRequestDTO;
import unlar.edu.ar.final_prog3.service.PrestamoService;

import java.util.Set;

@RestController
@RequestMapping("/api/socios")
public class SocioController {

    private final PrestamoService prestamoService;

    public SocioController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/depurar-duplicados")
    public ResponseEntity<Set<String>> depurarDuplicados(@RequestBody DepurarDnisRequestDTO request) {
        return ResponseEntity.ok(prestamoService.depurarDuplicados(request.getDnis()));
    }
}