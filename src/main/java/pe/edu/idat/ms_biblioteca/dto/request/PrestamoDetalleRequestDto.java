package pe.edu.idat.ms_biblioteca.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrestamoDetalleRequestDto {

    @NotNull(message = "El libro es obligatorio")
    private Long idLibro;


}
