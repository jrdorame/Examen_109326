
package com.Modelo;


import com.InfraestructuraMock.ConstanciaDatos;
import com.Interfaces.IAlumnoDatos;
import com.Interfaces.IModeloGenerarConstancia;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author Dórame
 */
public class ModeloGenerarConstancia implements IModeloGenerarConstancia{
    
private IAlumnoDatos alumnoDatos;
private ConstanciaDOM constancia;

public ModeloGenerarConstancia(IAlumnoDatos alumnoDatos) {
    this.alumnoDatos = alumnoDatos;
    this.constancia = new ConstanciaDOM(new ConstanciaDatos());
}

@Override
public List<AlumnoDTO> buscarAlumno(AlumnoDTO id) {
   List<AlumnoDom> alumnoDom = alumnoDatos.obtenerAlumno(id.getId());
   List<AlumnoDTO> alumnosDTO = new ArrayList<>();

    for (AlumnoDom dom : alumnoDom) {
        alumnosDTO.add(convertirADTO(dom));
    }
    return alumnosDTO;
}
/**
 * Conversor de tipo DTO a tipo dominio
 * @param dom
 * @return 
 */
private AlumnoDTO convertirADTO(AlumnoDom dom) {

        return new AlumnoDTO(
                dom.getId(),
                dom.getNombre(),        
                dom.getSemestre(),
                dom.getCarrera(),
                dom.getMaterias(),
                dom.getCalificacion()
        );
    }

@Override
 public String generarConstancia(AlumnoDTO dto) {

        AlumnoDom alumnoDom = convertirADominio(dto);
        return constancia.generarConstancia(alumnoDom);
    }
 
 /**
  * Conversor de DTO a tipo dominio
  * @param dto
  * @return 
  */
 private AlumnoDom convertirADominio(AlumnoDTO dto) {
    return new AlumnoDom(
            dto.getId(),
            dto.getNombre(),
            dto.getCarrera(),
            dto.getSemestre(),
            dto.getMaterias(),
            dto.getCalificacion()
    );
}
}
