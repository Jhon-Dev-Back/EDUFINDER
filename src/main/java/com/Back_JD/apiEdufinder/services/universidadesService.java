package com.Back_JD.apiEdufinder.services;

import com.Back_JD.apiEdufinder.UniversidadesDTO;
import com.Back_JD.apiEdufinder.entities.Universidades;
import com.Back_JD.apiEdufinder.repositories.universidadesRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class universidadesService {


    @Autowired
    private universidadesRepository  uniRpo;

    public List<UniversidadesDTO> listarUniversidades(){
        return uniRpo.findAllDTO();
    }
}
