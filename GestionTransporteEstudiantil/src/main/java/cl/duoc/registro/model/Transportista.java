package cl.duoc.registro.model;

public class Transportista extends Persona {

    private String tipoLicencia;
    private String email;

    public Transportista (String nombre, String apellido, String rut,
                          String direccion, String telefono){
        super(nombre, apellido, rut, direccion, telefono);
        setTipoLicencia(tipoLicencia);
        setEmail(email);
    }

    public String getTipoLicencia() {return tipoLicencia;}

    public void setTipoLicencia(String tipoLicencia) {
        if (tipoLicencia == null || tipoLicencia.isBlank()) {
            throw new IllegalArgumentException("El tipo de licencia no puede estar vacío.");
        }
        this.tipoLicencia = tipoLicencia.trim();
    }

    public String getEmail() {return email;}

    public void setEmail(String email) {
        if (email == null || email.isBlank()) {
            throw new IllegalArgumentException("El e-mail no puede estar vacío.");
        }
        this.email = email.trim();
    }
}
