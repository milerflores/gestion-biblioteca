package pe.edu.idat.ms_biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.ms_biblioteca.dto.request.PrestamoRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.ApiResponse;
import pe.edu.idat.ms_biblioteca.dto.response.PrestamoResponseDto;
import pe.edu.idat.ms_biblioteca.service.impl.PrestamoService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/prestamos")
public class PrestamoController {

    private final PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PrestamoResponseDto>>> findAll() {
        return ResponseEntity.ok(ApiResponse.ok(prestamoService.findAll()));
    }

    @GetMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> findById(@PathVariable Long idPrestamo) {
        return ResponseEntity.ok(ApiResponse.ok(prestamoService.findById(idPrestamo)));
    }

    @GetMapping("/persona/{idPersona}")
    public ResponseEntity<ApiResponse<List<PrestamoResponseDto>>> findByPersona(@PathVariable Long idPersona) {
        return ResponseEntity.ok(ApiResponse.ok(prestamoService.findByPersona(idPersona)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> create(@Valid @RequestBody PrestamoRequestDto prestamoRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Se ha creado el préstamo", prestamoService.create(prestamoRequestDto)));
    }

    @PutMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<PrestamoResponseDto>> update(@PathVariable Long idPrestamo, @Valid @RequestBody PrestamoRequestDto prestamoRequestDto) {
        return ResponseEntity.ok(ApiResponse.ok(prestamoService.update(idPrestamo, prestamoRequestDto)));
    }

    @DeleteMapping("/{idPrestamo}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idPrestamo) {
        prestamoService.delete(idPrestamo);
        return ResponseEntity.ok(ApiResponse.ok("Préstamo eliminado correctamente", null));
    }
}