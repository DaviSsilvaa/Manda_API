package com.manda_ui.controller;

import com.manda_ui.dto.LoginResponseDTO;
import com.manda_ui.model.Usuario;
import com.manda_ui.service.TokenService;
import com.manda_ui.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@RestController
@RequestMapping("/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService service;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/cadastrar")
    public ResponseEntity<Usuario> cadastrar(@RequestBody Usuario usuario) {
        Usuario novoUsuario = service.salvar(usuario);
        return ResponseEntity.ok(novoUsuario);
    }


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Usuario loginData) {
        Optional<Usuario> usuarioLogado = service.validarLogin(loginData.getEmail(), loginData.getSenha());

        
        if (usuarioLogado.isPresent()) {
            Usuario u = usuarioLogado.get();
            
            String token = tokenService.gerarToken(u); 

            LoginResponseDTO response = new LoginResponseDTO(
                u.getId(), 
                u.getNome(), 
                u.getEmail(), 
                u.getTipo().toString(), 
                token
            );
            
            return ResponseEntity.ok(response);
        }

        return ResponseEntity.status(401).body("Email ou senha inválidos");
    }
    
}
