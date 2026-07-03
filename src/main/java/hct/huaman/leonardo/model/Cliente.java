package hct.huaman.leonardo.model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@AllArgsConstructor
@Data
@NoArgsConstructor
@Table("cliente")
public class Cliente {

    @Id
    @Column("id")
    private Long id;

    @Column("dni")
    private String dni;

    @Column("nombres")
    private String nombres;

    @Column("apellidos")
    private String apellidos;

    @Column("celular")
    private Integer celular;

    @Column("correo")
    private String correo;

    @Column("licencia")
    private String licencia;

    @Column("estado")
    private Boolean estado;


}
