package br.com.crmjuridico.apicrmjuridico.service;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;
import br.com.crmjuridico.apicrmjuridico.enums.Role;
import br.com.crmjuridico.apicrmjuridico.enums.StatusContaEnum;
import br.com.crmjuridico.apicrmjuridico.mappers.UsuarioMapper;
import br.com.crmjuridico.apicrmjuridico.model.Usuario;
import br.com.crmjuridico.apicrmjuridico.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService{

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    public UsuarioResponseDTO createUsuario(UsuarioRequestDTO dto) {
        Usuario usuario = usuarioMapper.toEntity(dto);

        usuario.setStatusContaEnum(StatusContaEnum.ATIVADO);

        return usuarioMapper.toDTO(usuarioRepository.save(usuario));
    }

    @Override
    public List<UsuarioResponseDTO> listarUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(usuarioMapper::toDTO)
                .toList();
    }

    @Override
    public UsuarioResponseDTO listarUsuarioPorId(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Usuário não encontrado!"));

        return usuarioMapper.toDTO(usuario);
    }

    @Transactional
    @Override
    public UsuarioResponseDTO atualizarUsuario(Long id, UsuarioRequestDTO dto) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Usuário não encontrado"));

        usuario.setName(dto.name());
        usuario.setEmail(dto.email());
        usuario.setPassword(dto.password());

        usuarioRepository.save(usuario);

        return usuarioMapper.toDTO(usuario);
    }

    @Transactional
    @Override
    public void deletarUsuario(Long id) {
        if (!usuarioRepository.existsById(id)){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,
                    "Usuário não encontrado");
        }

        Optional<Usuario> usuario = usuarioRepository.findById(id);

        usuario.get().setRole(Role.ADMIN);
    }
}
