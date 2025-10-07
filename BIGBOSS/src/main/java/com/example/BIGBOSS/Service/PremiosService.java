package com.example.BIGBOSS.Service;


import com.example.BIGBOSS.Entity.PremiosEntity;
import com.example.BIGBOSS.Model.DTO.PremiosDTO;
import com.example.BIGBOSS.Repository.RepositoryPremios;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Slf4j

@Service
public class PremiosService
{

    /*Obtener*/
    @Autowired
    private RepositoryPremios repositorio;
    public List<PremiosDTO> obtnertodo()
    {
        List<PremiosEntity> prov = repositorio.findAll();
        return prov.stream()
                .map(this::convertirDto)
                .collect(Collectors.toList());
    }

    /*ConvertirDto*/

    private PremiosDTO convertirDto(PremiosEntity entity) {

        PremiosDTO dto =  new PremiosDTO();
        dto.setIdPremio(entity.getIdPremios());
        dto.setIdPelicula(entity.getIdPeliculas());
        dto.setNombre(entity.getNombrePremios());
        dto.setCategoria(entity.getCategoriaPremios());
        dto.setAnioPremio(entity.getAniodelPremio());
        dto.setResultado(entity.getResultadopremio());
        dto.setFechaRegistro(entity.getFechaRegistroPremios());
        return dto;
    }


    /*Buacar*/

    public PremiosDTO obtenerid(Long id)
    {
        PremiosEntity entity = repositorio.findById(id)
                .orElseThrow(()->new RuntimeException
                        ("no se encontro"));
                        return convertirDto(entity);
    }

    /*Guardar*/

    public PremiosDTO guardar(PremiosDTO dto)
    {

    }


}
