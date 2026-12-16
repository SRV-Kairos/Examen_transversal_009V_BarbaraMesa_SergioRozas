package cl.duoc.registro.model;

import java.time.LocalDate;

public class Transportista extends Persona {

    private String tipoLicencia;
    private LocalDate vigenciaLicencia;
    private String email;
    private int idVehiculo;

    public Transportista (String nombre, String apellido, String rut, String direccion,
                          String telefono, String tipoLicencia, LocalDate vigenciaLicencia,
                          String email, int idVehiculo){
        super(nombre, apellido, rut, direccion, telefono);
        setTipoLicencia(tipoLicencia);
        setVigenciaLicencia(vigenciaLicencia);
        setEmail(email);
        setIdVehiculo(idVehiculo);
    }

    public String getTipoLicencia() {return tipoLicencia;}

    public void setTipoLicencia(String tipoLicencia) {
        if (tipoLicencia == null || tipoLicencia.isBlank()) {
            throw new IllegalArgumentException("El tipo de licencia no puede estar vacío.");
        }
        this.tipoLicencia = tipoLicencia.trim();
    }

    public LocalDate getVigenciaLicencia() { return vigenciaLicencia; }

    public void setVigenciaLicencia(LocalDate vigenciaLicencia) {
        if (vigenciaLicencia == null){
            throw new IllegalArgumentException("La fecha de licencia no puede estar vacía.");
        }
        this.vigenciaLicencia = vigenciaLicencia;
    }

    public String getEmail() {return email;}

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El e-mail no puede estar vacío.");
        }
        this.email = email.trim();
    }

    public int getIdVehiculo(){return idVehiculo;}

    public void setIdVehiculo (int idVehiculo) {
        if (idVehiculo <= 0) {
            throw new IllegalArgumentException("El ID del vehiculo debe ser positivo.");
        }
        this.idVehiculo = idVehiculo;
    }

    /** Calcular si la licencia del transportista está vigente,
     * devuelve True si esta vigente y False si esta vencida.**/

    public boolean  IsLicenciaVigente (){
        return vigenciaLicencia.isAfter(LocalDate.now())
                || vigenciaLicencia.isEqual(LocalDate.now());
    }
}
