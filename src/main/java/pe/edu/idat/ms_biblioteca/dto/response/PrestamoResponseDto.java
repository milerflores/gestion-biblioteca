package pe.edu.idat.ms_biblioteca.dto.response;

import lombok.*;

import java.time.LocalDate;
import java.util.List;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
public record PrestamoResponseDto(
        Long idPrestamo,
        Long idPersona,
        LocalDate fechaPrestamo,
        LocalDate fechaDevolucion,
        Integer estado,
        List<PrestamoDetalleResponseDto> detalles)
{}