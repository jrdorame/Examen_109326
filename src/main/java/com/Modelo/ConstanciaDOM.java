
package com.Modelo;

import com.InfraestructuraMock.ConstanciaDatos;

/**
 *
 * @author Dórame
 */
public class ConstanciaDOM {
  private ConstanciaDatos constanciaDatos;

    public ConstanciaDOM(ConstanciaDatos certificadoDatos) {
        this.constanciaDatos = certificadoDatos;
    }

    public String generarConstancia(AlumnoDom alumno) {

        String plantilla = constanciaDatos.obtenerPlantilla();

        return String.format(plantilla,
                alumno.getNombre(),
                alumno.getId(),
                alumno.getSemestre(),
                alumno.getCarrera());
    }   
}
