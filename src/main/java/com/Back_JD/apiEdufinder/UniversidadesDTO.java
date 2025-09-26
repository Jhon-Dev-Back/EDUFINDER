package com.Back_JD.apiEdufinder;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.*;

import java.util.Date;


@Data   // genera getters, setters, equals, hashCode, toString automáticamente
@NoArgsConstructor
@AllArgsConstructor
public class UniversidadesDTO {
    private Integer id;
    private String nombreUniversidad;
    private String contactoEmail;
    private Date fechaRegistro;
    private String nombreCreador;
    private  Integer id_us;
    private String  nombreCiudad;
    private  Integer id_c;

}
