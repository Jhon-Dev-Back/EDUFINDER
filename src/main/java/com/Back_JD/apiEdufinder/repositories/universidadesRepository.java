package com.Back_JD.apiEdufinder.repositories;

import com.Back_JD.apiEdufinder.UniversidadesDTO;
import com.Back_JD.apiEdufinder.entities.Universidades;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface universidadesRepository extends JpaRepository<Universidades, Integer> {

    @Query("SELECT new com.Back_JD.apiEdufinder.UniversidadesDTO(" +
            "u.id, u.nombreUniversidad, u.contactoEmail, u.fechaRegistro, " +
            "u.creadoPor.nombres, u.creadoPor.id, u.ciudadId.nombre, u.ciudadId.id) " +
            "FROM Universidades u")
    List<UniversidadesDTO> findAllDTO();
}
