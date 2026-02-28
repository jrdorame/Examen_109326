
package com.Interfaces;

import com.Modelo.AlumnoDTO;
import java.util.List;

/**
 *
 * @author Dórame
 */
public interface IModeloGenerarConstancia {
    List<AlumnoDTO> buscarAlumno(AlumnoDTO id);
    public String generarConstancia(AlumnoDTO dto);
}
