
package com.Modelo;

/**
 *
 * @author Dórame
 */
public class AlumnoDTO {
    private String id;
    private String nombre;
    private String semestre;
    private int materias;
    private double calificacion;
    private String carrera;

    public AlumnoDTO(String id, String nombre,String carrera, String semestre, int materias, double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.carrera =carrera;
        this.semestre = semestre;
        this.materias = materias;
        this.calificacion = calificacion;
    }
    public AlumnoDTO(){
    
    }

    public String getId() {
        return id;
    }

    public String getCarrera() {
        return carrera;
    }

    public void setCarrera(String carrera) {
        this.carrera = carrera;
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
    
    @Override
    public String toString() {
        return id + " " + nombre ;
    }
    
}
