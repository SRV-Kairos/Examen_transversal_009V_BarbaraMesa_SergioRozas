package cl.duoc.registro.dao;

    import cl.duoc.registro.conexion.ConexionBD;
    import cl.duoc.registro.model.Vehiculo;
    import java.sql.*;
    import java.util.ArrayList;
    import java.util.List;

public class VehiculoDAOMySQL implements VehiculoDAO{


    @Override
    public List<Vehiculo> obtenerTodos() throws PersistenciaException {

        String sql = "SELECT v.id, v.patente, v.modelo, " +
                "v.color, v.revision_tecnica, v.capacidad_estudiantes " +
                "FROM t_vehiculo v " +
                "ORDER BY v.id";

        List<Vehiculo> vehiculos = new ArrayList<>();

        try (Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while (rs.next()){

                Vehiculo vehiculo = new Vehiculo(
                    rs.getString("patente"),
                    rs.getString("modelo"),
                    rs.getString("color"),
                    rs.getDate("revision_tecnica").toLocalDate(),
                    rs.getInt("capacidad_estudiantes")

                );

                vehiculo.setId(rs.getInt("id"));

                vehiculos.add(vehiculo);
            }

            return vehiculos;
        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar los vehículos: " + e.getMessage());
        }
    }

    private void cargarParametros(PreparedStatement ps, Vehiculo v) throws SQLException{

        ps.setString(1, v.getPatente());
        ps.setString(2, v.getModelo());
        ps.setString(3, v.getColor());
        ps.setDate(4, Date.valueOf(v.getRevisionTecnica()));
        ps.setInt(5, v.getCapacidadEstudiantes());
    }

    @Override
    public Vehiculo obtenerPorId(int id) throws PersistenciaException {

        String sql = "SELECT id, patente, modelo, color, " +
                "revision_tecnica, capacidad_estudiantes " +
                "FROM t_vehiculo WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)){

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    Vehiculo vehiculo = new Vehiculo(
                            rs.getString("patente"),
                            rs.getString("modelo"),
                            rs.getString("color"),
                            rs.getDate("revision_tecnica").toLocalDate(),
                            rs.getInt("capacidad_estudiantes")
                    );

                    vehiculo.setId(rs.getInt("id"));

                    return vehiculo;
                }

                return null;
            }

        }catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible consultar el vehículo." + e.getMessage(), e);
        }
    }



    @Override
    public void insertar(Vehiculo vehiculo) throws PersistenciaException {

        String sql = "INSERT INTO t_vehiculo " +
                "(patente, modelo, color, revision_tecnica, capacidad_estudiantes) " +
                "VALUES (?, ?, ?, ?, ?)";

        try (Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){

            cargarParametros(ps, vehiculo);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {

                if (rs.next()) {
                    vehiculo.setId(rs.getInt(1));
                } else {
                    throw new SQLException("No se pudo obtener el ID generado.");
                }

            }

        } catch (SQLException | IllegalArgumentException e) {
            throw new PersistenciaException(
                    "No fue posible insertar el vehículo: " + e.getMessage(), e);
        }

    }

    @Override
    public void actualizar(Vehiculo vehiculo) throws PersistenciaException {

        if (vehiculo.getId() <= 0){
            throw new PersistenciaException("Identificador inválido para actualizar.");
        }


        String sql = "UPDATE t_vehiculo SET " +
                "patente = ?, modelo = ?, color = ?, " +
                "revision_tecnica = ?, capacidad_estudiantes = ? " +
                "WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)){

            cargarParametros(ps, vehiculo);

            ps.setInt(6, vehiculo.getId());

            ps.executeUpdate();

        } catch (SQLException | IllegalArgumentException e){
            throw new PersistenciaException("No fue posible actualizar el vehículo: "
            + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) throws PersistenciaException {

        if (id <= 0){
            throw new PersistenciaException("Identificador inválido para eliminar.");
        }

        String sql = "DELETE FROM t_vehiculo WHERE id = ?";

        try (Connection cn = ConexionBD.getConnection();
            PreparedStatement ps = cn.prepareStatement(sql)){
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException ("No fue posible eliminar el vehículo: " +
                    e.getMessage(), e);
        }
    }
}
