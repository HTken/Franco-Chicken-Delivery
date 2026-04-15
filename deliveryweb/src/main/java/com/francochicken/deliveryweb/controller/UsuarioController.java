package com.francochicken.deliveryweb.controller;

import com.francochicken.deliveryweb.model.Usuario;
import com.francochicken.deliveryweb.service.UsuarioService;
import com.francochicken.deliveryweb.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import com.francochicken.deliveryweb.dto.LoginRequest;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    @Autowired
    private EmailService emailService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    private Map<String, String> codigosRecuperacion = new HashMap<>();

    @PostMapping
    public Usuario crearUsuario(@RequestBody Usuario usuario) {
        return usuarioService.registrarUsuario(usuario);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody LoginRequest request) {
        return usuarioService.iniciarSesion(request.getEmail(), request.getPassword());
    }

    @PutMapping("/{id}")
    public Usuario actualizarUsuario(@PathVariable Long id, @RequestBody Usuario usuarioActualizado) {
        return usuarioService.actualizarUsuario(id, usuarioActualizado);
    }

    @GetMapping
    public List<Usuario> listarUsuarios() {
        return usuarioService.obtenerTodos();
    }

    @DeleteMapping("/{id}")
    public void eliminarUsuario(@PathVariable Long id) {
        usuarioService.eliminarUsuario(id);
    }

    @GetMapping("/por-email")
    public Usuario obtenerPorEmail(@RequestParam String email) {
        return usuarioService.obtenerUsuarioPorEmail(email);
    }

    @PostMapping("/solicitar-recuperacion")
    public ResponseEntity<?> solicitarRecuperacion(@RequestParam String email) {
        Usuario usuario = usuarioService.obtenerUsuarioPorEmail(email);
        if (usuario == null) {
            return ResponseEntity.badRequest().body("No encontramos ninguna cuenta con ese correo.");
        }

        String codigo = String.format("%06d", new Random().nextInt(999999));
        codigosRecuperacion.put(email, codigo);

        String asunto = "Código de Recuperación - Franco Chicken";
        String texto = "Hola " + usuario.getNombre() + ",\n\n"
                + "Tu código de 6 dígitos para recuperar tu contraseña es: " + codigo + "\n\n"
                + "Ingresa este código en la página para crear tu nueva contraseña.\n\n"
                + "Si no solicitaste este cambio, puedes ignorar este mensaje.";
        
        emailService.enviarCorreo(email, asunto, texto);

        return ResponseEntity.ok("Código enviado al correo");
    }

    @PutMapping("/restablecer-password")
    public ResponseEntity<?> restablecerPassword(@RequestBody Map<String, String> request) {
        String email = request.get("email");
        String codigo = request.get("codigo");
        String nuevaPassword = request.get("nuevaPassword");

        String codigoGuardado = codigosRecuperacion.get(email);
        if (codigoGuardado == null || !codigoGuardado.equals(codigo)) {
            return ResponseEntity.badRequest().body("El código es incorrecto o ha expirado.");
        }

        usuarioService.restablecerPassword(email, nuevaPassword);

        codigosRecuperacion.remove(email);

        return ResponseEntity.ok("Contraseña actualizada con éxito");
    }
    
}