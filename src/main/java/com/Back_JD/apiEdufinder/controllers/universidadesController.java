package com.Back_JD.apiEdufinder.controllers;

import com.Back_JD.apiEdufinder.UniversidadesDTO;
import com.Back_JD.apiEdufinder.entities.Universidades;
import com.Back_JD.apiEdufinder.repositories.universidadesRepository;
import com.Back_JD.apiEdufinder.services.universidadesService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class universidadesController {

    @Autowired
    private universidadesService unis;

    @GetMapping("/univer")
    public List<UniversidadesDTO> getUniversidades(){

        return unis.listarUniversidades();
    }


}
