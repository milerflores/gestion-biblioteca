package pe.edu.idat.ms_biblioteca.dto.response;

import java.time.LocalDate;

public record PersonaResponseDto(
        Long idPersona,
        String nombre,
        String apellidoPaterno,
        String apellidoMaterno,
        String correo,
        Integer estado,
        LocalDate fechaCreacion,
        LocalDate fechaModificacion)
{}
