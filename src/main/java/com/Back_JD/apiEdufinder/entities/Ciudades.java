package com.Back_JD.apiEdufinder.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "ciudades")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ciudades {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nombre;

    // Relaciones
    @OneToMany(mappedBy = "ciudadId", cascade = CascadeType.ALL)
    private List<Universidades> universidades;
}