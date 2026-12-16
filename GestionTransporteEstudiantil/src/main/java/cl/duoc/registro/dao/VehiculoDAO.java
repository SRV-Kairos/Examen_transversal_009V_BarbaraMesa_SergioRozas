package cl.duoc.registro.dao;

import java.util.List;

import cl.duoc.registro.model.Apoderado;
import cl.duoc.registro.model.Vehiculo;

public interface VehiculoDAO {

    List<Vehiculo> obtenerTodos() throws PersistenciaException;


    Vehiculo obtenerPorId(int id) throws PersistenciaException;


    void insertar (Vehiculo vehiculo) throws PersistenciaException;


    void actualizar (Vehiculo vehiculo) throws PersistenciaException;


    void eliminar (int id) throws PersistenciaException;
}
