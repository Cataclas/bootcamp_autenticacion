package co.com.bancolombia.usecase.usuario;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.UUID;

@RequiredArgsConstructor
public class RegistrarUsuarioUseCase {
    
    private final UsuarioRepository usuarioRepository;
    
    public Mono<Usuario> registrarUsuario(Usuario usuario) {
        System.out.println("Iniciando registro de usuario con correo: " + usuario.getCorreoElectronico());
        
        return validarDatos(usuario)
                .then(usuarioRepository.existsByCorreoElectronico(usuario.getCorreoElectronico()))
                .flatMap(existe -> {
                    if (existe) {
                        System.out.println("Intento de registro con correo ya existente: " + usuario.getCorreoElectronico());
                        return Mono.error(new IllegalArgumentException("El correo electrónico ya está registrado"));
                    }
                    return guardarUsuario(usuario);
                });
    }
    
    private Mono<Void> validarDatos(Usuario usuario) {
        return Mono.fromRunnable(() -> {
            if (usuario.getNombres() == null || usuario.getNombres().trim().isEmpty()) {
                throw new IllegalArgumentException("Los nombres son obligatorios");
            }
            if (usuario.getApellidos() == null || usuario.getApellidos().trim().isEmpty()) {
                throw new IllegalArgumentException("Los apellidos son obligatorios");
            }
            if (usuario.getCorreoElectronico() == null || usuario.getCorreoElectronico().trim().isEmpty()) {
                throw new IllegalArgumentException("El correo electrónico es obligatorio");
            }
            if (!isValidEmail(usuario.getCorreoElectronico())) {
                throw new IllegalArgumentException("El formato del correo electrónico no es válido");
            }
            if (usuario.getSalarioBase() == null) {
                throw new IllegalArgumentException("El salario base es obligatorio");
            }
            if (usuario.getSalarioBase().compareTo(BigDecimal.ZERO) <= 0 || 
                usuario.getSalarioBase().compareTo(new BigDecimal("15000000")) > 0) {
                throw new IllegalArgumentException("El salario base debe estar entre 0 y 15,000,000");
            }
        });
    }
    
    private Mono<Usuario> guardarUsuario(Usuario usuario) {
        usuario.setId(UUID.randomUUID().toString());
        System.out.println("Guardando usuario con ID: " + usuario.getId());
        
        return usuarioRepository.save(usuario)
                .doOnSuccess(usuarioGuardado -> 
                    System.out.println("Usuario registrado exitosamente con ID: " + usuarioGuardado.getId()))
                .doOnError(error -> 
                    System.out.println("Error al guardar usuario: " + error.getMessage()));
    }
    
    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }
}