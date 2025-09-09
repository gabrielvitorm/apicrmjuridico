package br.com.crmjuridico.apicrmjuridico.controller;

import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioRequestDTO;
import br.com.crmjuridico.apicrmjuridico.dtos.UsuarioResponseDTO;
import br.com.crmjuridico.apicrmjuridico.service.UsuarioServiceImpl;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioServiceImpl usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioResponseDTO> criarUsuario(@Valid @RequestBody UsuarioRequestDTO dto){
        return ResponseEntity.status(201).body(usuarioService.createUsuario(dto));
    }
}
