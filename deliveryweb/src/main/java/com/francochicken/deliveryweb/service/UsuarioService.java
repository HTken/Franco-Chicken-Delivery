package com.francochicken.deliveryweb.service;

import com.francochicken.deliveryweb.model.Usuario;
import com.francochicken.deliveryweb.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    
    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    
    public Usuario iniciarSesion(String email, String password) {
        
        Usuario usuario = usuarioRepository.findByEmailAndPassword(email, password);
        
        if (usuario == null) {
            throw new RuntimeException("Credenciales incorrectas o usuario no existe");
        }
        return usuario; 
    }
}