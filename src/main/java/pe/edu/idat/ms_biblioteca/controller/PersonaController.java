package pe.edu.idat.ms_biblioteca.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pe.edu.idat.ms_biblioteca.dto.request.PersonaRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.ApiResponse;
import pe.edu.idat.ms_biblioteca.dto.response.PersonaResponseDto;
import pe.edu.idat.ms_biblioteca.service.impl.PersonaService;

import java.util.List;

@Slf4j
@RequiredArgsConstructor
@RestController
@RequestMapping("/personas")
public class PersonaController {

    private final PersonaService personaService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<PersonaResponseDto>>> findAll() {
        return ResponseEntity.ok(ApiResponse.ok(personaService.findAll()));
    }

    @GetMapping("/{idPersona}")
    public ResponseEntity<ApiResponse<PersonaResponseDto>> findById(@PathVariable Long idPersona) {
        return ResponseEntity.ok(ApiResponse.ok(personaService.findById(idPersona)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<PersonaResponseDto>> create(@Valid @RequestBody PersonaRequestDto personaRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok("Se ha creado la persona", personaService.create(personaRequestDto)));
    }

    @PutMapping("/{idPersona}")
    public ResponseEntity<ApiResponse<PersonaResponseDto>> update(@PathVariable Long idPersona, @Valid @RequestBody PersonaRequestDto personaRequestDto) {
        return ResponseEntity.ok(ApiResponse.ok(personaService.update(idPersona, personaRequestDto)));
    }

    @DeleteMapping("/{idPersona}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long idPersona) {
        personaService.delete(idPersona);
        return ResponseEntity.ok(ApiResponse.ok("Persona eliminada correctamente", null));
    }
}
