package co.com.bancolombia.r2dbc;

import co.com.bancolombia.model.usuario.Usuario;
import co.com.bancolombia.model.usuario.gateways.UsuarioRepository;
import co.com.bancolombia.r2dbc.entity.UsuarioEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Mono;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {
    
    private final UsuarioReactiveRepository repository;
    
    @Override
    @Transactional
    public Mono<Usuario> save(Usuario usuario) {
        System.out.println("Guardando usuario en base de datos: " + usuario.getId());
        return repository.save(mapToEntity(usuario))
                .map(this::mapToDomain)
                .doOnSuccess(saved -> System.out.println("Usuario guardado exitosamente: " + saved.getId()))
                .doOnError(error -> System.out.println("Error al guardar usuario: " + error.getMessage()));
    }
    
    @Override
    public Mono<Boolean> existsByCorreoElectronico(String correoElectronico) {
        System.out.println("Verificando existencia de correo: " + correoElectronico);
        return repository.existsByCorreoElectronico(correoElectronico);
    }
    
    private UsuarioEntity mapToEntity(Usuario usuario) {
        return UsuarioEntity.builder()
                .id(usuario.getId())
                .nombres(usuario.getNombres())
                .apellidos(usuario.getApellidos())
                .fechaNacimiento(usuario.getFechaNacimiento())
                .direccion(usuario.getDireccion())
                .telefono(usuario.getTelefono())
                .correoElectronico(usuario.getCorreoElectronico())
                .salarioBase(usuario.getSalarioBase())
                .isNew(true)
                .build();
    }
    
    private Usuario mapToDomain(UsuarioEntity entity) {
        return Usuario.builder()
                .id(entity.getId())
                .nombres(entity.getNombres())
                .apellidos(entity.getApellidos())
                .fechaNacimiento(entity.getFechaNacimiento())
                .direccion(entity.getDireccion())
                .telefono(entity.getTelefono())
                .correoElectronico(entity.getCorreoElectronico())
                .salarioBase(entity.getSalarioBase())
                .build();
    }
}