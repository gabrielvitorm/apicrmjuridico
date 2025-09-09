package br.com.crmjuridico.apicrmjuridico.service;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;
import br.com.crmjuridico.apicrmjuridico.enums.StatusContaEnum;
import br.com.crmjuridico.apicrmjuridico.mappers.UsuarioMapper;
import br.com.crmjuridico.apicrmjuridico.model.Usuario;
import br.com.crmjuridico.apicrmjuridico.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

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
}
