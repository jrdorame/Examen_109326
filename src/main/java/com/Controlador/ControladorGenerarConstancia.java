package com.Controlador;

import com.Interfaces.IControladorGenerarConstancia;
import com.Interfaces.IModeloGenerarConstancia;
import com.Modelo.AlumnoDTO;
import com.Vista.VistaGenerarConstancia;
import java.util.List;
import javax.swing.DefaultListModel;

/**
 *
 * @author Dórame
 */
public class ControladorGenerarConstancia implements IControladorGenerarConstancia{
    
    private IModeloGenerarConstancia modelo;
    private VistaGenerarConstancia vista;
    
    
    public ControladorGenerarConstancia(IModeloGenerarConstancia modelo, VistaGenerarConstancia vista){
        this.modelo = modelo;
        this.vista = vista;
        this.vista.setControlador(this);
        
    }
     
    /**
     * Busca alumnos coincidencia por digito ingresado
     * @param id 
     */
    @Override
    public void buscarAlumno(AlumnoDTO id){
        List<AlumnoDTO> alumno = modelo.buscarAlumno(id);
        DefaultListModel<AlumnoDTO> alumnoLista = new DefaultListModel<>();
        
        for(AlumnoDTO al:alumno){
            alumnoLista.addElement(al);
        }
        vista.getListaAlumnos().setModel(alumnoLista);
        
    }
    
    /**
     * Metodo generar constancia enviando alumno
     * @param alumno 
     */
    public void GenerarConstancia(AlumnoDTO alumno){
        String texto = modelo.generarConstancia(alumno);
        vista.mostrarConstancia(texto);   
    }
    
    /**
     * Busca datos del alumno seleccionado
     * @param alumno 
     */
    @Override
    public void BuscarDatos(AlumnoDTO alumno){
        if (alumno != null) {
        vista.mostrarDatosAlumno(alumno);
    }
        
    }

}
