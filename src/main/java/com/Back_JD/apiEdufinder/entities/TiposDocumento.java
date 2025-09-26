package com.Back_JD.apiEdufinder.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "tipos_documento")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TiposDocumento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 5)
    private String codigo;

    @Column(nullable = false, length = 50)
    private String descripcion;

    // Relación con usuarios
    @OneToMany(mappedBy = "tipoDocumento", cascade = CascadeType.ALL)
    private List<Usuarios> usuarios;
}