package pe.edu.idat.ms_biblioteca.service.impl;

import pe.edu.idat.ms_biblioteca.dto.request.PersonaRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.PersonaResponseDto;

import java.util.List;

public interface PersonaService {
    List<PersonaResponseDto> findAll();
    PersonaResponseDto findById(Long idPersona);
    PersonaResponseDto create(PersonaRequestDto personaRequestDto);
    PersonaResponseDto update(Long idPersona, PersonaRequestDto personaRequestDto);
    void delete(Long idPersona);
}
