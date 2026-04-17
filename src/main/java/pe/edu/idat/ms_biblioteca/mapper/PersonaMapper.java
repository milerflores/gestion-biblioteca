package pe.edu.idat.ms_biblioteca.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import pe.edu.idat.ms_biblioteca.dto.request.PersonaRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.PersonaResponseDto;
import pe.edu.idat.ms_biblioteca.entity.Persona;

import java.util.List;

@Mapper(componentModel = "spring")
public interface PersonaMapper {

    @Mapping(target = "idPersona", ignore = true)
    @Mapping(target = "estado", ignore = true)
    @Mapping(target = "fechaCreacion", ignore = true)
    @Mapping(target = "fechaModificacion", ignore = true)
    @Mapping(target = "creadoPor", ignore = true)
    @Mapping(target = "modificadoPor", ignore = true)
    @Mapping(target = "usuario", ignore = true)
    @Mapping(target = "prestamos", ignore = true)
    Persona toEntity(PersonaRequestDto personaRequestDto);

    PersonaResponseDto toResponse(Persona persona);

    List<PersonaResponseDto> toResponseList(List<Persona> personas);
}
