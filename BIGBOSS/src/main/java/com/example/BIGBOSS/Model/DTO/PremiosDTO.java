package com.example.BIGBOSS.Model.DTO;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Date;

@ToString
@EqualsAndHashCode
@Getter
@Setter
public class PremiosDTO {
    private Long idPremio;
    private Long idPelicula;

    @NotBlank(message = "El nombre del premio es obligatorio")
    @Size(min = 3, message = "El minimo del nombre de premio es de 3")
    @Size(max = 30, message = "El maximo de el nombre de el premio es de 30")
    private String Nombre;


    @NotBlank(message = "este campo es obligatorio")
    private String Categoria;

    @NotBlank(message = "El anio es obligatorio")
    private Number anioPremio;

    @NotBlank(message = "El resultado es obligatorio")
    private String Resultado;

    @NotBlank(message = "La Fecha es obligatria")
    private Date FechaRegistro;
}
