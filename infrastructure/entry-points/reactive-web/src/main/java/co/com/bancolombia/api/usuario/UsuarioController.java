package co.com.bancolombia.api.usuario;

import co.com.bancolombia.api.usuario.dto.UsuarioRequestDTO;
import co.com.bancolombia.api.usuario.dto.UsuarioResponseDTO;
import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.usecase.usuario.RegistrarUsuarioUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/usuarios")
@RequiredArgsConstructor
public class UsuarioController {
    
    private final RegistrarUsuarioUseCase registrarUsuarioUseCase;
    
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Mono<UsuarioResponseDTO> registrarUsuario(@RequestBody UsuarioRequestDTO request) {
        System.out.println("Recibida solicitud de registro de usuario con correo: " + request.getCorreoElectronico());
        
        return registrarUsuarioUseCase.registrarUsuario(mapToUsuario(request))
                .map(this::mapToResponse);
    }
    
    private Usuario mapToUsuario(UsuarioRequestDTO request) {
        return Usuario.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .fechaNacimiento(request.getFechaNacimiento())
                .direccion(request.getDireccion())
                .telefono(request.getTelefono())
                .correoElectronico(request.getCorreoElectronico())
                .salarioBase(request.getSalarioBase())
                .build();
    }
    
    private UsuarioResponseDTO mapToResponse(Usuario usuario) {
        return UsuarioResponseDTO.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .correoElectronico(usuario.getCorreoElectronico())
                .build();
    }
}