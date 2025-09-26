package com.Back_JD.apiEdufinder.entities;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "usuarios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuarios {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombres;

    @Column(name = "primer_apellido", nullable = false, length = 50)
    private String primerApellido;

    @Column(name = "segundo_apellido", length = 50)
    private String segundoApellido;

    @Column(name = "numero_documento", nullable = false, length = 30)
    private String numeroDocumento;

    private Integer edad;

    @Column(name = "correo_electronico", nullable = false, length = 100)
    private String correoElectronico;

    @Column(name = "nombre_usuario", nullable = false, length = 50)
    private String nombreUsuario;

    @Column(name = "contraseña", nullable = false, length = 255)
    private String contraseña;

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "fecha_registro", nullable = false)
    private Date fechaRegistro;


    @ManyToOne(optional = false)
    @JoinColumn(name = "tipo_documento_id", referencedColumnName = "id")
    private TiposDocumento tipoDocumento;

    @ManyToOne(optional = false)
    @JoinColumn(name = "rol_id", referencedColumnName = "id")
    private Roles rol;

    @ManyToOne
    @JoinColumn(name = "especialidad_id", referencedColumnName = "id")
    private Especialidades especialidad;
}