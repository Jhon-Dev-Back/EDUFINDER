package com.Back_JD.apiEdufinder.entities;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "universidades")
@Data   // genera getters, setters, equals, hashCode, toString automáticamente
@NoArgsConstructor
@AllArgsConstructor
public class Universidades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_universidad", nullable = false, length = 150)
    private String nombreUniversidad;

    @Column(name = "contacto_email", length = 100)
    private String contactoEmail;

    @Column(name = "fecha_registro", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "creado_por", referencedColumnName = "id")
    @JsonIgnoreProperties({
            "contraseña",
            "universidades",
            "universidadesCollection",
            "resultadosTestCollection",
            "edad",
            "nombreUsuario",
            "nombres",
            "especialidadId",
            "fechaRegistro",
            "primerApellido",
            "segundoApellido",
            "numeroDocumento",

            "correoElectronico",
            "tipoDocumentoId",
            "rolId"
    })
    private Usuarios creadoPor;

    @ManyToOne
    @JoinColumn(name = "ciudad_id", referencedColumnName = "id")
    private Ciudades ciudadId;
}