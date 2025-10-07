package com.example.BIGBOSS.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.util.Date;

@Entity
@Table(name = "PREMIOS")
@Getter
@Setter
@ToString
@EqualsAndHashCode
public class PremiosEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "SEQ_PREMIOS")
    @SequenceGenerator(name = "SEQ_PREMIOS",sequenceName = "SEQ_PREMIOS",allocationSize = 1)

    @Column(name = "ID_PREMIO")
    private Long idPremios;

    @Column(name = "ID_PELICULA")
    private Long idPeliculas;

    @Column(name = "NOMBRE_PREMIO")
    private String NombrePremios;

    @Column(name = "CATEGORIA")
    private String CategoriaPremios;

    @Column(name = "ANO_PREMIO")
    private Number aniodelPremio;

    @Column(name = "RESULTADO")
    private String Resultadopremio;

    @Column(name = "FECHA_REGISTRO")
    private Date FechaRegistroPremios;
}
