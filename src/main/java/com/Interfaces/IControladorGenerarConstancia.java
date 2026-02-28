
package com.Interfaces;

import com.Modelo.AlumnoDTO;

/**
 *
 * @author Dórame
 */
public interface IControladorGenerarConstancia {
    public void buscarAlumno(AlumnoDTO id);
    public void BuscarDatos(AlumnoDTO alumno);
    public void GenerarConstancia(AlumnoDTO alumno);
    
}
