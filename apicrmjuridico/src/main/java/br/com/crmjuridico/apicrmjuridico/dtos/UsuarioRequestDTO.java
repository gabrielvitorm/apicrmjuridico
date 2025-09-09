package br.com.crmjuridico.apicrmjuridico.dtos;

import br.com.crmjuridico.apicrmjuridico.enums.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioRequestDTO(
        @NotBlank(message = "Nome é obrigatório")
        @Size(max = 250)
        String name,

        @Email(message = "Email inválido")
        String email,

        @NotBlank(message = "Senha é obrigatório")
        String password,

        @NotNull(message = "Role é obrigatório")
        Role role
) {
}
