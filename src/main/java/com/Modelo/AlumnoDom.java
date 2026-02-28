
package com.Modelo;


/**
 *
 * @author Dórame
 */
public class AlumnoDom {
    private String id;
    private String nombre;
    private String semestre;
    private int materias;
    private double calificacion;
    private String carrera;

    public AlumnoDom(String id, String nombre, String semestre, String carrera , int materias,double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.semestre = semestre;
        this.materias = materias;
        this.calificacion = calificacion;
        this.carrera = carrera;
    }
    
    
    public boolean esRegular() {
       return calificacion >= 7.0;
    }

    public boolean puedeGenerarConstancia() {
        return esRegular() ;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public int getMaterias() {
        return materias;
    }

    public void setMaterias(int materias) {
        this.materias = materias;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
    }
    



}
