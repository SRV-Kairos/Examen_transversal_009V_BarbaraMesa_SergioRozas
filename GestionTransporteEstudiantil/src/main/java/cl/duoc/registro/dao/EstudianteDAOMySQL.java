package cl.duoc.registro.dao;

import cl.duoc.registro.conexion.ConexionBD;
import cl.duoc.registro.model.Estudiante;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudianteDAOMySQL implements EstudianteDAO{

    @Override
    public List<Estudiante> obtenerTodos() throws PersistenciaException {

        String sql = "SELECT p.id, p.nombre, p.apellido, p.rut, " +
                "p.direccion, p.telefono, " +
                "e.curso, e.fecha_inicio, e.fecha_termino, " +
                "e.fecha_nacimiento, e.fk_id_apoderado, e.fk_id_vehiculo " +
                "FROM t_persona p " +
                "INNER JOIN t_estudiante e " +
                "ON p.id = e.id " +
                "ORDER BY p.id";

        List<Estudiante> estudiantes = new ArrayList<>();

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){

                Estudiante estudiante = new Estudiante(
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("rut"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("curso"),
                        rs.getDate("fecha_inicio").toLocalDate(),
                        rs.getDate("fecha_termino") != null
                                ? rs.getDate("fecha_termino").toLocalDate()
                                : null,
                        rs.getDate("fecha_nacimiento").toLocalDate(),
                        rs.getInt("fk_id_apoderado"),
                        rs.getInt("fk_id_vehiculo")
                );

                estudiante.setId(rs.getInt("id"));

                estudiantes.add(estudiante);
            }

            return estudiantes;

        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar los estudiantes: " + e.getMessage());
        }
    }

    private void cargarParametrosPersona(PreparedStatement ps, Estudiante e) throws SQLException{

        ps.setString(1, e.getNombre());
        ps.setString(2, e.getApellido());
        ps.setString(3, e.getRut());
        ps.setString(4, e.getDireccion());
        ps.setString(5, e.getTelefono());
    }

    private void cargarParametrosEstudiante(PreparedStatement ps, Estudiante e) throws SQLException{

        ps.setString(1, e.getCurso());
        ps.setDate(2, Date.valueOf(e.getFechaInicio()));

        if (e.getFechaTermino() != null){
            ps.setDate(3, Date.valueOf(e.getFechaTermino()));
        }else {
            ps.setNull(3, Types.DATE);
        }

        ps.setDate(4, Date.valueOf(e.getFechaNacimiento()));
        ps.setInt(5, e.getIdApoderado());
        ps.setInt(6, e.getIdVehiculo());
    }

    @Override
    public Estudiante obtenerPorId(int id) throws PersistenciaException {

        if (id <= 0) {
            throw new PersistenciaException(
                    "Identificador invalido para consultar."
            );
        }

        String sql = "SELECT p.id, p.nombre, p.apellido, p.rut, " +
                "p.direccion, p.telefono, " +
                "e.curso, e.fecha_inicio, e.fecha_termino, " +
                "e.fecha_nacimiento, e.fk_id_apoderado, e.fk_id_vehiculo " +
                "FROM t_persona p " +
                "INNER JOIN t_estudiante e " +
                "ON p.id = e.id " +
                "WHERE p.id = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Estudiante estudiante = new Estudiante(
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("rut"),
                            rs.getString("direccion"),
                            rs.getString("telefono"),
                            rs.getString("curso"),
                            rs.getDate("fecha_inicio").toLocalDate(),
                            rs.getDate("fecha_termino") != null
                                    ? rs.getDate("fecha_termino").toLocalDate()
                                    : null,
                            rs.getDate("fecha_nacimiento").toLocalDate(),
                            rs.getInt("fk_id_apoderado"),
                            rs.getInt("fk_id_vehiculo")
                    );

                    estudiante.setId(rs.getInt("id"));

                    return estudiante;
                }

                return null;
            }

        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar el estudiante." + e.getMessage(), e);
        }
    }



    @Override
    public void insertar(Estudiante estudiante) throws PersistenciaException {

        if (estudiante.getIdApoderado() <= 0  ||
            estudiante.getIdVehiculo() <= 0) {
            throw new PersistenciaException(
                    "Identificador de apoderado o vehículo inválido."
            );
        }

        String sqlPersona = "INSERT INTO t_persona " +
                "(nombre, apellido, rut, direccion, telefono) " +
                "VALUES (?, ?, ?, ?, ?)";

        String sqlEstudiante = "INSERT INTO t_estudiante " +
                "(curso, fecha_inicio, fecha_termino, " +
                "fecha_nacimiento, fk_id_apoderado, fk_id_vehiculo, id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConnection()) {

            cn.setAutoCommit(false);

            try {
                //Insercion de datos en tabla persona

                try (PreparedStatement ps = cn.prepareStatement(
                        sqlPersona, Statement.RETURN_GENERATED_KEYS
                )){

                    cargarParametrosPersona(ps, estudiante);
                    ps.executeUpdate();

                    try (ResultSet rs = ps.getGeneratedKeys()){
                        if (rs.next()) {
                            estudiante.setId(rs.getInt(1));
                        }else {
                            throw new SQLException(
                                    "No se pudo obtener el ID generado."
                            );
                        }

                    }
                }

                // Insertar datos de tabla estudiante
                try (PreparedStatement ps = cn.prepareStatement(sqlEstudiante)){

                    ps.setInt(7, estudiante.getId());
                    cargarParametrosEstudiante(ps, estudiante);

                    ps.executeUpdate();
                }

                cn.commit();

            } catch (SQLException | IllegalArgumentException e) {
                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible registrar el estudiante: " + e.getMessage(), e
                );
            }
        } catch (SQLException e) {
            throw new PersistenciaException(
                    "Error de conexion al registrar el estudiante: " +
                            e.getMessage(), e
            );
        }
    }

    @Override
    public void actualizar(Estudiante estudiante) throws PersistenciaException {

        if (estudiante.getId() <= 0){
            throw new PersistenciaException("Identificador inválido para actualizar.");
        }

        if (estudiante.getIdApoderado() <=0 || estudiante.getIdVehiculo() <= 0) {
            throw new PersistenciaException(
                    "Identificador de apoderado o vehículo inválido."
            );
        }


        String sqlPersona = "UPDATE t_persona SET " +
                "nombre = ?, apellido = ?, rut = ?, " +
                "direccion = ?, telefono = ? " +
                "WHERE id = ?";

        String sqlEstudiante = "UPDATE t_estudiante SET " +
                "curso = ?, fecha_inicio = ?, fecha_termino = ?, " +
                "fecha_nacimiento = ?, fk_id_apoderado = ?, fk_id_vehiculo = ? " +
                "WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection()) {

            cn.setAutoCommit(false);

            try {
                // Verificar que el id sea de un estudiante

                String sqlVerificar = "SELECT id FROM t_estudiante WHERE id = ?";

                try (PreparedStatement ps = cn.prepareStatement(sqlVerificar)) {

                    ps.setInt(1, estudiante.getId());

                    try (ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) {
                            throw new SQLException(
                                    "No se encontro un estudiante con el ID indicado."
                            );
                        }
                    }
                }

                // Actualizar los datos personales
                try (PreparedStatement ps = cn.prepareStatement(sqlPersona)) {

                    cargarParametrosPersona(ps, estudiante);
                    ps.setInt(6, estudiante.getId());

                    ps.executeUpdate();

                }

                // Actualizar los datos particulares del transportista

                try (PreparedStatement ps = cn.prepareStatement(sqlEstudiante)) {

                    cargarParametrosEstudiante(ps, estudiante);
                    ps.setInt(7, estudiante.getId());

                    ps.executeUpdate();
                }

                cn.commit();

            } catch (SQLException | IllegalArgumentException e) {

                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible actualizar el estudiante: " +
                                e.getMessage()
                );
            }
        } catch (SQLException e){
            throw new PersistenciaException(
                    "Error de conexion al actualizar el estudiante: "
                            + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        if (id <= 0){
            throw new PersistenciaException("Identificador inválido para eliminar.");
        }

        String sqlEstudiante = "DELETE FROM t_estudiante WHERE id = ?";
        String sqlPersona = "DELETE FROM t_persona WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection()){

            cn.setAutoCommit(false);

            try {
                // Eliminar registro del estudiante

                try (PreparedStatement ps = cn.prepareStatement(sqlEstudiante)){

                    ps.setInt(1, id);

                    int filasAfectadas = ps.executeUpdate();

                    if (filasAfectadas == 0) {
                        throw new SQLException(
                                "No se encontro un estudiante con el ID indicado."
                        );
                    }
                }

                // Eliminar registro de persona

                try (PreparedStatement ps = cn.prepareStatement(sqlPersona)){

                    ps.setInt(1, id);

                    int filasAfectadas = ps.executeUpdate();

                    if (filasAfectadas == 0) {
                        throw new SQLException(
                                "No se encontró el registro personal del estudiante."
                        );
                    }
                }

                cn.commit();
            } catch (SQLException e) {

                cn.rollback();

                throw new PersistenciaException(
                        "No fue posible eliminar el estudiante: " +
                                e.getMessage(), e
                );
            }

        } catch (SQLException e) {
            throw new PersistenciaException ("Error de conexion al eliminar el estudiante: " +
                    e.getMessage(), e);
        }
    }
}
