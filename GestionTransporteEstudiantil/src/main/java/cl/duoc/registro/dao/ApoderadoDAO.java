package cl.duoc.registro.dao;

import java.util.List;
import cl.duoc.registro.model.Apoderado;
import cl.duoc.registro.model.Vehiculo;

public interface ApoderadoDAO {

    List<Apoderado> obtenerTodos() throws PersistenciaException;


    Apoderado obtenerPorId(int id) throws PersistenciaException;


    void insertar (Apoderado apoderado) throws PersistenciaException;


    void actualizar (Apoderado apoderado) throws PersistenciaException;


    void eliminar (int id) throws PersistenciaException;
}
