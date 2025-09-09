package br.com.crmjuridico.apicrmjuridico.dtos;

import br.com.crmjuridico.apicrmjuridico.enums.Role;
import br.com.crmjuridico.apicrmjuridico.enums.StatusContaEnum;

public record UsuarioRequestDTO(
        String name,
        String email,
        String password,
        Role role,
        StatusContaEnum statusConta
) {
}
