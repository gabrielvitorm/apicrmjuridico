package br.com.crmjuridico.apicrmjuridico.repository;

import br.com.crmjuridico.apicrmjuridico.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UsuarioRepository extends JpaRepository <Usuario, Long> {
}
