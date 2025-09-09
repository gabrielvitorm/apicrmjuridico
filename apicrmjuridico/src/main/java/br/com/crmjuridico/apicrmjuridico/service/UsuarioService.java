package br.com.crmjuridico.apicrmjuridico.service;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;

import java.util.List;

public interface UsuarioService {

    public UsuarioResponseDTO createUsuario(UsuarioRequestDTO dto);

    List<UsuarioResponseDTO> listarUsuarios();

    UsuarioResponseDTO listarUsuarioPorId(Long id);

    UsuarioResponseDTO atualizarUsuario (Long id, UsuarioRequestDTO dto);

    void deletarUsuario(Long id);
}
