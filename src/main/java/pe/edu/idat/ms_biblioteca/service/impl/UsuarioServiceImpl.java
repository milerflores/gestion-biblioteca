package pe.edu.idat.ms_biblioteca.service.impl;

import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import pe.edu.idat.ms_biblioteca.dto.request.UsuarioRequestDto;
import pe.edu.idat.ms_biblioteca.dto.response.UsuarioResponseDto;
import pe.edu.idat.ms_biblioteca.entity.Persona;
import pe.edu.idat.ms_biblioteca.entity.Rol;
import pe.edu.idat.ms_biblioteca.entity.Usuario;
import pe.edu.idat.ms_biblioteca.mapper.UsuarioMapper;
import pe.edu.idat.ms_biblioteca.repository.PersonaRepository;
import pe.edu.idat.ms_biblioteca.repository.RolRepository;
import pe.edu.idat.ms_biblioteca.repository.UsuarioRepository;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PersonaRepository personaRepository;
    private final RolRepository rolRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioResponseDto> findAll() {
        return usuarioMapper.toResponseList(usuarioRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public UsuarioResponseDto findById(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + idUsuario));
        return usuarioMapper.toResponse(usuario);
    }

    @Override
    @Transactional
    public UsuarioResponseDto create(UsuarioRequestDto usuarioRequestDto) {
        Persona persona = personaRepository.findById(usuarioRequestDto.getIdPersona())
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + usuarioRequestDto.getIdPersona()));

        Set<Rol> roles = usuarioRequestDto.getIdRoles().stream()
                .map(idRol -> rolRepository.findById(idRol)
                        .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + idRol)))
                .collect(Collectors.toSet());

        Usuario usuario = usuarioMapper.toEntity(usuarioRequestDto);
        usuario.setPersona(persona);
        usuario.setRoles(roles);

        log.info("Creando usuario: {}", usuarioRequestDto.getUsername());
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public UsuarioResponseDto update(Long idUsuario, UsuarioRequestDto usuarioRequestDto) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado con id: " + idUsuario));

        Persona persona = personaRepository.findById(usuarioRequestDto.getIdPersona())
                .orElseThrow(() -> new RuntimeException("Persona no encontrada con id: " + usuarioRequestDto.getIdPersona()));

        Set<Rol> roles = usuarioRequestDto.getIdRoles().stream()
                .map(idRol -> rolRepository.findById(idRol)
                        .orElseThrow(() -> new RuntimeException("Rol no encontrado con id: " + idRol)))
                .collect(Collectors.toSet());

        log.info("Actualizando usuario: {}", usuarioRequestDto.getUsername());
        usuario.setUsername(usuarioRequestDto.getUsername());
        usuario.setPassword(usuarioRequestDto.getPassword());
        usuario.setPersona(persona);
        usuario.setRoles(roles);
        return usuarioMapper.toResponse(usuarioRepository.save(usuario));
    }

    @Override
    @Transactional
    public void delete(Long idUsuario) {
        if (!usuarioRepository.existsById(idUsuario)) {
            throw new RuntimeException("Usuario no encontrado con id: " + idUsuario);
        }
        log.info("Eliminando usuario con id: {}", idUsuario);
        usuarioRepository.deleteById(idUsuario);
    }
}