package pe.edu.idat.ms_biblioteca.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "tm_persona")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Persona {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_tm_persona")
    @SequenceGenerator(name = "seq_tm_persona", sequenceName = "seq_tm_persona", allocationSize = 1)
    @Column(name = "nidpersona")
    private Long idPersona;

    @Column(name = "snombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "sapellido_paterno", nullable = false, length = 30)
    private String apellidoPaterno;

    @Column(name = "sapellido_materno", nullable = false, length = 30)
    private String apellidoMaterno;

    @Column(name = "scorreo", nullable = false, unique = true, length = 60)
    private String correo;

    @Column(name = "screado_por", length = 50)
    private String creadoPor;

    @Column(name = "dfecha_creacion")
    private LocalDate fechaCreacion;

    @Column(name = "smodificado_por", length = 50)
    private String modificadoPor;

    @Column(name = "dfecha_modificacion")
    private LocalDate fechaModificacion;

    @Column(name = "nestado", nullable = false)
    private Integer estado;

    @OneToOne(mappedBy = "persona", fetch = FetchType.LAZY)
    private Usuario usuario;

    @OneToMany(mappedBy = "persona", fetch = FetchType.LAZY)
    private List<Prestamo> prestamos;

    @PrePersist
    public void prePersist() {
        if (this.estado == null) {
            this.estado = 1;
        }
        if (this.fechaCreacion == null) {
            this.fechaCreacion = LocalDate.now();
        }
    }
}
