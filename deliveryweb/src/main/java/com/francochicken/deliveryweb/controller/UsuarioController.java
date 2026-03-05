package com.francochicken.deliveryweb.controller;

import com.francochicken.deliveryweb.model.Usuario;
import com.francochicken.deliveryweb.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import com.francochicken.deliveryweb.dto.LoginRequest;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    
    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.registrarUsuario(usuario);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequest request) {
        return usuarioService.iniciarSesion(request.getEmail(), request.getPassword());
    }
}