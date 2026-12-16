package cl.duoc.registro.model;

public class Apoderado {

    private int id;
    private String nombre;
    private String apellido;
    private String rut;
    private String direccion;
    private String telefono;
    private String email;

    public Apoderado(String nombre, String apellido, String rut, String direccion,
                     String telefono, String email) {
        setNombre(nombre);
        setApellido(apellido);
        setRut(rut);
        setDireccion(direccion);
        setTelefono(telefono);
        setEmail(email);
    }

    public int getId(){return id;}

    public void setId (int id){
        if (id <= 0) {
            throw new IllegalArgumentException ("El ID debe ser positivo.");
        }
        this.id = id;
    }

    public String getNombre() { return nombre; }

    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
        this.nombre = nombre.trim();
    }

    public String getApellido() { return apellido; }

    public void setApellido(String apellido) {
        if (apellido == null || apellido.isBlank()){
            throw new IllegalArgumentException("El apellido no puede estar vacío.");
        }
        this.apellido = apellido.trim();
    }

    public String getRut() { return rut; }

    public void setRut(String rut) {
        if (rut == null || rut.isBlank()){
            throw new IllegalArgumentException("El rut no puede estar vacío.");
        }
        this.rut = rut.trim();
    }

    public String getDireccion() { return direccion; }

    public void setDireccion(String direccion) {
        if (direccion == null || direccion.isBlank()){
            throw new IllegalArgumentException("La dirección no puede estar vacía.");
        }
        this.direccion = direccion.trim();
    }

    public String getTelefono() { return telefono; }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.isBlank()){
            throw new IllegalArgumentException("El teléfono no puede estar vacío.");
        }
        this.telefono = telefono.trim();
    }

    public String getEmail() { return email; }

    public void setEmail(String email) {
        if (email == null || email.isBlank()){
            throw new IllegalArgumentException("El e-mail no puede estar vacío.");
        }
        this.email = email.trim();
    }
}
