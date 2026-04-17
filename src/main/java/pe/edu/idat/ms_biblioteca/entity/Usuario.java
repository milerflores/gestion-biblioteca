package pe.edu.idat.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;
import pe.edu.idat.ms_biblioteca.entity.Persona;
import pe.edu.idat.ms_biblioteca.entity.Rol;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "tm_usuario")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tm_usuario")
    @SequenceGenerator(name = "seq_tm_usuario", sequenceName = "seq_tm_usuario", allocationSize = 1)
    @Column(name = "nidusuario")
    private Long idUsuario;

    @Column(name = "susername", nullable = false, unique = true, length = 20)
    private String username;

    @Column(name = "spassword", nullable = false, length = 255)
    private String password;

    @Column(name = "semail", nullable = false,  length = 60)
    private String email;

    @Column(name = "nestado", nullable = false)
    private Integer estado;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "nidpersona", nullable = false)
    private Persona persona;

    @ManyToMany(fetch = FetchType.EAGER)
    @JoinTable(
            name = "tt_usuario_rol",
            joinColumns = @JoinColumn(name = "nidusuario"),
            inverseJoinColumns = @JoinColumn(name = "nidrol")
    )
    @Builder.Default
    private Set<Rol> roles = new HashSet<>();

    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
    }
}