package cl.duoc.registro.dao;

import cl.duoc.registro.conexion.ConexionBD;
import cl.duoc.registro.model.Apoderado;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ApoderadoDAOMySQL implements ApoderadoDAO{


    @Override
    public List<Apoderado> obtenerTodos() throws PersistenciaException {

        String sql = "SELECT a.id, a.nombre, a.apellido, " +
                "a.rut, a.direccion, a.telefono, a.email " +
                "FROM t_apoderado a " +
                "ORDER BY a.id";

        List<Apoderado> apoderados = new ArrayList<>();

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()){
            while (rs.next()){

                Apoderado apoderado = new Apoderado(
                        rs.getString("nombre"),
                        rs.getString("apellido"),
                        rs.getString("rut"),
                        rs.getString("direccion"),
                        rs.getString("telefono"),
                        rs.getString("email")

                );

                apoderado.setId(rs.getInt("id"));

                apoderados.add(apoderado);
            }

            return apoderados;
        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar los apoderados: " + e.getMessage());
        }
    }

    private void cargarParametros(PreparedStatement ps, Apoderado a) throws SQLException{

        ps.setString(1, a.getNombre());
        ps.setString(2, a.getApellido());
        ps.setString(3, a.getRut());
        ps.setString(4, a.getDireccion());
        ps.setString(5, a.getTelefono());
        ps.setString(6, a.getEmail());
    }

    @Override
    public Apoderado obtenerPorId(int id) throws PersistenciaException {

        String sql = "SELECT id, nombre, apellido, rut, " +
                "direccion, telefono, email " +
                "FROM t_apoderado WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Apoderado apoderado = new Apoderado(
                            rs.getString("nombre"),
                            rs.getString("apellido"),
                            rs.getString("rut"),
                            rs.getString("direccion"),
                            rs.getString("telefono"),
                            rs.getString("email")
                    );

                    apoderado.setId(rs.getInt("id"));

                    return apoderado;
                }

                return null;
            }

        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar el apoderado." + e.getMessage(), e);
        }
    }



    @Override
    public void insertar(Apoderado apoderado) throws PersistenciaException {

        String sql = "INSERT INTO t_apoderado " +
                "(nombre, apellido, rut, direccion, telefono, email) " +
                "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            cargarParametros(ps, apoderado);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    apoderado.setId(rs.getInt(1));
                } else {
                    throw new SQLException("No se pudo obtener el ID generado.");
                }

            }

        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible insertar el apoderado: " + e.getMessage(), e);
        }

    }

    @Override
    public void actualizar(Apoderado apoderado) throws PersistenciaException {

        if (apoderado.getId() <= 0){
            throw new PersistenciaException("Identificador inválido para actualizar.");
        }


        String sql = "UPDATE t_apoderado SET " +
                "nombre = ?, apellido = ?, rut = ?, " +
                "direccion = ?, telefono = ?, email = ? " +
                "WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)){

            cargarParametros(ps, apoderado);

            ps.setInt(6, apoderado.getId());

            ps.executeUpdate();

        } catch (SQLException | IllegalArgumentException e){
            throw new PersistenciaException("No fue posible actualizar el apoderado: "
                    + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        if (id <= 0){
            throw new PersistenciaException("Identificador inválido para eliminar.");
        }

        String sql = "DELETE FROM t_apoderado WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException ("No fue posible eliminar el apoderado: " +
                    e.getMessage(), e);
        }
    }
}