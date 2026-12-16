package cl.duoc.registro.model;

import cl.duoc.registro.dao.PersistenciaException;

import java.time.LocalDate;
import java.time.Period;

public class Estudiante extends Persona {

    private String curso;
    private LocalDate fechaInicio;
    private LocalDate fechaTermino;
    private LocalDate fechaNacimiento;
    private int idApoderado;
    private int idVehiculo;

    public Estudiante (String nombre, String apellido, String rut, String direccion,
                       String telefono, String curso, LocalDate fechaInicio,
                       LocalDate fechaTermino, LocalDate fechaNacimiento,int idApoderado , int idVehiculo){
        super(nombre, apellido, rut, direccion, telefono);
        setCurso(curso);
        setFechaInicio(fechaInicio);
        setFechaTermino(fechaTermino);
        setFechaNacimiento(fechaNacimiento);
        setIdApoderado(idApoderado);
        setIdVehiculo(idVehiculo);
    }

    public String getCurso() {return curso;}

    public void setCurso(String curso) {
        if (curso == null || curso.isBlank()) {
            throw new IllegalArgumentException("El curso no puede estar vacío.");
        }
        this.curso = curso.trim();
    }

    public LocalDate getFechaInicio() {return fechaInicio;}

    public void setFechaInicio(LocalDate fechaInicio) {
        if (fechaInicio == null) {
            throw new IllegalArgumentException("La fecha de inicio no puede estar vacía.");
        }
        this.fechaInicio = fechaInicio;
    }

    public LocalDate getFechaTermino() {return fechaTermino;}

    public void setFechaTermino(LocalDate fechaTermino) {
        this.fechaTermino = fechaTermino;
    }

    public LocalDate getFechaNacimiento() {return fechaNacimiento;}

    public void setFechaNacimiento(LocalDate fechaNacimiento) {

        if (fechaNacimiento == null) {
            throw new IllegalArgumentException ("La fecha de nacimiento no puede estar vacía.");
        }else if (fechaNacimiento.isAfter(LocalDate.now())){
            throw new IllegalArgumentException("La fecha de nacimiento no es válida.");
        }


        this.fechaNacimiento = fechaNacimiento;

    }

    public int getIdApoderado(){return idApoderado;}

    public void setIdApoderado (int idApoderado) {
        if (idApoderado <= 0) {
            throw new IllegalArgumentException("El ID del apoderado debe ser positivo.");
        }
        this.idApoderado = idApoderado;
    }

    public int getIdVehiculo(){return idVehiculo;}

    public void setIdVehiculo (int idVehiculo) {
        if (idVehiculo <= 0) {
            throw new IllegalArgumentException("El ID del vehiculo debe ser positivo.");
        }
        this.idVehiculo = idVehiculo;
    }

    /**Cálculo de edad **/

    public int getEdad() {
        return Period.between(fechaNacimiento, LocalDate.now()).getYears();
    }

}
