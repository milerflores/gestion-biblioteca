package pe.edu.idat.ms_biblioteca.service.impl;


import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pe.edu.idat.ms_biblioteca.dto.request.PersonaRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.PersonaResponseDto;
import pe.edu.idat.ms_biblioteca.entity.Persona;
import pe.edu.idat.ms_biblioteca.mapper.PersonaMapper;
import pe.edu.idat.ms_biblioteca.repository.PersonaRepository;

import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PersonaServiceImpl implements PersonaService {

    private final PersonaRepository personaRepository;
    private final PersonaMapper personaMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PersonaResponseDto> findAll() {
        return personaMapper.toResponseList(personaRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public PersonaResponseDto findById(Long idPersona) {
        Persona persona = personaRepository.findById(idPersona)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + idPersona));
        return personaMapper.toResponse(persona);
    }

    @Override
    @Transactional
    public PersonaResponseDto create(PersonaRequestDto personaRequestDto) {
        log.info("Creando persona: {} {}", personaRequestDto.getNombre(), personaRequestDto.getApellidoPaterno());
        Persona persona = personaMapper.toEntity(personaRequestDto);
        persona.setCreadoPor("system");
        return personaMapper.toResponse(personaRepository.save(persona));
    }

    @Override
    @Transactional
    public PersonaResponseDto update(Long idPersona, PersonaRequestDto personaRequestDto) {
        Persona persona = personaRepository.findById(idPersona)
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + idPersona));
        log.info("Actualizando persona: {}", personaRequestDto);
        persona.setNombre(personaRequestDto.getNombre());
        persona.setApellidoPaterno(personaRequestDto.getApellidoPaterno());
        persona.setApellidoMaterno(personaRequestDto.getApellidoMaterno());
        persona.setCorreo(personaRequestDto.getCorreo());
        persona.setModificadoPor("system");
        persona.setFechaModificacion(LocalDate.now());
        return personaMapper.toResponse(personaRepository.save(persona));
    }

    @Override
    @Transactional
    public void delete(Long idPersona) {
        if (!personaRepository.existsById(idPersona)) {
            throw new RuntimeException("Persona no encontrada con id: " + idPersona);
        }
        log.info("Eliminando persona con id: {}", idPersona);
        personaRepository.deleteById(idPersona);
    }
}
