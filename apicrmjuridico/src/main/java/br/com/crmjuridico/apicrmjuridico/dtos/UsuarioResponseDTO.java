package br.com.crmjuridico.apicrmjuridico.dtos;

import br.com.crmjuridico.apicrmjuridico.enums.Role;
import br.com.crmjuridico.apicrmjuridico.enums.StatusContaEnum;

public record UsuarioResponseDTO(
        Long id,
        String nome,
        String email,
        Role role,
        StatusContaEnum statusConta
) {
}
