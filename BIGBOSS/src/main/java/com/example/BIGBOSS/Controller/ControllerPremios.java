package com.example.BIGBOSS.Controller;

import com.example.BIGBOSS.Model.DTO.PremiosDTO;
import com.example.BIGBOSS.Service.PremiosService;
import jakarta.annotation.Resource;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/Premios")
@RestController
public class ControllerPremios {
  @Autowired
  private PremiosService Service;


  /*Obtener*/

  //localhost:8080/Premios/obtener
    @GetMapping("/obtener")
    public List<PremiosDTO>obtener()
    {
     return Service.obtnertodo();
    }


    /*Metodo Buscar*/
    //localhost:8080/Premios/Buscar/{id}
    @GetMapping("/buscar/{id}")
    public ResponseEntity<PremiosDTO>obtenerId(@PathVariable Long id)
    {
        PremiosDTO buscar = Service.obtenerid(id);
        return ResponseEntity.ok(buscar);

    }

    /*MetodoGuardar*/
    //localhost:8080/Premios/Guardar
    @PostMapping("/Guardar")
    public ResponseEntity<PremiosDTO>guardar(@Validated @RequestBody PremiosDTO dto)
    {
        PremiosDTO guardar = Service.guardar(dto);
        return ResponseEntity.ok(guardar);
    }

    /*Actualizar*/
    //localhost:8080/premios/actualizar/{id}
    @PutMapping("/Actualizar/{id}")
    public ResponseEntity<PremiosDTO>actualizar(@PathVariable Long id, @Valid @RequestBody PremiosDTO dto)
    {
        PremiosDTO actualizar = Service.actualizar(id,dto);
        return ResponseEntity.ok(actualizar)
    }

    /*Eliminar*/
    //localhost:8080/Premios/ Eliminar/{id}
    @DeleteMapping("/Eliminar/{id}")
    public ResponseEntity<String>eliminar(@PathVariable Long id)
    {
        Service.eliminar(id);
        return ResponseEntity.noContent().build();
    }



}


