package pe.edu.idat.ms_biblioteca.service.impl;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.idat.ms_biblioteca.dto.request.PrestamoRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.PrestamoResponseDto;
import pe.edu.idat.ms_biblioteca.entity.*;
import pe.edu.idat.ms_biblioteca.mapper.PrestamoMapper;
import pe.edu.idat.ms_biblioteca.repository.LibroRepository;
import pe.edu.idat.ms_biblioteca.repository.PersonaRepository;
import pe.edu.idat.ms_biblioteca.repository.PrestamoRepository;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class PrestamoServiceImpl implements PrestamoService {

    private final PrestamoRepository prestamoRepository;
    private final PersonaRepository personaRepository;
    private final LibroRepository libroRepository;
    private final PrestamoMapper prestamoMapper;

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDto> findAll() {
        return prestamoMapper.toResponseList(prestamoRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public PrestamoResponseDto findById(Long idPrestamo) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + idPrestamo));
        return prestamoMapper.toResponse(prestamo);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PrestamoResponseDto> findByPersona(Long idPersona) {
        return prestamoMapper.toResponseList(prestamoRepository.findByPersona_IdPersona(idPersona));
    }

    @Override
    @Transactional
    public PrestamoResponseDto create(PrestamoRequestDto prestamoRequestDto) {
        log.info("Creando préstamo para persona: {}", prestamoRequestDto.getIdPersona());
        Persona persona = personaRepository.findById(prestamoRequestDto.getIdPersona())
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + prestamoRequestDto.getIdPersona()));

        Prestamo prestamo = new Prestamo();
        prestamo.setPersona(persona);
        prestamo.setFechaPrestamo(prestamoRequestDto.getFechaPrestamo());
        prestamo.setFechaDevolucion(prestamoRequestDto.getFechaDevolucion());

        List<PrestamoDetalle> detalles = prestamoRequestDto.getDetalles().stream()
                .map(detalleDto -> {
                    Libro libro = libroRepository.findById(detalleDto.getIdLibro())
                            .orElseThrow(() -> new RuntimeException("Libro no encontrado con id: " + detalleDto.getIdLibro()));
                    PrestamoDetalle detalle = new PrestamoDetalle();
                    detalle.setLibro(libro);
                    detalle.setPrestamo(prestamo);
                    return detalle;
                }).toList();

        prestamo.setDetalles(detalles);
        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    @Override
    @Transactional
    public PrestamoResponseDto update(Long idPrestamo, PrestamoRequestDto prestamoRequestDto) {
        Prestamo prestamo = prestamoRepository.findById(idPrestamo)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado con id: " + idPrestamo));
        log.info("Actualizando préstamo: {}", idPrestamo);
        prestamo.setFechaDevolucion(prestamoRequestDto.getFechaDevolucion());
        return prestamoMapper.toResponse(prestamoRepository.save(prestamo));
    }

    @Override
    @Transactional
    public void delete(Long idPrestamo) {
        if (!prestamoRepository.existsById(idPrestamo)) {
            throw new RuntimeException("Préstamo no encontrado con id: " + idPrestamo);
        }
        log.info("Eliminando préstamo con id: {}", idPrestamo);
        prestamoRepository.deleteById(idPrestamo);
    }
}