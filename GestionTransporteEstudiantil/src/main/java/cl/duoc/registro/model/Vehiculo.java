package cl.duoc.registro.model;

import java.time.LocalDate;

public class Vehiculo {

    private int id;
    private String patente;
    private String modelo;
    private String color;
    private LocalDate revisionTecnica;
    private int capacidadEstudiantes;

    public Vehiculo(String patente, String modelo, String color,
                    LocalDate revisionTecnica, int capacidadEstudiantes) {
        setPatente(patente);
        setModelo(modelo);
        setColor(color);
        setRevisionTecnica(revisionTecnica);
        setCapacidadEstudiantes(capacidadEstudiantes);
    }

    public int getId() { return id;}

    public void setId(int id) {
        if (id <= 0) {
            throw new IllegalArgumentException ("El ID debe ser positivo.");
        }
        this.id = id;
    }

    public String getPatente() { return patente; }

    public void setPatente(String patente) {
        if(patente == null || patente.isBlank()){
            throw new IllegalArgumentException("La patente no puede estar vacía.");
        }
        this.patente = patente.trim().toUpperCase();
    }

    public String getModelo() { return modelo; }

    public void setModelo(String modelo) {
        if(modelo == null || modelo.isBlank()){
            throw new IllegalArgumentException("El modelo no puede estar vacío.");
        }
        this.modelo = modelo.trim();
    }

    public String getColor() { return color; }

    public void setColor(String color) {
        if(color == null || color.isBlank()){
            throw new IllegalArgumentException("El color no puede estar vacío.");
        }
        this.color = color.trim();
    }

    public LocalDate getRevisionTecnica() { return revisionTecnica; }

    public void setRevisionTecnica(LocalDate revisionTecnica) {
        if (revisionTecnica == null){
            throw new IllegalArgumentException("La fecha de revisión técnica no puede estar vacía.");
        }
        this.revisionTecnica = revisionTecnica;
    }

    public int getCapacidadEstudiantes() { return capacidadEstudiantes; }

    public void setCapacidadEstudiantes(int capacidadEstudiantes) {
        if (capacidadEstudiantes < 1){
            throw new IllegalArgumentException("La capacidad debe ser mayor que cero.");
        }
        this.capacidadEstudiantes = capacidadEstudiantes;
    }

    /** Calcular si la revision tecnica esta vigente,
     * devuelve True si esta vigente y False si esta vencida.**/

    public boolean revisionVigente (){
        return revisionTecnica.isAfter(LocalDate.now())
                || revisionTecnica.isEqual(LocalDate.now());
    }
}
