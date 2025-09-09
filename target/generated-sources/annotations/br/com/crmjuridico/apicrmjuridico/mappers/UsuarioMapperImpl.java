package br.com.crmjuridico.apicrmjuridico.mappers;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;
import br.com.crmjuridico.apicrmjuridico.enums.Role;
import br.com.crmjuridico.apicrmjuridico.enums.StatusContaEnum;
import br.com.crmjuridico.apicrmjuridico.model.Usuario;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-09T14:55:49-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 17.0.14 (Amazon.com Inc.)"
)
@Component
public class UsuarioMapperImpl implements UsuarioMapper {

    @Override
    public Usuario toEntity(UsuarioRequestDTO dto) {
        if ( dto == null ) {
            return null;
        }

        Usuario usuario = new Usuario();

        usuario.setName( dto.name() );
        usuario.setEmail( dto.email() );
        usuario.setPassword( dto.password() );
        usuario.setRole( dto.role() );

        return usuario;
    }

    @Override
    public UsuarioResponseDTO toDTO(Usuario usuario) {
        if ( usuario == null ) {
            return null;
        }

        Long id = null;
        String name = null;
        String email = null;
        String password = null;
        Role role = null;

        id = usuario.getId();
        name = usuario.getName();
        email = usuario.getEmail();
        password = usuario.getPassword();
        role = usuario.getRole();

        StatusContaEnum statusConta = null;

        UsuarioResponseDTO usuarioResponseDTO = new UsuarioResponseDTO( id, name, email, password, role, statusConta );

        return usuarioResponseDTO;
    }
}
