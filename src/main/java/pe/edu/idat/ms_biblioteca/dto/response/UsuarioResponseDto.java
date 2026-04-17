package pe.edu.idat.ms_biblioteca.dto.response;

import java.time.LocalDate;
import java.util.Set;

public record UsuarioResponseDto(
        Long idUsuario,
        String username,
        String email,
        Integer estado,
        Long idPersona,
        Set<Long> idRoles)
{}