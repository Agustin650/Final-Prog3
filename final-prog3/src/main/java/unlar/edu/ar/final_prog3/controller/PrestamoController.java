package unlar.edu.ar.final_prog3.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import unlar.edu.ar.final_prog3.dto.DevolucionRequestDTO;
import unlar.edu.ar.final_prog3.dto.PrestamoRequestDTO;
import unlar.edu.ar.final_prog3.service.PrestamoService;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestar")
    public ResponseEntity<String> prestar(@RequestBody PrestamoRequestDTO request) {
        try {
            return ResponseEntity.ok(prestamoService.prestarMaterial(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/devolver")
    public ResponseEntity<String> devolver(@RequestBody DevolucionRequestDTO request) {
        try {
            return ResponseEntity.ok(prestamoService.devolverMaterial(request));
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}