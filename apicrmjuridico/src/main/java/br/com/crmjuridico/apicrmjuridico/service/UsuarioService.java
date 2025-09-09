package br.com.crmjuridico.apicrmjuridico.service;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;

public interface UsuarioService {

    public UsuarioResponseDTO createUsuario(UsuarioRequestDTO dto);
}
