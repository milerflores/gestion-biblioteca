package pe.edu.idat.ms_biblioteca.dto.request;

import jakarta.validation.constraints.*;
import lombok.*;

import java.util.Set;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UsuarioRequestDto {

    @NotBlank(message = "El username es obligatorio")
    @Size(max = 20, message = "El username no debe superar los 20 caracteres")
    private String username;

    @NotBlank(message = "El password es obligatorio")
    private String password;

    @NotNull(message = "La persona es obligatoria")
    private Long idPersona;

    @NotEmpty(message = "Debe asignar al menos un rol")
    private Set<Long> idRoles;
}