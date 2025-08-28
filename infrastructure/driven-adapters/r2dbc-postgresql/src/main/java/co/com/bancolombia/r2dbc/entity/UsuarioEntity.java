package co.com.bancolombia.r2dbc.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Transient;
import org.springframework.data.domain.Persistable;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table("usuarios")
public class UsuarioEntity implements Persistable<String> {
    @Id
    private String id;
    
    @Transient
    private boolean isNew = true;
    
    @Override
    public boolean isNew() {
        return isNew;
    }
    
    @Column("nombres")
    private String nombres;
    
    @Column("apellidos")
    private String apellidos;
    
    @Column("fecha_nacimiento")
    private LocalDate fechaNacimiento;
    
    @Column("direccion")
    private String direccion;
    
    @Column("telefono")
    private String telefono;
    
    @Column("correo_electronico")
    private String correoElectronico;
    
    @Column("salario_base")
    private BigDecimal salarioBase;
}