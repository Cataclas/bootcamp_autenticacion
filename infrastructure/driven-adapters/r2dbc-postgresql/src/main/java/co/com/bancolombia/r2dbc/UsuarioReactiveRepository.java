package co.com.bancolombia.r2dbc;

import co.com.bancolombia.r2dbc.entity.UsuarioEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface UsuarioReactiveRepository extends ReactiveCrudRepository<UsuarioEntity, String> {
    Mono<Boolean> existsByCorreoElectronico(String correoElectronico);
}