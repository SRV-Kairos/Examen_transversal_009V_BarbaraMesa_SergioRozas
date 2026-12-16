package cl.duoc.registro.dao;

    import cl.duoc.registro.conexion.ConexionBD;
    import cl.duoc.registro.model.Transportista;
    import java.sql.*;
    import java.util.ArrayList;
    import java.util.List;


public class TransportistaDAOMySQL implements TransportistaDAO {


    @Override
    public List<Transportista> obtenerTodos() throws PersistenciaException {

        String sql = "SELECT p.id, p.nombre, p.apellido, p.rut, " +
                "p.direccion, p.telefono, " +
                "t.tipo_licencia, t.vigencia_licencia, " +
                "t.email, t.fk_id_vehiculo " +
                "FROM t_persona p " +
                "INNER JOIN t_transportista t " +
                "ON p.id = t.id " +
                "ORDER BY p.id";

        List<Transportista> transportistas = new ArrayList<>();

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){

                Transportista transportista = new Transportista(
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("rut"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("tipo_licencia"),
                        rs.getDate("vigencia_licencia").toLocalDate(),
                        rs.getString("email"),
                        rs.getInt("fk_id_vehiculo")

                );

                transportista.setId(rs.getInt("id"));

                transportistas.add(transportista);
            }

            return transportistas;
        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar los transportistas: " + e.getMessage());
        }
    }

    private void cargarParametrosPersona(PreparedStatement ps, Transportista t) throws SQLException{

        ps.setString(1, t.getNombre());
        ps.setString(2, t.getApellido());
        ps.setString(3, t.getRut());
        ps.setString(4, t.getDireccion());
        ps.setString(5, t.getTelefono());
    }

    private void cargarParametrosTransportista(PreparedStatement ps, Transportista t) throws SQLException{

        ps.setString(1, t.getTipoLicencia());
        ps.setDate(2, Date.valueOf(t.getVigenciaLicencia()));
        ps.setString(3, t.getEmail());
        ps.setInt(4, t.getIdVehiculo());
    }

    @Override
    public Transportista obtenerPorId(int id) throws PersistenciaException {

        if (id <= 0) {
            throw new PersistenciaException(
                    "Identificador invalido para consultar."
            );
        }

        String sql = "SELECT p.id, p.nombre, p.apellido, p.rut " +
                "p.direccion, p.telefono, " +
                "t.tipo_licencia, t.vigencia_licencia, " +
                "t.email, t.fk_id_vehiculo " +
                "FROM t_persona p " +
                "INNER JOIN t_transportista t " +
                "ON p.id = t.id " +
                "WHERE p.id = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Transportista transportista = new Transportista(
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("rut"),
                            rs.getString("direccion"),
                            rs.getString("telefono"),
                            rs.getString("tipo_licencia"),
                            rs.getDate("vigencia_licencia").toLocalDate(),
                            rs.getString("email"),
                            rs.getInt("fk_id_vehiculo")
                    );

                    transportista.setId(rs.getInt("id"));

                    return transportista;
                }

                return null;
            }

        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar el transportista." + e.getMessage(), e);
        }
    }



    @Override
    public void insertar(Transportista transportista) throws PersistenciaException {

        if (transportista.getIdVehiculo() <= 0) {
            throw new PersistenciaException(
                    "Identificador de vehículo inválido."
            );
        }

        String sqlPersona = "INSERT INTO t_persona " +
                "(nombre, apellido, rut, direccion, telefono) " +
                "VALUES (?, ?, ?, ?, ?)";

        String sqlTransportista = "INSERT INTO t_transportista " +
                "(tipo_licencia, vigencia_licencia, " +
                "email, fk_id_vehiculo, id) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConnection()) {

            cn.setAutoCommit(false);

            try {
                //Insercion de datos de tabla persona
                try (PreparedStatement ps = cn.prepareStatement(
                        sqlPersona, Statement.RETURN_GENERATED_KEYS
                )){

                    cargarParametrosPersona(ps, transportista);
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()){
                        if (rs.next()) {
                            transportista.setId(rs.getInt(1));
                        }else {
                            throw new SQLException(
                                    "No se pudo obtener el ID generado."
                            );
                        }

                    }
                }

                // Insertar datos de tabla transportista
                try (PreparedStatement ps = cn.prepareStatement(sqlTransportista)){

                    cargarParametrosTransportista(ps, transportista);
                    ps.setInt(5, transportista.getId());

                    ps.executeUpdate();
                }

                cn.commit();

            } catch (SQLException | IllegalArgumentException e) {
                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible insertar el transportista: " + e.getMessage(), e
                );
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error de conexion al insertar el transportista: " +
                            e.getMessage(), e
            );
        }
    }

    @Override
    public void actualizar(Transportista transportista) throws PersistenciaException {

        if (transportista.getId() <= 0){
            throw new PersistenciaException("Identificador inválido para actualizar.");
        }

        if (transportista.getIdVehiculo() <= 0) {
            throw new PersistenciaException(
                    "Identificador de vehículo inválido."
            );
        }


        String sqlPersona = "UPDATE t_persona SET " +
                "nombre = ?, apellido = ?, rut = ?, " +
                "direccion = ?, telefono = ? " +
                "WHERE id = ?";

        String sqlTransportista = "UPDATE t_transportista SET " +
                "tipo_licencia = ?, vigencia_licencia = ?, " +
                "email = ?, fk_id_vehiculo = ? " +
                "WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection()) {

            cn.setAutoCommit(false);

            try {
                // Verificar que el id sea de un transportista

                String sqlVerificar = "SELECT id FROM t_transportista WHERE id = ?";

                try (PreparedStatement ps = cn.prepareStatement(sqlVerificar)) {

                    ps.setInt(1, transportista.getId());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "No se encontro un transportista con el ID indicado."
                            );
                        }
                    }
                }

                // Actualizar los datos personales
                try (PreparedStatement ps = cn.prepareStatement(sqlPersona)) {

                    cargarParametrosPersona(ps, transportista);
                    ps.setInt(6, transportista.getId());

                    ps.executeUpdate();

                }

                // Actualizar los datos particulares del transportista

                try (PreparedStatement ps = cn.prepareStatement(sqlTransportista)) {

                    cargarParametrosTransportista(ps, transportista);
                    ps.setInt(5, transportista.getId());

                    ps.executeUpdate();
                }

                cn.commit();

            } catch (SQLException | IllegalArgumentException e) {

                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible actualizar el transportista: " +
                                e.getMessage()
                );
            }
        } catch (SQLException e){
            throw new PersistenciaException(
                    "Error de conexion al actualizar el transportista: "
                    + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        if (id <= 0){
            throw new PersistenciaException("Identificador inválido para eliminar.");
        }

        String sqlTransportista = "DELETE FROM t_transportista WHERE id = ?";
        String sqlPersona = "DELETE FROM t_persona WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection()){

            cn.setAutoCommit(false);

            try {
                // Eliminar registro de transportista

                try (PreparedStatement ps = cn.prepareStatement(sqlTransportista)){

                    ps.setInt(1, id);

                    int filasAfectadas = ps.executeUpdate();

                    if (filasAfectadas == 0) {
                        throw new SQLException(
                                "No se encontro un transportista con el ID indicado."
                        );
                    }
                }

                // Eliminar registro de persona

                try (PreparedStatement ps = cn.prepareStatement(sqlPersona)){

                    ps.setInt(1, id);

                    int filasAfectadas = ps.executeUpdate();

                    if (filasAfectadas == 0) {
                        throw new SQLException(
                                "No se encontró el registro personal del transportista."
                        );
                    }
                }

                cn.commit();
            } catch (SQLException e) {

                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible eliminar el transportista: " +
                                e.getMessage(), e
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException ("No fue posible eliminar el transportista: " +
                    e.getMessage(), e);
        }
    }
}
