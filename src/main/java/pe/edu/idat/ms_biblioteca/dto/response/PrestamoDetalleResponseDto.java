package pe.edu.idat.ms_biblioteca.dto.response;

import lombok.*;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
//@Builder
public record PrestamoDetalleResponseDto(
        Long idDetalle,
        Long idLibro,
        String tituloLibro,
        Integer cantidad) {

}
